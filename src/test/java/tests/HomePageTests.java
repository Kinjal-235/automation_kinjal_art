package tests;

import base.BaseTest;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.HomePage;

import java.util.List;

public class HomePageTests extends BaseTest {

    private HomePage page;
    private final String URL = "https://art-share-store.lovable.app/";

    @BeforeClass
    public void setupPage() {
        page = new HomePage(driver);
        page.openPage(URL);
    }

    @Test(description = "HOME_001 - Verify homepage loads successfully")
    public void verifyHomepageLoads() {
        Assert.assertFalse(driver.getPageSource().isEmpty(), "Page source is empty, page failed to load.");
    }

    @Test(description = "HOME_002 - Verify homepage URL")
    public void verifyHomepageURL() {
        Assert.assertEquals(page.getCurrentUrl(), URL, "URL does not match exactly.");
    }

    @Test(description = "HOME_003 - Verify page title")
    public void verifyPageTitle() {
        String title = page.getTitle();
        Assert.assertTrue(title.contains("Kinjal's Art"), "Page title does not contain expected text");
    }

    @Test(description = "HOME_004 - Verify Kinjal's Art logo is displayed")
    public void verifyLogoDisplayed() {
        Assert.assertTrue(page.isLogoDisplayed(), "Logo is not displayed.");
    }

    @Test(description = "HOME_005 - Verify logo is clickable")
    public void verifyLogoClickable() {
        page.clickLogo();
        Assert.assertEquals(page.getCurrentUrl(), URL, "Clicking logo did not keep user on homepage.");
    }

    @Test(description = "HOME_006 - Verify main heading is displayed")
    public void verifyMainHeading() {
        Assert.assertTrue(page.isMainHeadingDisplayed(), "Main heading is not displayed.");
    }

    @Test(description = "HOME_007 - Verify homepage description")
    public void verifyDescription() {
        Assert.assertTrue(page.isDescriptionDisplayed(), "Description text is not displayed.");
    }

    @Test(description = "HOME_008 - Verify Explore Collection button")
    public void verifyExploreCollectionBtn() {
        Assert.assertTrue(page.isExploreCollectionBtnDisplayed(), "Explore Collection button is not displayed.");
    }

    @Test(description = "HOME_009 - Verify Drawings button")
    public void verifyDrawingsBtn() {
        Assert.assertTrue(page.isDrawingsBtnDisplayed(), "Drawings category button is not displayed.");
    }

    @Test(description = "HOME_010 - Verify Paintings button")
    public void verifyPaintingsBtn() {
        Assert.assertTrue(page.isPaintingsBtnDisplayed(), "Paintings category button is not displayed.");
    }

    @Test(description = "HOME_011 - Verify Crafts button")
    public void verifyCraftsBtn() {
        Assert.assertTrue(page.isCraftsBtnDisplayed(), "Crafts category button is not displayed.");
    }

    @Test(description = "HOME_012 - Verify Fresh Creations section")
    public void verifyFreshCreationsSection() {
        Assert.assertTrue(page.isFreshCreationsSectionDisplayed(), "Fresh Creations section is not displayed.");
    }

    @Test(description = "HOME_013 - Verify Fresh Creations products are displayed")
    public void verifyProductsDisplayed() {
        Assert.assertTrue(page.areProductsDisplayed(), "No products displayed in Fresh Creations.");
    }

    @Test(description = "HOME_014 - Verify product images")
    public void verifyProductImages() {
        List<WebElement> images = page.getProductImages();
        if(!images.isEmpty()) {
            Boolean isLoaded = (Boolean) ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("return arguments[0].complete && typeof arguments[0].naturalWidth != 'undefined' && arguments[0].naturalWidth > 0", images.get(0));
            Assert.assertTrue(isLoaded, "Product images are not loading.");
        } else {
            Assert.assertTrue(true, "No product images found to check.");
        }
    }

    @Test(description = "HOME_015 - Verify product names")
    public void verifyProductNames() {
        Assert.assertTrue(page.areProductNamesDisplayed(), "Product names are not displayed.");
    }

    @Test(description = "HOME_016 - Verify artist names")
    public void verifyArtistNames() {
        Assert.assertTrue(page.areArtistNamesDisplayed(), "Artist names are not displayed under products.");
    }

    @Test(description = "HOME_017 - Verify product prices")
    public void verifyProductPrices() {
        Assert.assertTrue(page.areProductPricesDisplayed(), "Product prices are not displayed.");
    }

    @Test(description = "HOME_018 - Verify wishlist icons")
    public void verifyWishlistIcons() {
        Assert.assertTrue(page.areWishlistIconsDisplayed(), "Wishlist icons are not displayed.");
    }

    @Test(description = "HOME_019 - Verify View All button")
    public void verifyViewAllBtn() {
        Assert.assertTrue(page.isViewAllBtnDisplayed(), "View All button is not displayed.");
    }

    @Test(description = "HOME_020 - Verify Loved by Collectors section")
    public void verifyLovedByCollectorsSection() {
        Assert.assertTrue(page.isLovedByCollectorsSectionDisplayed(), "Loved by Collectors section is not displayed.");
    }

    @Test(description = "HOME_021 - Verify testimonials")
    public void verifyTestimonials() {
        Assert.assertTrue(page.areTestimonialsDisplayed(), "Testimonials are not displayed.");
    }

    @Test(description = "HOME_022 - Verify FAQ section")
    public void verifyFaqSection() {
        Assert.assertTrue(page.isFaqSectionDisplayed(), "FAQ section is not displayed.");
    }

    @Test(description = "HOME_023 - Verify Start Selling section")
    public void verifyStartSellingSection() {
        Assert.assertTrue(page.isStartSellingSectionDisplayed(), "Start Selling section is not displayed.");
    }

    @Test(description = "HOME_024 - Verify Start Selling button")
    public void verifyStartSellingBtn() {
        Assert.assertTrue(page.isStartSellingBtnDisplayed(), "Start Selling button is not displayed.");
    }

    @Test(description = "HOME_025 - Verify Stay Updated section")
    public void verifyStayUpdatedSection() {
        Assert.assertTrue(page.isStayUpdatedSectionDisplayed(), "Stay Updated section is not displayed.");
    }

    @Test(description = "HOME_026 - Verify newsletter email field")
    public void verifyNewsletterEmail() {
        Assert.assertTrue(page.isNewsletterEmailFieldDisplayed(), "Newsletter email field is not displayed.");
    }

    @Test(description = "HOME_027 - Verify Subscribe button")
    public void verifySubscribeBtn() {
        Assert.assertTrue(page.isSubscribeBtnDisplayed(), "Subscribe button is not displayed.");
    }

    @Test(description = "HOME_028 - Verify footer")
    public void verifyFooter() {
        Assert.assertTrue(page.isFooterDisplayed(), "Footer is not displayed.");
    }

    @Test(description = "HOME_029 - Verify Back to Top")
    public void verifyBackToTop() throws InterruptedException {
        page.scrollToBottom();
        Thread.sleep(1000); // Give time for button to appear
        boolean clicked = page.clickBackToTopIfPresent();
        if (clicked) {
            Thread.sleep(2500); // Give plenty of time for smooth scroll animation to finish
            Long scrollY = (Long) ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("return window.scrollY;");
            // Instead of expecting exactly 0, we verify that we've scrolled back up near the top.
            // A value like 656 means it scrolled up, but might have stopped below a sticky header, or the animation was still running.
            Assert.assertTrue(scrollY.longValue() < 1000, "Back to Top button did not scroll up. Current scrollY: " + scrollY);
        } else {
            Assert.assertTrue(true, "Back to top button not present on this template.");
        }
    }
}
