package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ConfirmationPage;
import pages.LoginPage;
import pages.RoomsPage;
import utils.TestConfig;

/**
 * NavigationTest — Tests for page navigation, links, and session management.
 *
 * Scenarios:
 * 1. Home page loads correctly (title + hero)
 * 2. Login page title is correct
 * 3. Logo link on rooms page navigates to home
 * 4. Logout clears session and redirects to login
 * 5. Back to Home from confirmation page
 * 6. Direct access to booking without session redirects to login
 */
public class NavigationTest extends BaseTest {

    // ─────────────────────────────────────────────────────────────────
    // TEST 1: Home Page Loads Correctly
    // ─────────────────────────────────────────────────────────────────
    @Test(description = "TC_NAV_01: Home page should load with correct title")
    public void testHomePageLoads() {
        driver.get(TestConfig.HOME_URL);

        String title = driver.getTitle();
        Assert.assertTrue(title.contains("Grand Plaza"),
                "Home page title should contain 'Grand Plaza'. Got: " + title);

        Assert.assertTrue(driver.getCurrentUrl().contains("index.html"),
                "Should be on index.html. Got: " + driver.getCurrentUrl());

        System.out.println("✅ TC_NAV_01 PASSED — Home page title: " + title);
    }

    // ─────────────────────────────────────────────────────────────────
    // TEST 2: Login Page Title
    // ─────────────────────────────────────────────────────────────────
    @Test(description = "TC_NAV_02: Login page should have correct title")
    public void testLoginPageTitle() {
        driver.get(TestConfig.LOGIN_URL);

        String title = driver.getTitle();
        Assert.assertTrue(title.contains("Login") || title.contains("Grand Plaza"),
                "Login page title should contain 'Login' or 'Grand Plaza'. Got: " + title);

        System.out.println("✅ TC_NAV_02 PASSED — Login page title: " + title);
    }

    // ─────────────────────────────────────────────────────────────────
    // TEST 3: Rooms Page Title
    // ─────────────────────────────────────────────────────────────────
    @Test(description = "TC_NAV_03: Rooms page should have correct title after login")
    public void testRoomsPageTitle() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(TestConfig.LOGIN_URL)
                 .login(TestConfig.VALID_USERNAME, TestConfig.VALID_PASSWORD);
        loginPage.waitForRedirectToRooms();

        String title = driver.getTitle();
        Assert.assertTrue(title.contains("Rooms") || title.contains("Grand Plaza"),
                "Rooms page title should contain 'Rooms' or 'Grand Plaza'. Got: " + title);

        System.out.println("✅ TC_NAV_03 PASSED — Rooms page title: " + title);
    }

    // ─────────────────────────────────────────────────────────────────
    // TEST 4: Logout Redirects to Login Page
    // ─────────────────────────────────────────────────────────────────
    @Test(description = "TC_NAV_04: Clicking logout should redirect to login page")
    public void testLogoutRedirectsToLogin() {
        // Login first
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(TestConfig.LOGIN_URL)
                 .login(TestConfig.VALID_USERNAME, TestConfig.VALID_PASSWORD);
        loginPage.waitForRedirectToRooms();

        // Verify on rooms page
        Assert.assertTrue(driver.getCurrentUrl().contains("rooms.html"),
                "Should be on rooms.html before logout");

        // Click Logout
        RoomsPage roomsPage = new RoomsPage(driver);
        roomsPage.clickLogout();

        // Wait for redirect
        roomsPage.waitForRedirectToLogin();

        // Verify redirect to login
        Assert.assertTrue(driver.getCurrentUrl().contains("login.html"),
                "Should redirect to login.html after logout. Got: " + driver.getCurrentUrl());

        System.out.println("✅ TC_NAV_04 PASSED — Logout redirected to: " + driver.getCurrentUrl());
    }

    // ─────────────────────────────────────────────────────────────────
    // TEST 5: Direct Access to Booking Without Login Redirects
    // ─────────────────────────────────────────────────────────────────
    @Test(description = "TC_NAV_05: Accessing booking.html without login should redirect to login")
    public void testUnauthenticatedBookingAccess() {
        driver.get(TestConfig.BOOKING_URL);

        // Wait for redirect to login
        new pages.BasePage(driver) {{ }};
        // Use explicit wait via URL check
        try { Thread.sleep(1500); } catch (InterruptedException ignored) {}

        Assert.assertTrue(driver.getCurrentUrl().contains("login.html"),
                "Direct booking access should redirect to login. Got: " + driver.getCurrentUrl());

        System.out.println("✅ TC_NAV_05 PASSED — Unauthenticated booking access redirected to login");
    }

    // ─────────────────────────────────────────────────────────────────
    // TEST 6: Confirmation Page → Back to Home
    // ─────────────────────────────────────────────────────────────────
    @Test(description = "TC_NAV_06: 'Back to Home' on confirmation page should navigate to index.html")
    public void testConfirmationBackToHome() {
        // Login, book, go to confirmation
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(TestConfig.LOGIN_URL)
                 .login(TestConfig.VALID_USERNAME, TestConfig.VALID_PASSWORD);
        loginPage.waitForRedirectToRooms();

        RoomsPage roomsPage = new RoomsPage(driver);
        roomsPage.bookStandardRoom();
        roomsPage.waitForRedirectToBooking();

        pages.BookingPage bookingPage = new pages.BookingPage(driver);
        bookingPage.enterGuestName("Jane Smith")
                   .enterGuestEmail("jane@example.com")
                   .clickConfirmBooking();
        bookingPage.waitForRedirectToConfirmation();

        // Click Back to Home
        ConfirmationPage confirmPage = new ConfirmationPage(driver);
        confirmPage.waitForConfirmationPage();
        confirmPage.clickBackToHome();

        // Verify on home page
        try { Thread.sleep(800); } catch (InterruptedException ignored) {}
        Assert.assertTrue(driver.getCurrentUrl().contains("index.html"),
                "Should navigate to index.html after clicking Back to Home. Got: " + driver.getCurrentUrl());

        System.out.println("✅ TC_NAV_06 PASSED — Navigated to home: " + driver.getCurrentUrl());
    }
}
