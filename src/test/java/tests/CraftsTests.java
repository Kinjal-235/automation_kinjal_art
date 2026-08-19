package tests;

import base.BaseTest;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.ArtworksPage;
import java.util.List;

public class CraftsTests extends BaseTest {

    private ArtworksPage page;
    private final String BASE_URL = "https://art-share-store.lovable.app/categories?category=craft";

    @BeforeClass
    public void setupPage() {
        page = new ArtworksPage(driver);
        page.openPage(BASE_URL);
    }

    @Test(description = "CRAFT_001 - Verify Crafts page loads", priority = 1)
    public void verifyPageLoads() {
        Assert.assertFalse(driver.getPageSource().isEmpty(), "Page source is empty.");
    }

    @Test(description = "CRAFT_002 - Verify craft cards", priority = 2)
    public void verifyArtworkCards() {
        Assert.assertTrue(page.areProductCardsDisplayed(), "Craft cards are not displayed.");
    }

    @Test(description = "CRAFT_003 & CRAFT_011 - Verify craft image & Verify image loading", priority = 3)
    public void verifyArtworkImages() throws InterruptedException {
        List<WebElement> images = page.getProductImages();
        for (WebElement img : images) {
            // Scroll to image to trigger lazy-loading
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});", img);
            
            boolean isLoaded = false;
            // Poll for up to 2.5 seconds to allow large Supabase images to download
            for (int i = 0; i < 10; i++) {
                isLoaded = (Boolean) ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("return arguments[0].complete && typeof arguments[0].naturalWidth != 'undefined' && arguments[0].naturalWidth > 0", img);
                if (isLoaded) break;
                Thread.sleep(250);
            }
            Assert.assertTrue(isLoaded, "A craft image did not load or is broken: " + img.getAttribute("src"));
        }
    }

    @Test(description = "CRAFT_004 - Verify craft name", priority = 4)
    public void verifyArtworkName() {
        Assert.assertTrue(page.areProductNamesDisplayed(), "Craft names are not displayed.");
    }

    @Test(description = "CRAFT_005 - Verify artist name", priority = 5)
    public void verifyArtistName() {
        Assert.assertTrue(page.areArtistNamesDisplayed(), "Artist names are not displayed on craft cards.");
    }

    @Test(description = "CRAFT_006 - Verify craft price", priority = 6)
    public void verifyArtworkPrice() {
        Assert.assertTrue(page.areProductPricesDisplayed(), "Craft prices are not displayed.");
    }

    @Test(description = "CRAFT_007 - Verify wishlist", priority = 7)
    public void verifyWishlistIcon() {
        Assert.assertTrue(page.areWishlistIconsDisplayed(), "Wishlist icons are not displayed.");
    }

    @Test(description = "CRAFT_010 - Verify only craft products displayed", priority = 8)
    public void verifyOnlyCraftsDisplayed() {
        List<WebElement> cards = page.getProductCards();
        for(WebElement card : cards) {
            String text = card.getText();
            Assert.assertTrue(text.toLowerCase().contains("craft"), 
                "Found a card that doesn't appear to be a craft: " + text);
        }
    }

    @Test(description = "CRAFT_008 & CRAFT_009 - Click craft & Verify Product Details", priority = 9)
    public void verifyArtworkClickAndDetails() throws InterruptedException {
        page.clickFirstArtworkCard();
        Thread.sleep(1500); // Wait for URL transition
        Assert.assertTrue(page.getCurrentUrl().contains("/artwork/"), "Did not navigate to product details page after clicking card.");
    }
}
