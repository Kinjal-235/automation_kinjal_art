package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.HomePage;

public class FooterTests extends BaseTest {

    private HomePage page;

    @BeforeClass
    public void setupPage() {
        page = new HomePage(driver);
        page.openPage("https://art-share-store.lovable.app/");
        page.scrollToBottom();
    }

    @Test(description = "FOOT_001 - Verify footer displayed", priority = 1)
    public void verifyFooterDisplayed() {
        Assert.assertTrue(page.isFooterDisplayed(), "Footer section is not displayed.");
    }

    @Test(description = "FOOT_002 - Verify All Artworks link", priority = 2)
    public void verifyAllArtworksLink() {
        Assert.assertTrue(page.isAllArtworksFooterLinkDisplayed(), "All Artworks link is not displayed in the footer.");
    }

    @Test(description = "FOOT_003 - Verify Paintings link", priority = 3)
    public void verifyPaintingsLink() {
        Assert.assertTrue(page.isPaintingsFooterLinkDisplayed(), "Paintings link is not displayed in the footer.");
    }

    @Test(description = "FOOT_004 - Verify Drawings link", priority = 4)
    public void verifyDrawingsLink() {
        Assert.assertTrue(page.isDrawingsFooterLinkDisplayed(), "Drawings link is not displayed in the footer.");
    }

    @Test(description = "FOOT_005 - Verify Crafts link", priority = 5)
    public void verifyCraftsLink() {
        Assert.assertTrue(page.isCraftsFooterLinkDisplayed(), "Crafts link is not displayed in the footer.");
    }

    @Test(description = "FOOT_006 - Verify email", priority = 6)
    public void verifyEmailText() {
        Assert.assertTrue(page.isEmailFooterTextDisplayed(), "Email text is not displayed in the footer.");
    }

    @Test(description = "FOOT_007 - Verify WhatsApp", priority = 7)
    public void verifyWhatsappText() {
        Assert.assertTrue(page.isWhatsappFooterTextDisplayed(), "WhatsApp number is not displayed in the footer.");
    }

    @Test(description = "FOOT_008 - Verify location", priority = 8)
    public void verifyLocationText() {
        Assert.assertTrue(page.isLocationFooterTextDisplayed(), "Location text is not displayed in the footer.");
    }

    @Test(description = "FOOT_009 - Verify copyright", priority = 9)
    public void verifyCopyright() {
        Assert.assertTrue(page.isCopyrightDisplayed(), "Copyright symbol or text is not displayed in the footer.");
    }

    @Test(description = "FOOT_010 - Verify Back to Top", priority = 10)
    public void verifyBackToTop() throws InterruptedException {
        // Scroll slightly up and then back down to ensure the button triggers if it relies on scroll events
        page.scrollToBottom();
        
        // Let's ensure it's displayed
        Assert.assertTrue(page.isBackToTopBtnDisplayed(), "Back to Top button is not displayed after scrolling down.");
        
        // Let's click it
        page.clickBackToTopIfPresent();
        Thread.sleep(1500); // Wait for smooth scroll animation to finish
        
        // Assert we are at the top by checking if the main hero heading is now visible in the viewport
        Assert.assertTrue(page.isMainHeadingDisplayed(), "Did not scroll back to top; Main heading is not visible.");
    }
}
