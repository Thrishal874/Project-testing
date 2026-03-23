package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.TestConfig;

/**
 * LoginTest — Tests for the Hotel Login functionality.
 *
 * Scenarios:
 * 1. Valid login → redirects to rooms page
 * 2. Invalid credentials → shows error message
 * 3. Empty username → shows error message
 * 4. Empty password → shows error message
 * 5. Both fields empty → shows error message
 */
public class LoginTest extends BaseTest {

    // ─────────────────────────────────────────────────────────────────
    // TEST 1: Valid Login
    // ─────────────────────────────────────────────────────────────────
    @Test(description = "TC_LOGIN_01: Valid credentials should redirect to rooms page")
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(TestConfig.LOGIN_URL);

        // Verify we start on login page
        Assert.assertTrue(loginPage.isLoginCardDisplayed(),
                "Login card should be visible on login page");

        // Perform login
        loginPage.login(TestConfig.VALID_USERNAME, TestConfig.VALID_PASSWORD);

        // Wait for redirect
        loginPage.waitForRedirectToRooms();

        // Verify URL changed to rooms page
        String currentUrl = loginPage.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("rooms.html"),
                "After valid login, URL should contain 'rooms.html'. Got: " + currentUrl);

        System.out.println("✅ TC_LOGIN_01 PASSED — Valid login redirected to: " + currentUrl);
    }

    // ─────────────────────────────────────────────────────────────────
    // TEST 2: Invalid Credentials
    // ─────────────────────────────────────────────────────────────────
    @Test(description = "TC_LOGIN_02: Invalid credentials should show error alert")
    public void testInvalidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(TestConfig.LOGIN_URL);

        // Try logging in with wrong credentials
        loginPage.login(TestConfig.WRONG_USERNAME, TestConfig.WRONG_PASSWORD);

        // Verify error message is shown
        Assert.assertTrue(loginPage.isAlertDisplayed(),
                "Error alert should be displayed after invalid login");

        String alertMsg = loginPage.getAlertMessage();
        Assert.assertTrue(alertMsg.contains("Invalid") || alertMsg.contains("❌"),
                "Alert message should indicate invalid credentials. Got: " + alertMsg);

        // Verify still on login page (no redirect)
        Assert.assertTrue(loginPage.getCurrentUrl().contains("login.html"),
                "User should remain on login page after invalid credentials");

        System.out.println("✅ TC_LOGIN_02 PASSED — Error message shown: " + alertMsg);
    }

    // ─────────────────────────────────────────────────────────────────
    // TEST 3: Empty Username Field
    // ─────────────────────────────────────────────────────────────────
    @Test(description = "TC_LOGIN_03: Empty username should show an error alert")
    public void testEmptyUsernameLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(TestConfig.LOGIN_URL);

        // Leave username empty, enter only password
        loginPage.enterPassword(TestConfig.VALID_PASSWORD)
                 .clickLogin();

        // Verify error shown
        Assert.assertTrue(loginPage.isAlertDisplayed(),
                "Error alert should appear when username is empty");

        String alertMsg = loginPage.getAlertMessage();
        Assert.assertFalse(alertMsg.isEmpty(),
                "Alert message should not be empty");

        System.out.println("✅ TC_LOGIN_03 PASSED — Empty username error: " + alertMsg);
    }

    // ─────────────────────────────────────────────────────────────────
    // TEST 4: Empty Password Field
    // ─────────────────────────────────────────────────────────────────
    @Test(description = "TC_LOGIN_04: Empty password should show an error alert")
    public void testEmptyPasswordLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(TestConfig.LOGIN_URL);

        // Enter only username, leave password empty
        loginPage.enterUsername(TestConfig.VALID_USERNAME)
                 .clickLogin();

        // Verify error shown
        Assert.assertTrue(loginPage.isAlertDisplayed(),
                "Error alert should appear when password is empty");

        System.out.println("✅ TC_LOGIN_04 PASSED — Empty password validated correctly");
    }

    // ─────────────────────────────────────────────────────────────────
    // TEST 5: Both Fields Empty
    // ─────────────────────────────────────────────────────────────────
    @Test(description = "TC_LOGIN_05: Submitting empty form should show an error alert")
    public void testBothFieldsEmptyLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(TestConfig.LOGIN_URL);

        // Click login without entering anything
        loginPage.clickLogin();

        // Verify error shown
        Assert.assertTrue(loginPage.isAlertDisplayed(),
                "Error alert should appear when both fields are empty");

        String alertMsg = loginPage.getAlertMessage();
        Assert.assertTrue(alertMsg.contains("username") || alertMsg.contains("⚠️"),
                "Alert should mention missing fields. Got: " + alertMsg);

        System.out.println("✅ TC_LOGIN_05 PASSED — Empty form error: " + alertMsg);
    }
}
