package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class MeetTheArtistPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public MeetTheArtistPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // --- Locators based on Page Content ---
    private By pageTitle = By.tagName("title");
    private By mainHeading = By.cssSelector("h1"); // Using CSS Selector instead of XPath
    private By introParagraph = By.xpath("//*[contains(text(), \"Hello! I'm Kinjal Shukla\")]");
    
    // Sections
    private By artisticJourneySection = By.xpath("//h2[contains(text(), 'My Artistic Journey')]");
    private By specialtiesSection = By.xpath("//h2[contains(text(), 'My Specialties')]");
    private By creativeProcessSection = By.xpath("//h2[contains(text(), 'My Creative Process')]");
    private By philosophySection = By.xpath("//h2[contains(text(), 'My Philosophy')]");
    private By whyChooseSection = By.xpath("//h2[contains(text(), 'Why Choose My Artwork?')]");
    
    // Specialty Items
    private By specialtyPaintings = By.xpath("//a[contains(@href, 'category=painting')]");
    private By specialtyDrawings = By.xpath("//a[contains(@href, 'category=drawing')]");
    private By specialtyCrafts = By.xpath("//a[contains(@href, 'category=craft')]");
    
    // Creative Process Steps
    private By stepInspiration = By.xpath("//h3[contains(text(), 'Inspiration')]");
    private By stepDesign = By.xpath("//h3[contains(text(), 'Design')]");
    private By stepCreation = By.xpath("//h3[contains(text(), 'Creation')]");
    private By stepFinishingTouches = By.xpath("//h3[contains(text(), 'Finishing Touches')]");
    
    // Links and Navigation
    private By explorePortfolioLink = By.xpath("//a[contains(text(), 'Explore My Portfolio')]");
    private By contactMeLink = By.xpath("//a[contains(text(), 'Contact Me') or contains(@href, 'mailto')]");
    private By whatsappLink = By.xpath("//a[contains(@href, 'wa.me')]");
    private By emailLink = By.xpath("//a[contains(@href, 'mailto:kinjalshukla85@gmail.com')]");
    private By logoLink = By.xpath("//a[@href='/' and contains(., 'Art')]"); // Stricter logo locator
    private By footerCategoriesLink = By.xpath("//footer//a[contains(@href, 'categories')] | //a[contains(@href, 'categories') and not(ancestor::nav)]");
    
    // Miscellaneous content
    private By artworkBenefitText = By.xpath("//*[contains(text(), 'unique painting')]");
    private By copyrightText = By.xpath("//*[contains(text(), '©') or contains(text(), 'Copyright')]");
    
    // --- Actions ---
    public void openPage(String url) {
        driver.get(url);
    }
    
    public String getTitle() {
        return driver.getTitle();
    }
    
    public boolean isElementVisible(By locator) {
        try {
            WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});", element);
            return wait.until(ExpectedConditions.visibilityOf(element)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isArtworkBenefitDisplayed() {
        return isElementVisible(artworkBenefitText);
    }
    
    public boolean isFooterCategoriesLinkDisplayed() {
        return isElementVisible(footerCategoriesLink);
    }
    
    public boolean isLogoDisplayed() {
        return isElementVisible(logoLink);
    }
    
    public boolean isCopyrightDisplayed() {
        return isElementVisible(copyrightText);
    }
    
    public boolean isMainHeadingDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(mainHeading)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public String getMainHeadingText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(mainHeading)).getText();
    }
    
    public String getIntroductionText() {
        return driver.findElement(introParagraph).getText();
    }
    
    public boolean isSectionDisplayed(String sectionName) {
        By locator = null;
        switch (sectionName) {
            case "Artistic Journey": locator = artisticJourneySection; break;
            case "Specialties": locator = specialtiesSection; break;
            case "Creative Process": locator = creativeProcessSection; break;
            case "Philosophy": locator = philosophySection; break;
            case "Why Choose": locator = whyChooseSection; break;
            default: return false;
        }
        
        try {
            WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            // Scroll to the element to trigger any lazy-load or fade-in animations
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});", element);
            
            // Wait for it to become visible after scrolling
            return wait.until(ExpectedConditions.visibilityOf(element)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean areCreativeProcessStepsDisplayed() {
        try {
            By[] steps = {stepInspiration, stepDesign, stepCreation, stepFinishingTouches};
            for (By stepLocator : steps) {
                WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(stepLocator));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});", element);
                wait.until(ExpectedConditions.visibilityOf(element));
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean areSpecialtiesDisplayed() {
        try {
            By[] items = {specialtyPaintings, specialtyDrawings, specialtyCrafts};
            for (By itemLocator : items) {
                WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(itemLocator));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});", element);
                wait.until(ExpectedConditions.visibilityOf(element));
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public void scrollToBottom() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
    }
    
    public void scrollToTop() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0)");
    }
    
    public boolean isExplorePortfolioLinkPresent() {
        return isElementVisible(explorePortfolioLink);
    }
    
    public boolean isContactMeLinkPresent() {
        return isElementVisible(contactMeLink);
    }
    
    public boolean isWhatsAppLinkPresent() {
        return isElementVisible(whatsappLink);
    }
    
    public boolean isEmailLinkPresent() {
        return isElementVisible(emailLink);
    }

    public List<WebElement> getAllImages() {
        return driver.findElements(By.tagName("img"));
    }
}
