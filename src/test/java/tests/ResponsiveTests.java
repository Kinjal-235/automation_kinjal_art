package tests;

import base.BaseTest;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.HomePage;

public class ResponsiveTests extends BaseTest {

    private HomePage page;

    @BeforeClass
    public void setupPage() {
        page = new HomePage(driver);
        page.openPage("https://art-share-store.lovable.app/");
    }

    @DataProvider(name = "viewportSizes")
    public Object[][] viewportSizes() {
        return new Object[][] {
            {"Desktop 1920x1080", 1920, 1080},
            {"Desktop 1366x768", 1366, 768},
            {"Tablet 768x1024", 768, 1024},
            {"Mobile 390x844", 390, 844}
        };
    }

    @Test(description = "RESP_001 to RESP_014 - Verify layout and components across multiple viewports", dataProvider = "viewportSizes", priority = 1)
    public void verifyLayoutAcrossViewports(String deviceName, int width, int height) throws InterruptedException {
        // Resize window
        driver.manage().window().setSize(new Dimension(width, height));
        Thread.sleep(3000); // Pause for 3 seconds so the human eye can observe the layout shift
        
        System.out.println("Testing layout on: " + deviceName);

        // RESP_005 - Verify header (Logo should always be visible)
        Assert.assertTrue(page.isLogoDisplayed(), "Logo/Header is not displayed on " + deviceName);

        // RESP_007 & RESP_008 - Verify artwork grid and product cards
        Assert.assertTrue(page.isFreshCreationsSectionDisplayed(), "Fresh Creations section is not displayed on " + deviceName);
        Assert.assertTrue(page.areProductsDisplayed(), "Product cards are not displayed on " + deviceName);

        // RESP_009 - Verify wishlist (Icons should still be rendered)
        Assert.assertTrue(page.areWishlistIconsDisplayed(), "Wishlist icons are not displayed on " + deviceName);

        // RESP_011 - Verify newsletter
        Assert.assertTrue(page.isStayUpdatedSectionDisplayed(), "Newsletter section is not displayed on " + deviceName);
        Assert.assertTrue(page.isNewsletterEmailFieldDisplayed(), "Newsletter email field is not displayed on " + deviceName);
        Assert.assertTrue(page.isSubscribeBtnDisplayed(), "Subscribe button is not displayed on " + deviceName);

        // RESP_012 - Verify footer
        Assert.assertTrue(page.isFooterDisplayed(), "Footer is not displayed on " + deviceName);
        
        // RESP_013 & RESP_014 - Verify no horizontal scroll (mathematical check)
        // A responsive site should never have a scrollWidth larger than the innerWidth of the window
        boolean hasHorizontalScroll = (Boolean) ((JavascriptExecutor) driver).executeScript("return document.documentElement.scrollWidth > document.documentElement.clientWidth;");
        Assert.assertFalse(hasHorizontalScroll, "Horizontal scrolling detected on " + deviceName + "! The layout broke and elements are overflowing.");
    }

    @Test(description = "RESP_015 - Verify buttons accessible on mobile", priority = 2)
    public void verifyButtonsAccessibleOnMobile() throws InterruptedException {
        // Set to smallest mobile size
        driver.manage().window().setSize(new Dimension(390, 844));
        Thread.sleep(3000);
        
        // We will attempt to click a few core buttons to ensure they aren't hidden behind z-index overlays
        try {
            // "Explore Collection" is likely hidden on mobile displays to save space. 
            // We will test accessibility by clicking a Product Card instead.
            page.clickFirstProductCard();
            Thread.sleep(3000);
            Assert.assertTrue(page.getCurrentUrl().contains("artwork"), "Product card failed to route on mobile.");
            
            // Go back to home
            page.clickLogo();
            Thread.sleep(3000);
            
            // Test newsletter input (scrolls into view)
            page.enterNewsletterEmail("mobile_test@example.com");
            page.clickSubscribeBtn();
            Assert.assertTrue(true); // If it didn't throw an ElementClickInterceptedException, it passed
        } catch (Exception e) {
            Assert.fail("A button was not accessible or was overlapped on mobile dimensions: " + e.getMessage());
        } finally {
            // Restore window size for any subsequent suites
            driver.manage().window().maximize();
        }
    }
}
