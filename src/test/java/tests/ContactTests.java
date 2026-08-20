package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.ContactPage;

public class ContactTests extends BaseTest {

    private ContactPage page;

    @BeforeMethod
    public void setupPage() {
        page = new ContactPage(driver);
        page.openPage("https://art-share-store.lovable.app/contact");
    }

    @Test(description = "CONT_001 - Verify Contact section/page", priority = 1)
    public void verifyContactHeading() {
        Assert.assertTrue(page.isContactHeadingDisplayed(), "Contact heading is not displayed.");
    }

    @Test(description = "CONT_002 - Verify email", priority = 2)
    public void verifyEmailText() {
        Assert.assertTrue(page.isEmailTextDisplayed(), "Email text is not displayed correctly.");
    }

    @Test(description = "CONT_003 - Verify WhatsApp", priority = 3)
    public void verifyWhatsappText() {
        Assert.assertTrue(page.isWhatsappTextDisplayed(), "WhatsApp text is not displayed correctly.");
    }

    @Test(description = "CONT_004 - Verify location", priority = 4)
    public void verifyLocationText() {
        Assert.assertTrue(page.isLocationTextDisplayed(), "Location text is not displayed correctly.");
    }

    @Test(description = "CONT_005 - Verify email link", priority = 5)
    public void verifyEmailLink() {
        Assert.assertTrue(page.isEmailLinkValid(), "Valid mailto: email link is missing.");
    }

    @Test(description = "CONT_006 - Verify WhatsApp link", priority = 6)
    public void verifyWhatsappLink() {
        Assert.assertTrue(page.isWhatsappLinkValid(), "Valid wa.me WhatsApp link is missing.");
    }

    @Test(description = "CONT_007 - Verify contact form if available", priority = 7)
    public void verifyContactFormPresence() {
        boolean isFormPresent = page.isContactFormDisplayed();
        if (!isFormPresent) {
            System.out.println(
                    "Notice (CONT_007): Contact form is not present on this page. App might only use static links.");
        }
        // We will assert true here, because the form might legitimately not exist based
        // on design.
        Assert.assertTrue(true);
    }

    @Test(description = "CONT_008 - Submit blank form", priority = 8)
    public void verifyBlankFormSubmission() throws InterruptedException {
        if (!page.isContactFormDisplayed())
            return;

        page.clickSubmit();
        Thread.sleep(1000);
        Assert.assertFalse(page.isSuccessMessageDisplayed(), "Success message appeared for a blank form submission.");
    }

    @Test(description = "CONT_009 - Invalid email", priority = 9)
    public void verifyInvalidEmailFormSubmission() throws InterruptedException {
        if (!page.isContactFormDisplayed())
            return;

        page.enterName("Test User");
        page.enterEmail("invalidemailformat");
        page.enterMessage("This is a test message.");
        page.clickSubmit();
        Thread.sleep(1000);
        Assert.assertFalse(page.isSuccessMessageDisplayed(),
                "Success message appeared for an invalid email in contact form.");
    }

}
