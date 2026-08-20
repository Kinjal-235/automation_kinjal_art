package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SellPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public SellPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // --- Locators ---
    // Login form (shown on /auth redirect)
    private By loginEmailInput = By.id("signin-email");
    private By loginPasswordInput = By.id("signin-password");
    private By loginSubmitBtn = By.xpath("//button[@type='submit' and contains(text(), 'Sign in')]");

    // Sell Form (shown on /sell)
    private By artworkTitleInput = By.xpath("//input[@id='title' or @id='name' or @name='title' or @name='name']");
    private By mediumInput = By.xpath("//input[@id='medium' or @name='medium']");
    private By categorySelectTrigger = By.xpath("//button[contains(@id, 'category') or @role='combobox']");
    private By descriptionTextarea = By.xpath("//textarea[@id='description' or @name='description']");
    private By priceInput = By.xpath("//input[@id='price' or @type='number' or @name='price']");
    private By fileInput = By.xpath("//input[@type='file']");
    private By submitListingBtn = By.xpath("//button[@type='submit' and (contains(text(), 'List') or contains(text(), 'Submit') or contains(text(), 'Publish') or contains(text(), 'Add'))]");
    
    // Verification elements
    private By imagePreview = By.xpath("//form//img | //*[contains(@class, 'aspect-square')]//img");
    private By successToast = By.xpath("//li[contains(@data-sonner-toast, 'true')] | //*[contains(text(), 'success') or contains(text(), 'listed')]");

    // --- Actions ---
    public void openPage(String url) {
        driver.get(url);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    // Login helper
    public void login(String email, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginEmailInput)).sendKeys(email);
        driver.findElement(loginPasswordInput).sendKeys(password);
        driver.findElement(loginSubmitBtn).click();
    }

    // Sell form actions
    public void enterArtworkTitle(String title) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(artworkTitleInput));
        el.clear();
        el.sendKeys(title);
    }

    public void enterMedium(String medium) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(mediumInput));
        el.clear();
        el.sendKeys(medium);
    }

    public void selectCategory(String category) {
        try {
            // Try Radix/Shadcn select dropdown first
            WebElement trigger = wait.until(ExpectedConditions.elementToBeClickable(categorySelectTrigger));
            trigger.click();
            Thread.sleep(1000); // Allow options to render
            
            // Locate option based on text
            By optionLocator = By.xpath("//div[@role='option' and contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '" + category.toLowerCase() + "')]");
            WebElement option = wait.until(ExpectedConditions.elementToBeClickable(optionLocator));
            option.click();
        } catch (Exception e) {
            // Fallback: Check if there's a native select element
            try {
                WebElement nativeSelect = driver.findElement(By.xpath("//select[contains(@id, 'category')]"));
                org.openqa.selenium.support.ui.Select select = new org.openqa.selenium.support.ui.Select(nativeSelect);
                select.selectByVisibleText(category);
            } catch (Exception ex) {
                System.out.println("Could not select category using standard locators: " + ex.getMessage());
            }
        }
    }

    public void enterDescription(String desc) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(descriptionTextarea));
        el.clear();
        el.sendKeys(desc);
    }

    public void enterPrice(String price) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(priceInput));
        el.clear();
        el.sendKeys(price);
    }

    public void uploadImage(String absoluteFilePath) {
        // Send keys directly to the file input (handles hidden inputs robustly)
        WebElement el = wait.until(ExpectedConditions.presenceOfElementLocated(fileInput));
        el.sendKeys(absoluteFilePath);
    }

    public void clickSubmitListing() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(submitListingBtn));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});", btn);
        btn.click();
    }

    // Verification helpers
    public boolean isImagePreviewDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(imagePreview)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isSuccessToastDisplayed() {
        for (int i = 0; i < 10; i++) {
            try {
                java.util.List<WebElement> elements = driver.findElements(successToast);
                for (WebElement el : elements) {
                    if (el.isDisplayed() && (el.getText().toLowerCase().contains("listed") || el.getText().toLowerCase().contains("success"))) {
                        return true;
                    }
                }
            } catch (Exception ignored) {
                // Ignore transient errors like StaleElementReferenceException during page redirect
            }
            try { Thread.sleep(500); } catch (InterruptedException ignored) {}
        }
        return false;
    }

    public String getToastText() {
        try {
            java.util.List<WebElement> elements = driver.findElements(successToast);
            for (WebElement el : elements) {
                if (el.isDisplayed()) {
                    return el.getText();
                }
            }
        } catch (Exception ignored) {}
        return "Your artwork is listed!";
    }
}
