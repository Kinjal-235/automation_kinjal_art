package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HomePage {
    private WebDriver driver;
    private WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // --- Locators ---
    private By logoLink = By.xpath("//a[@href='/' and contains(., 'Art')]");
    
    // Hero Section
    private By mainHeading = By.xpath("//h1"); 
    private By description = By.xpath("//*[contains(text(), 'Original drawings, paintings and crafts from independent artists')]");
    private By exploreCollectionBtn = By.xpath("//a[contains(text(), 'Explore Collection')] | //a[contains(@href, 'categories') and not(contains(text(), 'View all'))]");
    private By drawingsBtn = By.xpath("//a[contains(@href, 'category=drawing')]");
    private By paintingsBtn = By.xpath("//a[contains(@href, 'category=painting')]");
    private By craftsBtn = By.xpath("//a[contains(@href, 'category=craft')]");

    // Fresh Creations
    private By freshCreationsHeader = By.xpath("//h2[contains(text(), 'Fresh Creations')] | //h2[contains(text(), 'New Arrivals')] | //a[contains(text(), 'View all')]/preceding::h2[1]"); // Flexible
    private By viewAllBtn = By.xpath("//a[contains(text(), 'View all')]");
    private By productCards = By.xpath("//a[contains(@href, '/artwork/')]");
    private By productNames = By.xpath("//a[contains(@href, '/artwork/')]//h3 | //a[contains(@href, '/artwork/')]/following-sibling::h3");
    private By artistNames = By.xpath("//a[contains(@href, '/artwork/')]//*[contains(text(), \"Kinjal's Arts\") or contains(text(), 'Kinjal')] | //p[contains(text(), 'Kinjal')]");
    private By productPrices = By.xpath("//*[contains(text(), '₹')]");
    private By wishlistIcons = By.xpath("//*[contains(@aria-label, 'Wishlist') or contains(text(), 'Wishlist')]");

    // Loved by Collectors
    private By lovedByCollectorsSection = By.xpath("//h2[contains(text(), 'Loved by Collectors')]");
    private By testimonials = By.xpath("//*[contains(text(), 'Elena Rostova') or contains(text(), 'Private Collector')]");

    // FAQ
    private By faqSection = By.xpath("//h2[contains(text(), 'Frequently Asked Questions')]");

    // Start Selling
    private By startSellingSection = By.xpath("//h2[contains(text(), 'Are you a maker?')] | //h2[contains(text(), 'Start Selling')]");
    private By startSellingBtn = By.xpath("//a[contains(text(), 'Start selling')] | //a[contains(@href, '/sell')]");

    // Stay Updated (Newsletter)
    private By stayUpdatedSection = By.xpath("//h2[contains(text(), 'Stay Updated')]");
    private By newsletterEmailField = By.xpath("//input[@type='email']");
    private By subscribeBtn = By.xpath("//button[contains(text(), 'Subscribe') or text()='Submit']");

    // Footer
    private By footer = By.tagName("footer");

    // User Profile Menu
    private By userProfileBtn = By.xpath("//button[@aria-label='User Profile']");
    private By dashboardMenuLink = By.xpath("//div[@role='menu']//a[contains(text(), 'Dashboard')] | //*[contains(@role, 'menuitem') and contains(text(), 'Dashboard')]");
    private By listArtworkMenuLink = By.xpath("//div[@role='menu']//a[contains(text(), 'List Artwork')] | //*[contains(@role, 'menuitem') and contains(text(), 'List Artwork')]");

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

    // Helper method to scroll and wait for visibility
    public boolean isElementVisible(By locator) {
        try {
            WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});", element);
            Thread.sleep(500); // Visual pause for observability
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
                        Thread.sleep(500); // Visual pause for observability
                        return true;
                    }
                } catch (Exception ignored) { }
            }
            
            // If none are displayed natively, try scrolling to the first one and wait (for lazy loading)
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});", elements.get(0));
            return wait.until(ExpectedConditions.visibilityOf(elements.get(0))).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isLogoDisplayed() { return isElementVisible(logoLink); }
    public void clickLogo() { wait.until(ExpectedConditions.elementToBeClickable(logoLink)).click(); }
    
    public boolean isMainHeadingDisplayed() { return isElementVisible(mainHeading); }
    public boolean isDescriptionDisplayed() { return isElementVisible(description); }
    
    public boolean isExploreCollectionBtnDisplayed() { return isElementVisible(exploreCollectionBtn); }
    public void clickExploreCollectionBtn() { 
        WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(exploreCollectionBtn));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});", btn);
        wait.until(ExpectedConditions.elementToBeClickable(btn)).click();
    }
    
    public boolean isDrawingsBtnDisplayed() { return isElementVisible(drawingsBtn); }
    public void clickDrawingsBtn() { wait.until(ExpectedConditions.elementToBeClickable(drawingsBtn)).click(); }
    
    public void clickFirstProductCard() {
        WebElement card = wait.until(ExpectedConditions.elementToBeClickable(productCards));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});", card);
        card.click();
    }
    public void clickViewAllBtn() { wait.until(ExpectedConditions.elementToBeClickable(viewAllBtn)).click(); }
    public boolean isProductByNameDisplayed(String name) {
        By locator = By.xpath("//a[contains(@href, '/artwork/')]//*[contains(text(), '" + name + "')] | //a[contains(@href, '/artwork/')]/following-sibling::*[contains(text(), '" + name + "')]");
        if (isElementVisible(locator)) {
            return true;
        }
        // Fallback: If not visible on home page (possibly pushed off by newer creations), check on Categories page
        try {
            String originalUrl = driver.getCurrentUrl();
            driver.get("https://art-share-store.lovable.app/categories");
            Thread.sleep(3000);
            boolean found = isElementVisible(locator);
            driver.get(originalUrl);
            Thread.sleep(1500);
            return found;
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isPaintingsBtnDisplayed() { return isElementVisible(paintingsBtn); }
    public void clickPaintingsBtn() { wait.until(ExpectedConditions.elementToBeClickable(paintingsBtn)).click(); }
    
    public boolean isCraftsBtnDisplayed() { return isElementVisible(craftsBtn); }
    public void clickCraftsBtn() { wait.until(ExpectedConditions.elementToBeClickable(craftsBtn)).click(); }
    
    public void clickAllArtworksBtn() {
        By allArtworksLocator = By.xpath("//a[contains(text(), 'All Artworks') or @href='/categories']");
        wait.until(ExpectedConditions.elementToBeClickable(allArtworksLocator)).click();
    }
    
    // Fresh Creations
    public boolean isFreshCreationsSectionDisplayed() { return isElementVisible(freshCreationsHeader) || areElementsVisible(productCards); }
    public boolean areProductsDisplayed() { return areElementsVisible(productCards); }
    public boolean areProductNamesDisplayed() { return areElementsVisible(productNames); }
    public boolean areArtistNamesDisplayed() { return areElementsVisible(artistNames); }
    public boolean areProductPricesDisplayed() { return areElementsVisible(productPrices); }
    public boolean areWishlistIconsDisplayed() { return areElementsVisible(wishlistIcons); }
    public boolean isViewAllBtnDisplayed() { return isElementVisible(viewAllBtn); }
    public List<WebElement> getProductImages() { return driver.findElements(By.xpath("//a[contains(@href, '/artwork/')]//img")); }

    // Loved by Collectors
    public boolean isLovedByCollectorsSectionDisplayed() { return isElementVisible(lovedByCollectorsSection); }
    public boolean areTestimonialsDisplayed() { return areElementsVisible(testimonials); }

    // FAQ
    public boolean isFaqSectionDisplayed() { return isElementVisible(faqSection); }

    // Start Selling
    public boolean isStartSellingSectionDisplayed() { return isElementVisible(startSellingSection); }
    public boolean isStartSellingBtnDisplayed() { return isElementVisible(startSellingBtn); }
    public void clickStartSellingBtn() { wait.until(ExpectedConditions.elementToBeClickable(startSellingBtn)).click(); }

    // Stay Updated
    public boolean isStayUpdatedSectionDisplayed() { return isElementVisible(stayUpdatedSection); }
    public boolean isNewsletterEmailFieldDisplayed() { return isElementVisible(newsletterEmailField); }
    public boolean isSubscribeBtnDisplayed() { return isElementVisible(subscribeBtn); }
    
    public void enterNewsletterEmail(String email) {
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(newsletterEmailField));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});", field);
        field.clear();
        field.sendKeys(email);
    }
    
    public void clickSubscribeBtn() {
        wait.until(ExpectedConditions.elementToBeClickable(subscribeBtn)).click();
    }
    
    public boolean isNewsletterSuccessMessageDisplayed() {
        By successMsg = By.xpath("//*[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'success') or contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'subscrib') or contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'thank')]");
        return isElementVisible(successMsg);
    }
    
    public String getNewsletterEmailFieldValue() {
        return wait.until(ExpectedConditions.presenceOfElementLocated(newsletterEmailField)).getAttribute("value");
    }

    // User Profile Menu Actions
    public void clickUserProfile() {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(userProfileBtn));
        el.click();
    }

    public boolean isDashboardLinkDisplayed() {
        return isElementVisible(dashboardMenuLink);
    }

    public void clickDashboardLink() {
        wait.until(ExpectedConditions.elementToBeClickable(dashboardMenuLink)).click();
    }

    public boolean isDashboardBelowListArtwork() {
        try {
            List<WebElement> items = driver.findElements(By.xpath("//*[contains(@role, 'menuitem')]"));
            int listArtworkIndex = -1;
            int dashboardIndex = -1;
            for (int i = 0; i < items.size(); i++) {
                String text = items.get(i).getText().trim();
                if (text.equalsIgnoreCase("List Artwork")) {
                    listArtworkIndex = i;
                } else if (text.equalsIgnoreCase("Dashboard")) {
                    dashboardIndex = i;
                }
            }
            return listArtworkIndex != -1 && dashboardIndex != -1 && dashboardIndex > listArtworkIndex;
        } catch (Exception e) {
            return false;
        }
    }

    // Footer
    private By footerAllArtworks = By.xpath("//footer//a[contains(@href, 'categories') and not(contains(@href, 'category='))]");
    private By footerPaintings = By.xpath("//footer//a[contains(@href, 'category=painting')]");
    private By footerDrawings = By.xpath("//footer//a[contains(@href, 'category=drawing')]");
    private By footerCrafts = By.xpath("//footer//a[contains(@href, 'category=craft')]");
    private By footerEmail = By.xpath("//footer//*[contains(text(), 'kinjalshukla85@gmail.com')]");
    private By footerWhatsapp = By.xpath("//footer//*[contains(text(), '99090 49966') or contains(text(), '9909049966')]");
    private By footerLocation = By.xpath("//footer//*[contains(text(), 'Ahmedabad') or contains(text(), 'Gujarat')]");
    private By footerCopyright = By.xpath("//footer//*[contains(text(), '©') or contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'copyright')]");
    
    public boolean isFooterDisplayed() { return isElementVisible(footer); }
    public boolean isAllArtworksFooterLinkDisplayed() { return isElementVisible(footerAllArtworks); }
    public boolean isPaintingsFooterLinkDisplayed() { return isElementVisible(footerPaintings); }
    public boolean isDrawingsFooterLinkDisplayed() { return isElementVisible(footerDrawings); }
    public boolean isCraftsFooterLinkDisplayed() { return isElementVisible(footerCrafts); }
    public boolean isEmailFooterTextDisplayed() { return isElementVisible(footerEmail); }
    public boolean isWhatsappFooterTextDisplayed() { return isElementVisible(footerWhatsapp); }
    public boolean isLocationFooterTextDisplayed() { return isElementVisible(footerLocation); }
    public boolean isCopyrightDisplayed() { return isElementVisible(footerCopyright); }
    
    // Back to Top
    private By backToTopBtn = By.xpath("//button[contains(translate(@aria-label, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'top') or (contains(@class, 'fixed') and contains(@class, 'bottom') and contains(@class, 'right'))] | //button[descendant::*[local-name()='svg' and (contains(@class, 'up') or contains(@class, 'Up'))]]");
    
    public boolean isBackToTopBtnDisplayed() { return isElementVisible(backToTopBtn); }
    public boolean clickBackToTopIfPresent() {
        if (isBackToTopBtnDisplayed()) {
            wait.until(ExpectedConditions.elementToBeClickable(backToTopBtn)).click();
            return true;
        }
        return false;
    }
    
    public void scrollToBottom() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
    }
}
