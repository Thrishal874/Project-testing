package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * DriverManager — Singleton pattern for managing WebDriver instance.
 * Uses WebDriverManager to automatically download the correct ChromeDriver.
 */
public class DriverManager {

    private static WebDriver driver;

    private DriverManager() {}

    /**
     * Initialize and return a WebDriver instance.
     */
    public static WebDriver getDriver() {
        if (driver == null) {
            WebDriverManager.chromedriver().setup();

            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized");
            options.addArguments("--disable-notifications");
            options.addArguments("--disable-popup-blocking");
            // Uncomment the line below to run headless (no browser window):
            // options.addArguments("--headless=new");

            driver = new ChromeDriver(options);
            driver.manage().window().maximize();
        }
        return driver;
    }

    /**
     * Quit driver and clean up instance.
     */
    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
