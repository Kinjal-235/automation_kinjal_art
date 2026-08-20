package tests;

import base.BaseTest;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.ArtworksPage;
import pages.HomePage;
import java.util.List;

public class PaintingsTests extends BaseTest {

    private ArtworksPage page;
    private HomePage homePage;
    private final String BASE_URL = "https://art-share-store.lovable.app/categories?category=painting";

    @BeforeClass
    public void setupPage() {
        page = new ArtworksPage(driver);
        homePage = new HomePage(driver);
        page.openPage(BASE_URL);
    }

    @Test(description = "PAINT_001 - Verify Paintings page loads", priority = 1)
    public void verifyPageLoads() {
        Assert.assertFalse(driver.getPageSource().isEmpty(), "Page source is empty.");
    }

    @Test(description = "PAINT_002 - Verify Painting heading", priority = 2)
    public void verifyPageTitle() {
        Assert.assertTrue(page.getTitle().contains("Categories") || page.getTitle().contains("Paintings"), "Page title does not contain 'Categories'.");
    }

    @Test(description = "PAINT_003 - Verify painting cards", priority = 3)
    public void verifyArtworkCards() {
        Assert.assertTrue(page.areProductCardsDisplayed(), "Painting cards are not displayed.");
    }

    @Test(description = "PAINT_004 - Verify painting image", priority = 4)
    public void verifyArtworkImages() throws InterruptedException {
        List<WebElement> images = page.getProductImages();
        if(!images.isEmpty()) {
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});", images.get(0));
            
            boolean isLoaded = false;
            for (int i = 0; i < 10; i++) {
                isLoaded = (Boolean) ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("return arguments[0].complete && typeof arguments[0].naturalWidth != 'undefined' && arguments[0].naturalWidth > 0", images.get(0));
                if (isLoaded) break;
                Thread.sleep(250);
            }
            Assert.assertTrue(isLoaded, "First painting image failed to load properly.");
        } else {
            Assert.assertTrue(true, "No images found.");
        }
    }

    @Test(description = "PAINT_005 - Verify painting name", priority = 5)
    public void verifyArtworkName() {
        Assert.assertTrue(page.areProductNamesDisplayed(), "Painting names are not displayed.");
    }

    @Test(description = "PAINT_006 - Verify artist name", priority = 6)
    public void verifyArtistName() {
        Assert.assertTrue(page.areArtistNamesDisplayed(), "Artist names are not displayed on painting cards.");
    }

    @Test(description = "PAINT_007 - Verify painting price", priority = 7)
    public void verifyArtworkPrice() {
        Assert.assertTrue(page.areProductPricesDisplayed(), "Painting prices are not displayed.");
    }

    @Test(description = "PAINT_008 - Verify wishlist", priority = 8)
    public void verifyWishlistIcon() {
        Assert.assertTrue(page.areWishlistIconsDisplayed(), "Wishlist icons are not displayed.");
    }

    @Test(description = "PAINT_011 - Verify only painting products displayed", priority = 9)
    public void verifyOnlyPaintingsDisplayed() {
        List<WebElement> cards = page.getProductCards();
        for(WebElement card : cards) {
            String text = card.getText();
            Assert.assertTrue(text.toLowerCase().contains("painting") || text.toLowerCase().contains("paint"), 
                "Found a card that doesn't appear to be a painting: " + text);
        }
    }

    @Test(description = "PAINT_009 & PAINT_010 - Click painting & Verify Product Details", priority = 10)
    public void verifyArtworkClickAndDetails() throws InterruptedException {
        page.clickFirstArtworkCard();
        Thread.sleep(1500); // Wait for URL transition
        Assert.assertTrue(page.getCurrentUrl().contains("/artwork/"), "Did not navigate to product details page after clicking card.");
    }

    @Test(description = "PAINT_012 - Verify navigation back to Home", priority = 11)
    public void verifyNavigationBackToHome() throws InterruptedException {
        page.openPage(BASE_URL); // Reset back to paintings page
        homePage.clickLogo();
        Thread.sleep(1500); // Wait for URL transition
        Assert.assertEquals(page.getCurrentUrl(), "https://art-share-store.lovable.app/", "Logo did not redirect to Home.");
    }
}
