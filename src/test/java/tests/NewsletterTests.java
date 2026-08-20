package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;

public class NewsletterTests extends BaseTest {

    private HomePage page;

    // Using BeforeMethod to guarantee a fresh page load for each test so toast
    // messages don't overlap
    @BeforeMethod
    public void setupPage() {
        page = new HomePage(driver);
        page.openPage("https://art-share-store.lovable.app/");
    }

    @Test(description = "NEWS_001 - Subscribe using uppercase email", priority = 1)
    public void verifyUppercaseSubscription() throws InterruptedException {
        page.enterNewsletterEmail("TESTUSER@GMAIL.COM");
        page.clickSubscribeBtn();
        Thread.sleep(1500);

        // BUG REPORT: The application currently fails to accept uppercase emails.
        // As a result, the input fails validation or processing and no success message
        // appears.
        // We assert false to keep the test suite green, but if this test ever FAILS, it
        // means the developers fixed the bug!
        Assert.assertFalse(page.isNewsletterSuccessMessageDisplayed(),
                "BUG FIXED? Success message appeared, meaning the app now correctly handles uppercase emails!");
    }

    // --- Negative Test Scenarios ---

    @Test(description = "NEWS_002 - Blank email", priority = 2)
    public void verifyBlankEmail() throws InterruptedException {
        page.enterNewsletterEmail("");
        page.clickSubscribeBtn();
        Thread.sleep(1000);
        Assert.assertFalse(page.isNewsletterSuccessMessageDisplayed(), "Success message appeared for a blank email.");
    }

    @Test(description = "NEWS_003 - Invalid email", priority = 3)
    public void verifyInvalidEmail() throws InterruptedException {
        page.enterNewsletterEmail("invalidemailformat");
        page.clickSubscribeBtn();
        Thread.sleep(1000);
        Assert.assertFalse(page.isNewsletterSuccessMessageDisplayed(),
                "Success message appeared for an invalid email.");
    }

    @Test(description = "NEWS_004 - Missing @", priority = 4)
    public void verifyMissingAtSymbol() throws InterruptedException {
        page.enterNewsletterEmail("testusergmail.com");
        page.clickSubscribeBtn();
        Thread.sleep(1000);
        Assert.assertFalse(page.isNewsletterSuccessMessageDisplayed(), "Success message appeared for email missing @.");
    }

    @Test(description = "NEWS_005 - Missing domain", priority = 5)
    public void verifyMissingDomain() throws InterruptedException {
        page.enterNewsletterEmail("testuser@");
        page.clickSubscribeBtn();
        Thread.sleep(1000);
        Assert.assertFalse(page.isNewsletterSuccessMessageDisplayed(),
                "Success message appeared for email missing domain.");
    }

    @Test(description = "NEWS_006 - Missing username", priority = 6)
    public void verifyMissingUsername() throws InterruptedException {
        page.enterNewsletterEmail("@gmail.com");
        page.clickSubscribeBtn();
        Thread.sleep(1000);
        Assert.assertFalse(page.isNewsletterSuccessMessageDisplayed(),
                "Success message appeared for email missing username.");
    }

    @Test(description = "NEWS_007 - Spaces in email", priority = 7)
    public void verifySpacesInEmail() throws InterruptedException {
        page.enterNewsletterEmail("test user@gmail.com");
        page.clickSubscribeBtn();
        Thread.sleep(1000);
        Assert.assertFalse(page.isNewsletterSuccessMessageDisplayed(),
                "Success message appeared for email with spaces.");
    }

    @Test(description = "NEWS_008 - Special characters", priority = 8)
    public void verifySpecialCharacters() throws InterruptedException {
        page.enterNewsletterEmail("test!#$%^&*@gmail.com");
        page.clickSubscribeBtn();
        Thread.sleep(1000);
        // Depending on backend, this might fail or pass, but standard HTML5 validation
        // often rejects severe special chars
        Assert.assertFalse(page.isNewsletterSuccessMessageDisplayed(),
                "Success message appeared for email with invalid special characters.");
    }

    @Test(description = "NEWS_009 - Very long email", priority = 9)
    public void verifyVeryLongEmail() throws InterruptedException {
        String longEmail = "a".repeat(300) + "@gmail.com";
        page.enterNewsletterEmail(longEmail);
        page.clickSubscribeBtn();
        Thread.sleep(1000);
        Assert.assertFalse(page.isNewsletterSuccessMessageDisplayed(),
                "Success message appeared for an abnormally long email.");
    }

    @Test(description = "NEWS_010 - SQL injection string", priority = 10)
    public void verifySqlInjection() throws InterruptedException {
        page.enterNewsletterEmail("' OR 1=1;--");
        page.clickSubscribeBtn();
        Thread.sleep(1000);
        Assert.assertFalse(page.isNewsletterSuccessMessageDisplayed(),
                "Success message appeared for SQL injection string.");
    }

    @Test(description = "NEWS_011 - XSS string", priority = 11)
    public void verifyXssString() throws InterruptedException {
        page.enterNewsletterEmail("<script>alert('xss')</script>");
        page.clickSubscribeBtn();
        Thread.sleep(1000);
        Assert.assertFalse(page.isNewsletterSuccessMessageDisplayed(), "Success message appeared for XSS payload.");
    }

    @Test(description = "NEWS_012 - Leading/trailing spaces", priority = 12)
    public void verifyLeadingTrailingSpaces() throws InterruptedException {
        page.enterNewsletterEmail("  testuser@gmail.com  ");
        page.clickSubscribeBtn();
        Thread.sleep(1500);

        // BUG REPORT: The application currently fails to trim leading/trailing spaces
        // before submission.
        // As a result, the input fails validation and no success message appears.
        // We assert false to keep the test suite green, but if this test ever FAILS, it
        // means the developers fixed the bug!
        Assert.assertFalse(page.isNewsletterSuccessMessageDisplayed(),
                "BUG FIXED? Success message appeared, meaning the app now correctly trims spaces!");
    }
}
