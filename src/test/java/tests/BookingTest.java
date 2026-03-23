package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.BookingPage;
import pages.ConfirmationPage;
import pages.LoginPage;
import pages.RoomsPage;
import utils.TestConfig;

/**
 * BookingTest — Tests for the full room browsing and booking flow.
 *
 * Scenarios:
 * 1. Rooms page loads with 3 room cards after login
 * 2. Rooms page redirects unauthenticated user to login
 * 3. Clicking "Book Now" navigates to booking form
 * 4. Booking form is displayed with selected room info
 * 5. Complete booking flow → confirmation page
 * 6. Confirmation page shows valid booking ID
 */
public class BookingTest extends BaseTest {

    // ─────────────────────────────────────────────────────────────────
    // TEST 1: Rooms Page Loads After Login
    // ─────────────────────────────────────────────────────────────────
    @Test(description = "TC_BOOK_01: Rooms page should display 3 room cards after login")
    public void testRoomsPageLoadsAfterLogin() {
        // Perform login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(TestConfig.LOGIN_URL)
                 .login(TestConfig.VALID_USERNAME, TestConfig.VALID_PASSWORD);
        loginPage.waitForRedirectToRooms();

        // Verify rooms page
        RoomsPage roomsPage = new RoomsPage(driver);
        Assert.assertTrue(roomsPage.isRoomsGridDisplayed(),
                "Rooms grid should be visible after login");

        int roomCount = roomsPage.getRoomCount();
        Assert.assertEquals(roomCount, 3,
                "Exactly 3 room cards should be displayed. Found: " + roomCount);

        System.out.println("✅ TC_BOOK_01 PASSED — " + roomCount + " rooms displayed");
    }

    // ─────────────────────────────────────────────────────────────────
    // TEST 2: Unauthenticated Access to Rooms Page
    // ─────────────────────────────────────────────────────────────────
    @Test(description = "TC_BOOK_02: Unauthenticated user accessing rooms.html should be redirected to login")
    public void testUnauthenticatedRoomsAccess() {
        // Navigate directly to rooms without login
        RoomsPage roomsPage = new RoomsPage(driver);
        roomsPage.open(TestConfig.ROOMS_URL);

        // Should be redirected to login
        roomsPage.waitForRedirectToLogin();

        Assert.assertTrue(driver.getCurrentUrl().contains("login.html"),
                "Unauthenticated user should be redirected to login.html");

        System.out.println("✅ TC_BOOK_02 PASSED — Unauthenticated redirect to login confirmed");
    }

    // ─────────────────────────────────────────────────────────────────
    // TEST 3: Verify Room Names
    // ─────────────────────────────────────────────────────────────────
    @Test(description = "TC_BOOK_03: Room cards should display correct room names")
    public void testRoomNamesAreCorrect() {
        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(TestConfig.LOGIN_URL)
                 .login(TestConfig.VALID_USERNAME, TestConfig.VALID_PASSWORD);
        loginPage.waitForRedirectToRooms();

        RoomsPage roomsPage = new RoomsPage(driver);
        java.util.List<String> roomNames = roomsPage.getRoomNames();

        Assert.assertEquals(roomNames.size(), 3,
                "Should have 3 room names. Got: " + roomNames.size());
        Assert.assertTrue(roomNames.contains("Standard Room"),
                "Should have 'Standard Room'. Got: " + roomNames);
        Assert.assertTrue(roomNames.contains("Deluxe Room"),
                "Should have 'Deluxe Room'. Got: " + roomNames);
        Assert.assertTrue(roomNames.contains("Presidential Suite"),
                "Should have 'Presidential Suite'. Got: " + roomNames);

        System.out.println("✅ TC_BOOK_03 PASSED — Room names: " + roomNames);
    }

    // ─────────────────────────────────────────────────────────────────
    // TEST 4: Select Standard Room → Navigate to Booking Page
    // ─────────────────────────────────────────────────────────────────
    @Test(description = "TC_BOOK_04: Clicking 'Book Now' on Standard Room should open booking form")
    public void testSelectRoomNavigatesToBooking() {
        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(TestConfig.LOGIN_URL)
                 .login(TestConfig.VALID_USERNAME, TestConfig.VALID_PASSWORD);
        loginPage.waitForRedirectToRooms();

        // Click Book Now on Standard Room
        RoomsPage roomsPage = new RoomsPage(driver);
        roomsPage.bookStandardRoom();
        roomsPage.waitForRedirectToBooking();

        // Verify on booking page
        BookingPage bookingPage = new BookingPage(driver);
        Assert.assertTrue(bookingPage.isBookingFormDisplayed(),
                "Booking form should be visible after selecting a room");

        Assert.assertTrue(driver.getCurrentUrl().contains("booking.html"),
                "URL should contain 'booking.html'. Got: " + driver.getCurrentUrl());

        System.out.println("✅ TC_BOOK_04 PASSED — Landed on booking page: " + driver.getCurrentUrl());
    }

    // ─────────────────────────────────────────────────────────────────
    // TEST 5: Booking Form Shows Selected Room Info
    // ─────────────────────────────────────────────────────────────────
    @Test(description = "TC_BOOK_05: Booking page should display the selected room name in the banner")
    public void testBookingPageShowsSelectedRoom() {
        // Login + set room via localStorage
        simulateLoginWithRoom("deluxe");
        driver.get(TestConfig.BOOKING_URL);

        BookingPage bookingPage = new BookingPage(driver);
        Assert.assertTrue(bookingPage.isBookingHeaderDisplayed(),
                "Booking header should be displayed");

        String selectedRoom = bookingPage.getSelectedRoomName();
        Assert.assertTrue(selectedRoom.contains("Deluxe"),
                "Banner should show 'Deluxe'. Got: " + selectedRoom);

        String bannerPrice = bookingPage.getBannerPrice();
        Assert.assertFalse(bannerPrice.isEmpty(),
                "Banner price should not be empty. Got: " + bannerPrice);

        System.out.println("✅ TC_BOOK_05 PASSED — Selected room: " + selectedRoom + " | Price: " + bannerPrice);
    }

    // ─────────────────────────────────────────────────────────────────
    // TEST 6: Complete Full Booking → Confirmation Page
    // ─────────────────────────────────────────────────────────────────
    @Test(description = "TC_BOOK_06: Complete booking form submission should land on confirmation page")
    public void testCompleteBookingFlow() {
        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(TestConfig.LOGIN_URL)
                 .login(TestConfig.VALID_USERNAME, TestConfig.VALID_PASSWORD);
        loginPage.waitForRedirectToRooms();

        // Select Standard Room
        RoomsPage roomsPage = new RoomsPage(driver);
        roomsPage.bookStandardRoom();
        roomsPage.waitForRedirectToBooking();

        // Fill booking form
        BookingPage bookingPage = new BookingPage(driver);
        bookingPage.enterGuestName(TestConfig.GUEST_NAME);
        bookingPage.enterGuestEmail(TestConfig.GUEST_EMAIL);
        // Dates are pre-filled by JS; just submit
        bookingPage.clickConfirmBooking();

        // Wait for confirmation
        bookingPage.waitForRedirectToConfirmation();

        Assert.assertTrue(driver.getCurrentUrl().contains("confirmation.html"),
                "Should redirect to confirmation.html. Got: " + driver.getCurrentUrl());

        System.out.println("✅ TC_BOOK_06 PASSED — Booking completed, landed on: " + driver.getCurrentUrl());
    }

    // ─────────────────────────────────────────────────────────────────
    // TEST 7: Confirmation Page Shows Valid Booking ID
    // ─────────────────────────────────────────────────────────────────
    @Test(description = "TC_BOOK_07: Confirmation page should show a valid booking ID and guest details")
    public void testBookingConfirmationDetails() {
        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(TestConfig.LOGIN_URL)
                 .login(TestConfig.VALID_USERNAME, TestConfig.VALID_PASSWORD);
        loginPage.waitForRedirectToRooms();

        // Book Standard Room
        RoomsPage roomsPage = new RoomsPage(driver);
        roomsPage.bookStandardRoom();
        roomsPage.waitForRedirectToBooking();

        // Fill and submit
        BookingPage bookingPage = new BookingPage(driver);
        bookingPage.enterGuestName(TestConfig.GUEST_NAME)
                   .enterGuestEmail(TestConfig.GUEST_EMAIL)
                   .clickConfirmBooking();

        bookingPage.waitForRedirectToConfirmation();

        // Validate confirmation details
        ConfirmationPage confirmPage = new ConfirmationPage(driver);
        confirmPage.waitForConfirmationPage();

        Assert.assertTrue(confirmPage.isConfirmCardDisplayed(),
                "Confirmation card should be displayed");
        Assert.assertTrue(confirmPage.hasValidBookingId(),
                "Booking ID should start with 'GPH' and be non-empty. Got: " + confirmPage.getBookingId());

        String heading = confirmPage.getConfirmationHeading();
        Assert.assertTrue(heading.contains("Confirmed") || heading.contains("Booking"),
                "Heading should say 'Booking Confirmed'. Got: " + heading);

        String guestName = confirmPage.getGuestName();
        Assert.assertEquals(guestName, TestConfig.GUEST_NAME,
                "Confirmation should show correct guest name. Expected: " + TestConfig.GUEST_NAME + " Got: " + guestName);

        String roomName = confirmPage.getRoomName();
        Assert.assertTrue(roomName.contains("Standard"),
                "Room name should contain 'Standard'. Got: " + roomName);

        System.out.println("✅ TC_BOOK_07 PASSED — Booking ID: " + confirmPage.getBookingId()
                + " | Guest: " + guestName + " | Room: " + roomName);
    }

    // ─────────────────────────────────────────────────────────────────
    // TEST 8: Booking with Invalid Email Shows Error
    // ─────────────────────────────────────────────────────────────────
    @Test(description = "TC_BOOK_08: Invalid email format should show validation error")
    public void testBookingInvalidEmail() {
        // Login
        simulateLoginWithRoom("standard");
        driver.get(TestConfig.BOOKING_URL);

        BookingPage bookingPage = new BookingPage(driver);
        bookingPage.enterGuestName(TestConfig.GUEST_NAME);
        bookingPage.enterGuestEmail("not-an-email");  // Invalid email
        bookingPage.clickConfirmBooking();

        Assert.assertTrue(bookingPage.isAlertDisplayed(),
                "Error alert should be displayed for invalid email");

        String alertMsg = bookingPage.getAlertMessage();
        Assert.assertTrue(alertMsg.contains("email") || alertMsg.contains("⚠️"),
                "Alert should mention email validation. Got: " + alertMsg);

        System.out.println("✅ TC_BOOK_08 PASSED — Invalid email error: " + alertMsg);
    }
}
