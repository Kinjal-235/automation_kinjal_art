package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.HashSet;
import java.util.Set;

public class ArtworksPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public ArtworksPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // --- Locators ---
    private By artworkCountText = By.xpath("//*[contains(text(), 'artworks') or contains(text(), 'Artworks')]");
    private By productCards = By.xpath("//a[contains(@href, '/artwork/')]");
    private By productNames = By.xpath("//a[contains(@href, '/artwork/')]//h3 | //a[contains(@href, '/artwork/')]/following-sibling::h3");
    private By artistNames = By.xpath("//a[contains(@href, '/artwork/')]//*[contains(text(), \"Kinjal's Arts\") or contains(text(), 'Kinjal')] | //p[contains(text(), 'Kinjal')]");
    private By productPrices = By.xpath("//a[contains(@href, '/artwork/')]//*[contains(text(), '₹')] | //p[contains(text(), '₹')]");
    private By wishlistIcons = By.xpath("//*[contains(@aria-label, 'Wishlist') or contains(text(), 'Wishlist')]");
    private By categoriesText = By.xpath("//a[contains(@href, '/artwork/')]//*[contains(text(), 'Crafts') or contains(text(), 'Drawings') or contains(text(), 'Paintings')] | //span[contains(text(), 'Crafts') or contains(text(), 'Drawings') or contains(text(), 'Paintings')]");
    private By loadMoreBtn = By.xpath("//button[contains(text(), 'Load more') or contains(text(), 'Next')]");

    // --- Actions ---
    public void openPage(String url) {
        driver.get(url);
    }

    public String getTitle() {
        return driver.getTitle();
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
            
            // If none are displayed natively, try scrolling to the first one and wait
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});", elements.get(0));
            Thread.sleep(500); // Visual pause
            return wait.until(ExpectedConditions.visibilityOf(elements.get(0))).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean areProductCardsDisplayed() { return areElementsVisible(productCards); }
    public boolean areProductNamesDisplayed() { return areElementsVisible(productNames); }
    public boolean areArtistNamesDisplayed() { return areElementsVisible(artistNames); }
    public boolean areProductPricesDisplayed() { return areElementsVisible(productPrices); }
    public boolean areWishlistIconsDisplayed() { return areElementsVisible(wishlistIcons); }
    public boolean areCategoriesDisplayed() { return areElementsVisible(categoriesText); }
    
    public boolean isArtworkCountTextDisplayed() { 
        return areElementsVisible(artworkCountText);
    }
    
    public List<WebElement> getProductImages() { 
        return driver.findElements(By.xpath("//a[contains(@href, '/artwork/')]//img")); 
    }
    
    public List<WebElement> getProductCards() {
        return driver.findElements(productCards);
    }
    
    public void clickFirstArtworkCard() {
        WebElement card = wait.until(ExpectedConditions.elementToBeClickable(productCards));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});", card);
        card.click();
    }
    
    public boolean hasDuplicateArtworkLinks() {
        List<WebElement> cards = getProductCards();
        Set<String> hrefs = new HashSet<>();
        for(WebElement card : cards) {
            String href = card.getAttribute("href");
            if(href != null && !href.isEmpty()) {
                if(!hrefs.add(href)) {
                    return true; // Duplicate found
                }
            }
        }
        return false;
    }
    
    public boolean isPaginationOrLoadMorePresent() {
        try {
            return !driver.findElements(loadMoreBtn).isEmpty();
        } catch (Exception e) {
            return false;
        }
    }
}
