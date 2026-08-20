package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import java.time.Duration;
import java.util.List;

public class TempDumpTest extends BaseTest {
    @Test
    public void dumpUserProfileMenu() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            
            // Navigate to Auth page and log in
            driver.get("https://art-share-store.lovable.app/auth");
            Thread.sleep(3000); 
            
            WebElement emailInput = wait.until(ExpectedConditions.elementToBeClickable(By.id("signin-email")));
            emailInput.sendKeys("kinjalshukla85@gmail.com");
            
            WebElement passwordInput = wait.until(ExpectedConditions.elementToBeClickable(By.id("signin-password")));
            passwordInput.sendKeys("Moneymagnet@2026");
            
            WebElement submitBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(text(), 'Sign in')]")
            ));
            submitBtn.click();
            Thread.sleep(5000); // Wait for redirect to dashboard
            
            // Click User Profile button in the header
            WebElement userProfileBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@aria-label='User Profile']")
            ));
            userProfileBtn.click();
            System.out.println("Clicked User Profile button.");
            Thread.sleep(2000); // Allow dropdown to render
            
            // Find all items inside the dropdown/popover menu
            List<WebElement> menuItems = driver.findElements(By.xpath("//*[contains(@role, 'menuitem')] | //*[contains(@class, 'radix')] | //div[contains(@class, 'popover')]//*"));
            System.out.println("Found " + menuItems.size() + " elements in the user profile menu area.");
            
            for (int i = 0; i < menuItems.size(); i++) {
                WebElement item = menuItems.get(i);
                String txt = item.getText().trim();
                if (!txt.isEmpty()) {
                    System.out.println("Item " + i + ": tag=" + item.getTagName() + ", text='" + txt + "', role=" + item.getAttribute("role"));
                }
            }
            
            // Let's also print the entire page source just to be absolutely sure
            String pageSource = driver.getPageSource();
            System.out.println("Page source length: " + pageSource.length());
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
