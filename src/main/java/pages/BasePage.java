package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.TestConfig;

import java.time.Duration;

/**
 * BasePage — Parent class for all Page Objects.
 * Provides reusable helper methods for element interaction.
 */
public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(TestConfig.EXPLICIT_WAIT_SECS));
    }

    // ── ELEMENT INTERACTION ──

    /** Wait for element to be visible, then click it */
    protected void click(By locator) {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(locator));
        try {
            el.click();
        } catch (ElementClickInterceptedException e) {
            // Scroll to center and click via JS if intercepted by sticky header/footer
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", el);
            try { Thread.sleep(500); } catch (InterruptedException ignored) {}
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
        }
    }

    /** Wait for element, clear it, then type text */
    protected void type(By locator, String text) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        el.clear();
        el.sendKeys(text);
    }

    /** Get trimmed text content of an element */
    protected String getText(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText().trim();
    }

    /** Get attribute value of an element */
    protected String getAttribute(By locator, String attr) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getAttribute(attr);
    }

    /** Check if an element is displayed on the page */
    protected boolean isDisplayed(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    /** Wait for page URL to contain a specific fragment */
    protected void waitForUrl(String fragment) {
        wait.until(ExpectedConditions.urlContains(fragment));
    }

    /** Wait for element to be visible */
    protected WebElement waitForElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /** Navigate to a URL */
    protected void navigateTo(String url) {
        driver.get(url);
    }

    /** Get current page title */
    public String getPageTitle() {
        return driver.getTitle();
    }

    /** Get current page URL */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /** Execute JavaScript to clear localStorage (reset session) */
    protected void clearLocalStorage() {
        ((JavascriptExecutor) driver).executeScript("localStorage.clear();");
    }

    /** Execute JavaScript to set a localStorage value */
    protected void setLocalStorage(String key, String value) {
        ((JavascriptExecutor) driver).executeScript(
            "localStorage.setItem(arguments[0], arguments[1]);", key, value
        );
    }
}
