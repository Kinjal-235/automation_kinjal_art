package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.ProductDetailsPage;
import pages.WishlistPage;

public class WishlistE2ETests extends BaseTest {

    private HomePage homePage;
    private ProductDetailsPage productPage;
    private WishlistPage wishlistPage;

    @BeforeClass
    public void setupPages() {
        homePage = new HomePage(driver);
        productPage = new ProductDetailsPage(driver);
        wishlistPage = new WishlistPage(driver);
    }

    @Test(description = "End-to-End: Add to Wishlist and Remove", priority = 1)
    public void verifyWishlistEndToEndFlow() throws InterruptedException {
        // 1. Home
        homePage.openPage("https://art-share-store.lovable.app/");
        Assert.assertTrue(homePage.areProductsDisplayed(), "Products are not displayed on Home page");
        
        // Let's grab the name of the first product to verify it later
        homePage.clickFirstProductCard();
        
        // 2. Artwork (Product Details)
        Thread.sleep(2000); // Wait for URL transition and page load
        Assert.assertTrue(productPage.getCurrentUrl().contains("/artwork/"), "Did not navigate to Artwork page");
        
        String expectedArtworkName = productPage.getProductName();
        Assert.assertFalse(expectedArtworkName.isEmpty(), "Artwork name is missing on Product Details page");

        // 3. Wishlist (Add to wishlist)
        productPage.clickWishlistBtn();
        Thread.sleep(1500); // Give React state time to update local storage / database
        
        // 4. Wishlist Page
        wishlistPage.openPage("https://art-share-store.lovable.app/wishlist");
        Thread.sleep(2000); // Wait for Wishlist page to load
        
        // 5. Verify Artwork
        Assert.assertTrue(wishlistPage.isWishlistContainerDisplayed(), "Wishlist container is not displayed");
        int initialCount = wishlistPage.getWishlistItemCount();
        Assert.assertTrue(initialCount > 0, "Wishlist is empty, item was not added!");
        
        // Verify it's the exact same artwork we added
        String actualArtworkName = wishlistPage.getFirstWishlistItemName();
        Assert.assertTrue(actualArtworkName.contains(expectedArtworkName) || expectedArtworkName.contains(actualArtworkName), 
            "The artwork in the wishlist (" + actualArtworkName + ") does not match the one we added (" + expectedArtworkName + ")!");
        
        // 6. Remove
        wishlistPage.removeFirstWishlistItem();
        Thread.sleep(1500); // Give React state time to process the removal
        
        // 7. Verify Removed
        int newCount = wishlistPage.getWishlistItemCount();
        Assert.assertEquals(newCount, initialCount - 1, "The artwork was not removed from the wishlist!");
    }
}
