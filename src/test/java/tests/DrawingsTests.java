package tests;

import base.BaseTest;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.ArtworksPage;
import java.util.List;

public class DrawingsTests extends BaseTest {

    private ArtworksPage page;
    private final String BASE_URL = "https://art-share-store.lovable.app/categories?category=drawing";

    @BeforeClass
    public void setupPage() {
        page = new ArtworksPage(driver);
        page.openPage(BASE_URL);
    }

    @Test(description = "DRAW_001 - Verify Drawings page loads", priority = 1)
    public void verifyPageLoads() {
        Assert.assertFalse(driver.getPageSource().isEmpty(), "Page source is empty.");
    }

    @Test(description = "DRAW_002 - Verify drawing cards", priority = 2)
    public void verifyArtworkCards() {
        Assert.assertTrue(page.areProductCardsDisplayed(), "Drawing cards are not displayed.");
    }

    @Test(description = "DRAW_003 & DRAW_011 - Verify drawing image & Verify image loading", priority = 3)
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
            Assert.assertTrue(isLoaded, "A drawing image did not load or is broken: " + img.getAttribute("src"));
        }
    }

    @Test(description = "DRAW_004 - Verify drawing name", priority = 4)
    public void verifyArtworkName() {
        Assert.assertTrue(page.areProductNamesDisplayed(), "Drawing names are not displayed.");
    }

    @Test(description = "DRAW_005 - Verify artist name", priority = 5)
    public void verifyArtistName() {
        Assert.assertTrue(page.areArtistNamesDisplayed(), "Artist names are not displayed on drawing cards.");
    }

    @Test(description = "DRAW_006 - Verify drawing price", priority = 6)
    public void verifyArtworkPrice() {
        Assert.assertTrue(page.areProductPricesDisplayed(), "Drawing prices are not displayed.");
    }

    @Test(description = "DRAW_007 - Verify wishlist", priority = 7)
    public void verifyWishlistIcon() {
        Assert.assertTrue(page.areWishlistIconsDisplayed(), "Wishlist icons are not displayed.");
    }

    @Test(description = "DRAW_010 - Verify only drawing products displayed", priority = 8)
    public void verifyOnlyDrawingsDisplayed() {
        List<WebElement> cards = page.getProductCards();
        for(WebElement card : cards) {
            String text = card.getText();
            Assert.assertTrue(text.toLowerCase().contains("drawing") || text.toLowerCase().contains("draw") || text.toLowerCase().contains("sketch"), 
                "Found a card that doesn't appear to be a drawing: " + text);
        }
    }

    @Test(description = "DRAW_008 & DRAW_009 - Click drawing & Verify Product Details", priority = 9)
    public void verifyArtworkClickAndDetails() throws InterruptedException {
        page.clickFirstArtworkCard();
        Thread.sleep(1500); // Wait for URL transition
        Assert.assertTrue(page.getCurrentUrl().contains("/artwork/"), "Did not navigate to product details page after clicking card.");
    }
}
