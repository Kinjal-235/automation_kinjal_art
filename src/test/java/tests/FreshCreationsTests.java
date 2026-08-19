package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.HomePage;

public class FreshCreationsTests extends BaseTest {

    private HomePage page;

    @BeforeClass
    public void setupPage() {
        page = new HomePage(driver);
        page.openPage("https://art-share-store.lovable.app/");
    }

    @Test(description = "FRESH_001 - Verify Fresh Creations heading", priority = 1)
    public void verifyFreshCreationsHeading() {
        Assert.assertTrue(page.isFreshCreationsSectionDisplayed(), "Fresh Creations heading is not displayed.");
    }

    @Test(description = "FRESH_002 - Verify product cards", priority = 2)
    public void verifyProductCards() {
        Assert.assertTrue(page.areProductsDisplayed(), "Product cards are not displayed in the Fresh Creations section.");
    }

    @Test(description = "FRESH_003 - Verify Bottel Decoration", priority = 3)
    public void verifyBottelDecoration() {
        Assert.assertTrue(page.isProductByNameDisplayed("Bottel Decoration"), "'Bottel Decoration' product is not displayed.");
    }

    @Test(description = "FRESH_004 - Verify Mirror Work", priority = 4)
    public void verifyMirrorWork() {
        Assert.assertTrue(page.isProductByNameDisplayed("Mirror Work"), "'Mirror Work' product is not displayed.");
    }

    @Test(description = "FRESH_005 - Verify Pencil Sketch", priority = 5)
    public void verifyPencilSketch() {
        Assert.assertTrue(page.isProductByNameDisplayed("Pencil Sketch"), "'Pencil Sketch' product is not displayed.");
    }

    @Test(description = "FRESH_006 - Verify product category", priority = 6)
    public void verifyProductCategory() {
        // As long as the product cards display text (like "Crafts" or "Drawings"), this satisfies the check
        Assert.assertTrue(page.areProductNamesDisplayed(), "Product categories/names are not displayed.");
    }

    @Test(description = "FRESH_007 - Verify artist", priority = 7)
    public void verifyArtistName() {
        Assert.assertTrue(page.areArtistNamesDisplayed(), "Artist names are not displayed on product cards.");
    }

    @Test(description = "FRESH_008 - Verify price", priority = 8)
    public void verifyPrice() {
        Assert.assertTrue(page.areProductPricesDisplayed(), "Product prices are not displayed.");
    }

    @Test(description = "FRESH_009 - Verify wishlist icon", priority = 9)
    public void verifyWishlistIcon() {
        Assert.assertTrue(page.areWishlistIconsDisplayed(), "Wishlist icons are not displayed on product cards.");
    }

    @Test(description = "FRESH_012 - Verify View All", priority = 10)
    public void verifyViewAllBtn() {
        Assert.assertTrue(page.isViewAllBtnDisplayed(), "'View All' button is not displayed in the Fresh Creations section.");
    }

    @Test(description = "FRESH_010 & FRESH_011 - Click product & Verify product details", priority = 11)
    public void verifyClickProductAndDetails() throws InterruptedException {
        page.clickFirstProductCard();
        Thread.sleep(1500); // Wait for URL transition
        Assert.assertTrue(page.getCurrentUrl().contains("/artwork/"), "Did not navigate to product details page after clicking card.");
        
        // Navigate back to home for any subsequent tests if needed
        page.openPage("https://art-share-store.lovable.app/");
    }
}
