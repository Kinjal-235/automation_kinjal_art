package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class WishlistPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public WishlistPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // --- Locators ---
    private By globalWishlistBtn = By.xpath("//header//button[contains(@aria-label, 'Wishlist') or descendant::*[local-name()='svg']] | //a[contains(@href, '/wishlist') or contains(@aria-label, 'Wishlist')] | //button[contains(@aria-label, 'Wishlist')]");
    private By wishlistBadgeCount = By.xpath("(//header//button[contains(@aria-label, 'Wishlist')] | //a[contains(@href, '/wishlist') or contains(@aria-label, 'Wishlist')] | //button[contains(@aria-label, 'Wishlist')])//span[contains(@class, 'badge') or text() > 0 or text() = '0']");
    private By cardWishlistBtns = By.xpath("//button[contains(@aria-label, 'wishlist') or contains(@aria-label, 'Wishlist')]");
    
    // Wishlist Drawer / Page locators
    private By wishlistContainer = By.xpath("//*[contains(@role, 'dialog') or contains(@class, 'drawer') or contains(@class, 'modal')] | //main[contains(., 'Wishlist')] | //div[contains(@class, 'wishlist')]");
    private By wishlistItems = By.xpath("(//*[contains(@role, 'dialog') or contains(@class, 'drawer') or contains(@class, 'modal')] | //main[contains(., 'Wishlist')])//a[contains(@href, '/artwork/')] | //div[contains(@class, 'wishlist-item')]");
    private By removeBtns = By.xpath("(//*[contains(@role, 'dialog') or contains(@class, 'drawer') or contains(@class, 'modal')] | //main[contains(., 'Wishlist')])//button[contains(@aria-label, 'Remove') or contains(@aria-label, 'Delete') or contains(text(), 'Remove') or descendant::*[local-name()='svg']] | //button[contains(@aria-label, 'Remove from wishlist')]");
    private By emptyWishlistText = By.xpath("//*[contains(text(), 'empty') or contains(text(), 'No items') or contains(text(), 'yet')]");
    private By closeDrawerBtn = By.xpath("//*[contains(@role, 'dialog')]//button[contains(@aria-label, 'Close') or contains(text(), 'Close')]");

    // --- Actions ---
    public void openPage(String url) {
        driver.get(url);
    }
    
    public void refreshPage() {
        driver.navigate().refresh();
    }

    public boolean isGlobalWishlistIconDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(globalWishlistBtn)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public void clickGlobalWishlistIcon() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(globalWishlistBtn));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});", btn);
        btn.click();
    }
    
    public int getWishlistBadgeCount() {
        try {
            // Short wait since it might not be present if 0
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(2));
            WebElement badge = shortWait.until(ExpectedConditions.presenceOfElementLocated(wishlistBadgeCount));
            String text = badge.getText().trim();
            if (text.isEmpty()) return 0;
            return Integer.parseInt(text);
        } catch (Exception e) {
            return 0; // If badge is not found, assume count is 0
        }
    }
    
    public List<WebElement> getCardWishlistButtons() {
        return driver.findElements(cardWishlistBtns);
    }
    
    public void clickCardWishlistButton(int index) {
        List<WebElement> btns = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(cardWishlistBtns));
        if (index < btns.size()) {
            WebElement btn = btns.get(index);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});", btn);
            wait.until(ExpectedConditions.elementToBeClickable(btn)).click();
        }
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
    
    public boolean isWishlistContainerDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(wishlistContainer)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public int getWishlistItemCount() {
        try {
            return driver.findElements(wishlistItems).size();
        } catch (Exception e) {
            return 0;
        }
    }
    
    public String getFirstWishlistItemName() {
        try {
            List<WebElement> items = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(wishlistItems));
            if (!items.isEmpty()) {
                // The item name might be buried in the element, getText() gets all text content
                return items.get(0).getText().trim();
            }
        } catch (Exception e) {
            return "";
        }
        return "";
    }
    
    public void removeFirstWishlistItem() {
        List<WebElement> btns = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(removeBtns));
        if (!btns.isEmpty()) {
            WebElement btn = btns.get(0);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});", btn);
            wait.until(ExpectedConditions.elementToBeClickable(btn)).click();
        }
    }
    
    public void removeAllWishlistItems() throws InterruptedException {
        List<WebElement> btns = driver.findElements(removeBtns);
        for (int i = 0; i < btns.size(); i++) {
            removeFirstWishlistItem();
            Thread.sleep(500); // Wait for DOM update
        }
    }
    
    public boolean isEmptyWishlistTextDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(emptyWishlistText)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public void closeDrawerIfPresent() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(2));
            WebElement closeBtn = shortWait.until(ExpectedConditions.elementToBeClickable(closeDrawerBtn));
            closeBtn.click();
        } catch (Exception e) {
            // Ignore if not present
        }
    }
}
