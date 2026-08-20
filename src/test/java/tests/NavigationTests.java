package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.HomePage;
import java.util.List;

public class NavigationTests extends BaseTest {

    private HomePage page;
    private final String BASE_URL = "https://art-share-store.lovable.app/";

    @BeforeClass
    public void setupPage() {
        page = new HomePage(driver);
    }

    // Logo Navigation
    @Test(description = "NAV_001 & NAV_002 - Click Kinjal's Art logo & Verify logo redirects to Home", priority = 1)
    public void verifyLogoNavigation() throws InterruptedException {
        page.openPage(BASE_URL + "meet-the-artist"); // Navigate away first
        page.clickLogo();
        Thread.sleep(1000);
        Assert.assertEquals(page.getCurrentUrl(), BASE_URL, "Logo did not redirect to Home.");
    }

    // Category Navigation
    @Test(description = "NAV_003 & NAV_004 - Click All Artworks & Verify All Artworks page opens", priority = 2)
    public void verifyAllArtworksNavigation() throws InterruptedException {
        page.openPage(BASE_URL);
        page.clickAllArtworksBtn();
        Thread.sleep(1000);
        Assert.assertTrue(page.getCurrentUrl().contains("/categories"), "All Artworks did not open correct page.");
    }

    @Test(description = "NAV_005 & NAV_006 - Click Paintings & Verify Paintings page opens", priority = 3)
    public void verifyPaintingsNavigation() throws InterruptedException {
        page.openPage(BASE_URL);
        page.clickPaintingsBtn();
        Thread.sleep(1000);
        Assert.assertTrue(page.getCurrentUrl().contains("category=painting"), "Paintings did not open correct page.");
    }

    @Test(description = "NAV_007 & NAV_008 - Click Drawings & Verify Drawings page opens", priority = 4)
    public void verifyDrawingsNavigation() throws InterruptedException {
        page.openPage(BASE_URL);
        page.clickDrawingsBtn();
        Thread.sleep(1000);
        Assert.assertTrue(page.getCurrentUrl().contains("category=drawing"), "Drawings did not open correct page.");
    }

    @Test(description = "NAV_009 & NAV_010 - Click Crafts & Verify Crafts page opens", priority = 5)
    public void verifyCraftsNavigation() throws InterruptedException {
        page.openPage(BASE_URL);
        page.clickCraftsBtn();
        Thread.sleep(1000);
        Assert.assertTrue(page.getCurrentUrl().contains("category=craft"), "Crafts did not open correct page.");
    }

    // CTA Navigation
    @Test(description = "NAV_011 & NAV_012 - Click Explore Collection & Verify Explore Collection opens correct page", priority = 6)
    public void verifyExploreCollectionNavigation() throws InterruptedException {
        page.openPage(BASE_URL);
        page.clickExploreCollectionBtn();
        Thread.sleep(1000);
        Assert.assertTrue(page.getCurrentUrl().contains("/categories"), "Explore Collection did not open correct page.");
    }

    @Test(description = "NAV_013 & NAV_014 - Click Start Selling & Verify Start Selling page", priority = 7)
    public void verifyStartSellingNavigation() throws InterruptedException {
        page.openPage(BASE_URL);
        page.clickStartSellingBtn();
        Thread.sleep(1500); // Wait for potential redirect
        String currentUrl = page.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/sell") || currentUrl.contains("/auth"), 
            "Start Selling did not open correct page. Actual URL was: " + currentUrl);
    }

    // Link Integrity
    @Test(description = "NAV_015 - Verify all navigation links have valid href", priority = 8)
    public void verifyAllLinksHaveValidHref() {
        page.openPage(BASE_URL);
        List<WebElement> links = driver.findElements(By.tagName("a"));
        for (WebElement link : links) {
            String href = link.getAttribute("href");
            if (href != null && !href.startsWith("mailto:") && !href.startsWith("tel:") && !href.startsWith("javascript:")) {
                Assert.assertFalse(href.trim().isEmpty(), "Found an empty href attribute in a navigation link.");
            }
        }
    }

    // Browser History
    @Test(description = "NAV_016 - Verify navigation after browser refresh", priority = 9)
    public void verifyNavigationAfterRefresh() throws InterruptedException {
        page.openPage(BASE_URL + "categories");
        driver.navigate().refresh();
        Thread.sleep(1000);
        Assert.assertTrue(page.getCurrentUrl().contains("/categories"), "URL changed after browser refresh.");
    }

    @Test(description = "NAV_017 & NAV_018 - Verify browser Back button & Forward button", priority = 10)
    public void verifyBrowserHistoryButtons() throws InterruptedException {
        page.openPage(BASE_URL);
        page.clickPaintingsBtn();
        Thread.sleep(1000);
        Assert.assertTrue(page.getCurrentUrl().contains("category=painting"));
        
        driver.navigate().back();
        Thread.sleep(1000);
        Assert.assertEquals(page.getCurrentUrl(), BASE_URL, "Back button did not return to Home.");
        
        driver.navigate().forward();
        Thread.sleep(1000);
        Assert.assertTrue(page.getCurrentUrl().contains("category=painting"), "Forward button did not return to Paintings.");
    }

    @Test(description = "NAV_019 - Verify Dashboard link in User Profile menu", priority = 11)
    public void verifyDashboardLinkInProfileMenu() throws InterruptedException {
        // 1. Log in first (requires authentication for User Profile menu to show items)
        page.openPage(BASE_URL + "auth");
        Thread.sleep(2500);
        
        try {
            driver.findElement(By.id("signin-email")).sendKeys("kinjalshukla85@gmail.com");
            driver.findElement(By.id("signin-password")).sendKeys("Moneymagnet@2026");
            driver.findElement(By.xpath("//button[@type='submit' and contains(text(), 'Sign in')]")).click();
            Thread.sleep(4000);
        } catch (Exception e) {
            System.out.println("Already logged in or failed to fill login form.");
        }
        
        // 2. Open Home Page
        page.openPage(BASE_URL);
        Thread.sleep(2000);
        
        // 3. Click User Profile button
        page.clickUserProfile();
        Thread.sleep(1500);
        
        // 4. Assert Dashboard link is displayed
        Assert.assertTrue(page.isDashboardLinkDisplayed(), "Dashboard link is not displayed in the User Profile menu.");
        
        // 5. Assert Dashboard link is below List Artwork
        Assert.assertTrue(page.isDashboardBelowListArtwork(), "Dashboard link is not placed below the 'List Artwork' link.");
        
        // 6. Click Dashboard link and verify navigation
        page.clickDashboardLink();
        Thread.sleep(2000);
        Assert.assertTrue(page.getCurrentUrl().contains("/dashboard"), "Dashboard link did not navigate to the dashboard page.");
    }
}
