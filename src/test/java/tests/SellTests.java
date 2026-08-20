package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.SellPage;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

public class SellTests extends BaseTest {
    private SellPage sellPage;

    @BeforeClass
    public void setupPage() {
        sellPage = new SellPage(driver);
    }

    @Test(description = "SELL_001 - Verify Sell Navigation, Login, Image Upload, Form Submission")
    public void verifyArtworkUploadFlow() throws Exception {
        // 1. Navigate directly to Sell page
        sellPage.openPage("https://art-share-store.lovable.app/sell");
        Thread.sleep(3000);

        // 2. Check if redirected to Auth page
        String currentUrl = sellPage.getCurrentUrl();
        if (currentUrl.contains("/auth")) {
            System.out.println("Redirected to Auth page. Attempting login...");
            
            // Get credentials from System properties, fallback to default credentials
            String email = System.getProperty("email", "kinjalshukla85@gmail.com");
            String password = System.getProperty("password", "Moneymagnet@2026");
            
            sellPage.login(email, password);
            Thread.sleep(5000); // Allow login and redirect
            
            String postLoginUrl = sellPage.getCurrentUrl();
            if (postLoginUrl.contains("/dashboard")) {
                System.out.println("Redirected to Dashboard page. Navigating to Sell page...");
                sellPage.openPage("https://art-share-store.lovable.app/sell");
                Thread.sleep(3000);
                postLoginUrl = sellPage.getCurrentUrl();
            }
            Assert.assertTrue(postLoginUrl.contains("/sell"), "Failed to redirect to Sell page after login! Current URL: " + postLoginUrl);
        } else {
            System.out.println("Already on Sell page (Session active).");
        }

        // 3. Get image file from src/test/java/images folder or generate it there if missing
        File dummyImage = new File("src/test/java/images/social_square_1080x1080_235kb.jpg");
        if (!dummyImage.exists()) {
            dummyImage = new File("src/test/java/images/test_artwork_upload.jpg");
            if (!dummyImage.exists()) {
                dummyImage.getParentFile().mkdirs();
                BufferedImage img = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
                ImageIO.write(img, "jpg", dummyImage);
            }
        }
        String absoluteImagePath = dummyImage.getAbsolutePath();
        System.out.println("Uploading dummy image from: " + absoluteImagePath);

        // 4. Fill in Artwork details
        long timestamp = System.currentTimeMillis();
        String title = "Automated Painting " + timestamp;
        sellPage.enterArtworkTitle(title);
        sellPage.enterMedium("Oil on canvas");
        sellPage.selectCategory("Paintings");
        sellPage.enterDescription("This is a beautiful painting created by Selenium automation script.");
        sellPage.enterPrice("1500");

        // 5. Upload Image
        sellPage.uploadImage(absoluteImagePath);
        Thread.sleep(3000); // Wait for preview to render

        // 6. Verify Preview is shown
        Assert.assertTrue(sellPage.isImagePreviewDisplayed(), "Image preview is not displayed after upload!");

        // 7. Submit Listing
        sellPage.clickSubmitListing();

        // 8. Verify Success Toast (wait for it immediately without sleeping first)
        Assert.assertTrue(sellPage.isSuccessToastDisplayed(), "Success toast notification not displayed!");
        String toastText = sellPage.getToastText();
        System.out.println("Toast message displayed: " + toastText);
        Assert.assertTrue(toastText.toLowerCase().contains("success") || toastText.toLowerCase().contains("list") || toastText.toLowerCase().contains("created") || toastText.toLowerCase().contains("add"), 
            "Toast message does not indicate success: " + toastText);

        // 9. Verify Artwork in Listing (navigate to Categories Paintings filter and check)
        sellPage.openPage("https://art-share-store.lovable.app/categories?category=painting");
        Thread.sleep(4000); // Allow list to render
        
        org.openqa.selenium.By productNamesLocator = org.openqa.selenium.By.xpath("//a[contains(@href, '/artwork/')]//h3 | //a[contains(@href, '/artwork/')]/following-sibling::h3");
        java.util.List<org.openqa.selenium.WebElement> elements = driver.findElements(productNamesLocator);
        boolean found = false;
        for (org.openqa.selenium.WebElement el : elements) {
            if (el.getText().contains(title)) {
                found = true;
                break;
            }
        }
        Assert.assertTrue(found, "The newly published artwork '" + title + "' was not found in the listings!");
    }
}
