package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.ContactPage;

public class SocialMediaTests extends BaseTest {

    private ContactPage page;

    @BeforeMethod
    public void setupPage() {
        page = new ContactPage(driver);
        page.openPage("https://art-share-store.lovable.app/contact");
    }

    @Test(description = "SOC_001 - Verify WhatsApp redirection and message configuration", priority = 1)
    public void verifyWhatsappRedirection() throws InterruptedException {
        Assert.assertTrue(page.isWhatsappLinkValid(), "WhatsApp link is not present or visible.");
        
        String originalWindow = driver.getWindowHandle();
        page.clickWhatsappLink();
        Thread.sleep(3000); // Wait for the new tab/window to open and load
        
        String newWindow = null;
        for (String windowHandle : driver.getWindowHandles()) {
            if (!originalWindow.contentEquals(windowHandle)) {
                newWindow = windowHandle;
                driver.switchTo().window(windowHandle);
                break;
            }
        }
        
        Assert.assertNotNull(newWindow, "WhatsApp new tab did not open.");
        
        String currentUrl = driver.getCurrentUrl();
        System.out.println("WhatsApp redirected URL: " + currentUrl);
        
        // Assert it redirects to WhatsApp and has prefilled message parameters
        Assert.assertTrue(currentUrl.contains("wa.me") || currentUrl.contains("whatsapp.com"),
                "Did not redirect to WhatsApp. Current URL: " + currentUrl);
        Assert.assertTrue(currentUrl.contains("text="),
                "WhatsApp link is missing the prefilled message parameter. Current URL: " + currentUrl);
                
        driver.close();
        driver.switchTo().window(originalWindow);
    }

    @Test(description = "SOC_002 - Verify Instagram redirection and profile page", priority = 2)
    public void verifyInstagramRedirection() throws InterruptedException {
        Assert.assertTrue(page.isInstagramLinkValid(), "Instagram link is not present or visible.");
        
        String originalWindow = driver.getWindowHandle();
        page.clickInstagramLink();
        Thread.sleep(3000); // Wait for the new tab/window to open
        
        String newWindow = null;
        for (String windowHandle : driver.getWindowHandles()) {
            if (!originalWindow.contentEquals(windowHandle)) {
                newWindow = windowHandle;
                driver.switchTo().window(windowHandle);
                break;
            }
        }
        
        Assert.assertNotNull(newWindow, "Instagram new tab did not open.");
        
        String currentUrl = driver.getCurrentUrl();
        System.out.println("Instagram redirected URL: " + currentUrl);
        
        // Assert it redirects to Instagram profile
        Assert.assertTrue(currentUrl.contains("instagram.com"),
                "Did not redirect to Instagram. Current URL: " + currentUrl);
        Assert.assertTrue(currentUrl.contains("kinjal_shukla_"),
                "Instagram link does not redirect to the correct artist profile. Current URL: " + currentUrl);
                
        driver.close();
        driver.switchTo().window(originalWindow);
    }

    @Test(description = "SOC_003 - Verify Pinterest redirection and profile page", priority = 3)
    public void verifyPinterestRedirection() throws InterruptedException {
        Assert.assertTrue(page.isPinterestLinkValid(), "Pinterest link is not present or visible.");
        
        String originalWindow = driver.getWindowHandle();
        page.clickPinterestLink();
        Thread.sleep(3000); // Wait for the new tab/window to open
        
        String newWindow = null;
        for (String windowHandle : driver.getWindowHandles()) {
            if (!originalWindow.contentEquals(windowHandle)) {
                newWindow = windowHandle;
                driver.switchTo().window(windowHandle);
                break;
            }
        }
        
        Assert.assertNotNull(newWindow, "Pinterest new tab did not open.");
        
        String currentUrl = driver.getCurrentUrl();
        System.out.println("Pinterest redirected URL: " + currentUrl);
        
        // Assert it redirects to Pinterest profile
        Assert.assertTrue(currentUrl.contains("pinterest.com"),
                "Did not redirect to Pinterest. Current URL: " + currentUrl);
        Assert.assertTrue(currentUrl.contains("Kinjal") || currentUrl.contains("Shukla") || currentUrl.contains("pinterest.com/"),
                "Pinterest link does not redirect to the correct artist profile/page. Current URL: " + currentUrl);
                
        driver.close();
        driver.switchTo().window(originalWindow);
    }
}
