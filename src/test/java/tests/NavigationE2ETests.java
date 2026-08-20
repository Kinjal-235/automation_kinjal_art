package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.ArtworksPage;
import pages.ProductDetailsPage;

public class NavigationE2ETests extends BaseTest {

    private HomePage homePage;
    private ArtworksPage artworksPage;
    private ProductDetailsPage productPage;

    @BeforeClass
    public void setupPages() {
        homePage = new HomePage(driver);
        artworksPage = new ArtworksPage(driver);
        productPage = new ProductDetailsPage(driver);
    }

    @Test(description = "End-to-End: Navigate and Verify Artwork Details", priority = 1)
    public void verifyNavigationEndToEndFlow() throws InterruptedException {
        // 1. Home
        homePage.openPage("https://art-share-store.lovable.app/");
        Assert.assertTrue(homePage.isLogoDisplayed(), "Home page did not load correctly");
        
        // 2. Explore Collection
        homePage.clickExploreCollectionBtn();
        Thread.sleep(2000); // Wait for navigation
        
        // 3. All Artworks
        // Explore Collection likely brings us to the Categories page. 
        // We will click All Artworks if it exists as a separate filter/tab.
        try {
            homePage.clickAllArtworksBtn();
            Thread.sleep(2000);
        } catch (Exception e) {
            // Ignore if Explore Collection already placed us exactly on the All Artworks view
        }
        Assert.assertTrue(artworksPage.getCurrentUrl().contains("categories"), "Did not navigate to Artworks page");
        
        // 4. Select Artwork
        artworksPage.clickFirstArtworkCard();
        Thread.sleep(2000); // Wait for URL transition and page load
        
        // 5. Product Details
        Assert.assertTrue(productPage.getCurrentUrl().contains("/artwork/"), "Did not navigate to Product Details page");
        
        // 6. Verify Name
        Assert.assertTrue(productPage.isProductNameDisplayed(), "Product Name is not displayed");
        Assert.assertFalse(productPage.getProductName().isEmpty(), "Product Name is empty");
        
        // 7. Verify Artist
        Assert.assertTrue(productPage.isArtistNameDisplayed(), "Artist Name is not displayed");
        
        // 8. Verify Price
        Assert.assertTrue(productPage.isProductPriceDisplayed(), "Product Price is not displayed");
    }
}
