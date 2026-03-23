package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * LoginPage — Page Object for login.html
 * Contains all locators and actions for the login page.
 */
public class LoginPage extends BasePage {

    // ── LOCATORS ──
    private final By usernameField    = By.id("username");
    private final By passwordField    = By.id("password");
    private final By loginSubmitBtn   = By.id("loginSubmitBtn");
    private final By loginAlert       = By.id("loginAlert");
    private final By loginCard        = By.id("loginCard");


    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // ── NAVIGATION ──

    /** Open the login page */
    public LoginPage open(String loginUrl) {
        navigateTo(loginUrl);
        return this;
    }

    // ── ACTIONS ──

    /** Type username into the username field */
    public LoginPage enterUsername(String username) {
        type(usernameField, username);
        return this;
    }

    /** Type password into the password field */
    public LoginPage enterPassword(String password) {
        type(passwordField, password);
        return this;
    }

    /** Click the Login / Sign In button */
    public LoginPage clickLogin() {
        click(loginSubmitBtn);
        return this;
    }

    /** Perform full login in one step */
    public LoginPage login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
        return this;
    }

    // ── VERIFICATIONS ──

    /** Get the text content of the alert message */
    public String getAlertMessage() {
        return getText(loginAlert);
    }

    /** Check whether the error alert is visible */
    public boolean isAlertDisplayed() {
        return isDisplayed(loginAlert);
    }

    /** Check if login card is on the page (means we are on login page) */
    public boolean isLoginCardDisplayed() {
        return isDisplayed(loginCard);
    }

    /** Wait for redirect to rooms page after successful login */
    public void waitForRedirectToRooms() {
        waitForUrl("rooms.html");
    }
}
