package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ContactPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public ContactPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // --- Locators ---
    private By contactHeading = By.xpath("//h1[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'contact') or contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'get in touch')] | //h2[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'contact') or contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'get in touch')]");
    
    // Contact Info Text
    private By emailText = By.xpath("//*[contains(text(), 'kinjalshukla85@gmail.com')]");
    private By whatsappText = By.xpath("//*[contains(text(), '99090 49966') or contains(text(), '9909049966')]");
    private By locationText = By.xpath("//*[contains(text(), 'Ahmedabad') or contains(text(), 'Gujarat')]");
    
    // Links
    private By emailLink = By.xpath("//a[contains(@href, 'mailto:kinjalshukla85@gmail.com')]");
    private By whatsappLink = By.xpath("//a[contains(@href, 'wa.me')]");
    private By instagramLink = By.xpath("//a[contains(@href, 'instagram.com')]");
    private By pinterestLink = By.xpath("//a[contains(@href, 'pinterest.com')]");
    
    // Form Elements
    private By contactForm = By.xpath("//form");
    private By nameInput = By.xpath("//textarea/preceding::input[@type='text' or contains(@name, 'name') or contains(translate(@placeholder, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'name')]");
    private By emailInput = By.xpath("//textarea/preceding::input[@type='email' or contains(@name, 'email') or contains(translate(@placeholder, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'email')]");
    private By messageInput = By.xpath("//textarea");
    private By submitBtn = By.xpath("//form//button[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'send')] | //button[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'send message')]");
    
    private By successMessage = By.xpath("//*[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'success') or contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'sent') or contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'thank')]");

    // --- Actions ---
    public void openPage(String url) {
        driver.get(url);
    }
    
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public boolean isElementVisible(By locator) {
        try {
            WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});", element);
            Thread.sleep(500); // Visual pause
            return wait.until(ExpectedConditions.visibilityOf(element)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean areElementsVisible(By locator) {
        try {
            java.util.List<WebElement> elements = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
            if (elements.isEmpty()) return false;
            
            for (WebElement element : elements) {
                try {
                    if (element.isDisplayed()) {
                        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});", element);
                        Thread.sleep(500); // Visual pause
                        return true;
                    }
                } catch (Exception ignored) { }
            }
            
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});", elements.get(0));
            Thread.sleep(500); // Visual pause
            return wait.until(ExpectedConditions.visibilityOf(elements.get(0))).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isContactHeadingDisplayed() { return isElementVisible(contactHeading); }
    public boolean isEmailTextDisplayed() { return isElementVisible(emailText); }
    public boolean isWhatsappTextDisplayed() { return isElementVisible(whatsappText); }
    public boolean isLocationTextDisplayed() { return isElementVisible(locationText); }
    
    public boolean isEmailLinkValid() { return isElementVisible(emailLink); }
    public boolean isWhatsappLinkValid() { return isElementVisible(whatsappLink); }
    public boolean isInstagramLinkValid() { return isElementVisible(instagramLink); }
    public boolean isPinterestLinkValid() { return isElementVisible(pinterestLink); }

    public void clickWhatsappLink() {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(whatsappLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});", element);
        element.click();
    }

    public void clickInstagramLink() {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(instagramLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});", element);
        element.click();
    }

    public void clickPinterestLink() {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(pinterestLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});", element);
        element.click();
    }
    
    public boolean isContactFormDisplayed() { return isElementVisible(contactForm) || isElementVisible(nameInput); }
    
    public void enterName(String name) {
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(nameInput));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});", field);
        field.clear();
        field.sendKeys(name);
    }
    
    public void enterEmail(String email) {
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(emailInput));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});", field);
        field.clear();
        field.sendKeys(email);
    }
    
    public void enterMessage(String message) {
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(messageInput));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});", field);
        field.clear();
        field.sendKeys(message);
    }
    
    public void clickSubmit() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(submitBtn));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});", btn);
        btn.click();
    }
    
    public boolean isSuccessMessageDisplayed() { return areElementsVisible(successMessage); }
}
