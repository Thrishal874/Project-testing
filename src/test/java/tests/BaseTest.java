package tests;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.DriverManager;
import utils.TestConfig;

import java.time.Duration;

/**
 * BaseTest — Parent class for all test classes.
 * Handles WebDriver setup / teardown and shared utilities.
 */
public class BaseTest {

    protected WebDriver driver;

    /**
     * Before each test:
     * 1. Get WebDriver instance
     * 2. Set timeouts
     * 3. Clear localStorage (fresh session)
     * 4. Navigate to login page
     */
    @BeforeMethod
    public void setUp() {
        driver = DriverManager.getDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(TestConfig.IMPLICIT_WAIT_SECS));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(TestConfig.PAGE_LOAD_WAIT_SECS));

        // Navigate to login page to clear localStorage
        driver.get(TestConfig.LOGIN_URL);
        ((JavascriptExecutor) driver).executeScript("localStorage.clear();");
    }

    /**
     * After each test: quit and reset driver
     */
    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }

    /**
     * Helper: simulate a logged-in session via localStorage
     * Useful for tests that start from rooms/booking pages
     */
    protected void simulateLogin() {
        driver.get(TestConfig.LOGIN_URL);
        ((JavascriptExecutor) driver).executeScript("localStorage.setItem('hotel_session', 'true');");
    }

    /**
     * Helper: simulate login + set selected room
     */
    protected void simulateLoginWithRoom(String roomId) {
        simulateLogin();
        ((JavascriptExecutor) driver).executeScript(
            "localStorage.setItem('hotel_booking_room', arguments[0]);", roomId
        );
    }
}
