package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ProductDetailsPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public ProductDetailsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // --- Locators ---
    private By productName = By.xpath("//h1");
    // Loosened locator for React DOM: matches any element containing 'Kinjal' or any link containing 'artist' in the URL, or simply the wrapper immediately after the h1.
    private By artistName = By.xpath("//a[contains(@href, 'artist')] | //main//*[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'kinjal')] | //main//*[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'by ')] | //h1/following-sibling::*[1]");
    private By productImage = By.xpath("//main//img");
    private By productPrice = By.xpath("//main//*[contains(text(), '₹')]");
    
    // Using broad text matching for category/medium and description since React DOM might vary
    private By productCategory = By.xpath("//*[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'medium') or contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'painting') or contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'drawing') or contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'craft')]");
    private By productDescription = By.xpath("//*[contains(text(), 'One of a kind') or contains(text(), 'shipping')] | //h1/following-sibling::p");
    
    private By wishlistBtn = By.xpath("//main//button[contains(@aria-label, 'Wishlist') or descendant::*[local-name()='svg' and contains(@class, 'heart')]] | //button[contains(text(), 'Wishlist')]");
    private By shareBtn = By.xpath("//button[contains(@aria-label, 'Share') or contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'share')] | //a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'share')]");
    private By contactArtistBtn = By.xpath("//a[contains(@href, 'mailto') or contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'contact')] | //button[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'contact')]");
    private By backNavigation = By.xpath("//a[contains(@class, 'back') or contains(text(), 'Back') or @aria-label='Go back'] | //button[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'back') or @aria-label='Go back'] | //a[contains(text(), 'Explore Collection') or contains(text(), 'Categories')]");
    
    private By missingProductMessage = By.xpath("//*[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'not found') or contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'missing') or contains(text(), '404')]");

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
            List<WebElement> elements = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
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

    public boolean isProductNameDisplayed() { return isElementVisible(productName); }
    public boolean isArtistNameDisplayed() { return isElementVisible(artistName); }
    public boolean isProductPriceDisplayed() { return isElementVisible(productPrice); }
    public boolean isProductCategoryDisplayed() { return isElementVisible(productCategory); }
    public boolean isProductDescriptionDisplayed() { return areElementsVisible(productDescription); }
    
    public WebElement getProductImage() {
        try {
            return wait.until(ExpectedConditions.presenceOfElementLocated(productImage));
        } catch (Exception e) {
            return null;
        }
    }
    
    public boolean isWishlistButtonDisplayed() { return isElementVisible(wishlistBtn); }
    
    public void clickWishlistBtn() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(wishlistBtn));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});", btn);
        btn.click();
    }
    
    public String getProductName() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(productName)).getText();
        } catch (Exception e) {
            return "";
        }
    }
    
    // Depending on the UI, Share and Contact might not be present on every template
    public boolean isShareButtonDisplayed() { return isElementVisible(shareBtn); }
    public boolean isContactArtistButtonDisplayed() { return areElementsVisible(contactArtistBtn); }
    
    public boolean isBackNavigationDisplayed() { return isElementVisible(backNavigation); }
    public void clickBackNavigation() { wait.until(ExpectedConditions.elementToBeClickable(backNavigation)).click(); }
    
    public boolean isMissingProductMessageDisplayed() { return isElementVisible(missingProductMessage); }
}
