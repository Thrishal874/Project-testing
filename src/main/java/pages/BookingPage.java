package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * BookingPage — Page Object for booking.html
 * Contains all locators and actions for the booking form page.
 */
public class BookingPage extends BasePage {

    // ── LOCATORS ──
    private final By guestNameField      = By.id("guestName");
    private final By guestEmailField     = By.id("guestEmail");

    private final By checkinField        = By.id("checkin");
    private final By checkoutField       = By.id("checkout");
    private final By specialRequestField = By.id("specialRequests");
    private final By confirmBookingBtn   = By.id("confirmBookingBtn");
    private final By bookingAlert        = By.id("bookingAlert");
    private final By backToRoomsBtn      = By.id("backToRoomsBtn");
    private final By bannerName          = By.id("bannerName");
    private final By bannerPrice         = By.id("bannerPrice");
    private final By bookingCard         = By.cssSelector(".booking-card");
    private final By bookingHeader       = By.id("bookingHeader");

    public BookingPage(WebDriver driver) {
        super(driver);
    }

    // ── NAVIGATION ──

    public BookingPage open(String bookingUrl) {
        navigateTo(bookingUrl);
        return this;
    }

    // ── ACTIONS ──

    /** Enter guest full name */
    public BookingPage enterGuestName(String name) {
        type(guestNameField, name);
        return this;
    }

    /** Enter guest email address */
    public BookingPage enterGuestEmail(String email) {
        type(guestEmailField, email);
        return this;
    }

    /** Set check-in date (format: yyyy-MM-dd) */
    public BookingPage setCheckinDate(String date) {
        type(checkinField, date);
        return this;
    }

    /** Set check-out date (format: yyyy-MM-dd) */
    public BookingPage setCheckoutDate(String date) {
        type(checkoutField, date);
        return this;
    }

    /** Enter special requests (optional) */
    public BookingPage enterSpecialRequests(String text) {
        type(specialRequestField, text);
        return this;
    }

    /** Fill all guest details in one step */
    public BookingPage fillGuestDetails(String name, String email) {
        enterGuestName(name);
        enterGuestEmail(email);
        return this;
    }

    /** Click the Confirm Booking button */
    public BookingPage clickConfirmBooking() {
        click(confirmBookingBtn);
        return this;
    }

    /** Click the Back to Rooms link */
    public void clickBackToRooms() {
        click(backToRoomsBtn);
    }

    /** Fill complete booking form and submit */
    public void submitBooking(String name, String email, String checkin, String checkout) {
        enterGuestName(name);
        enterGuestEmail(email);
        setCheckinDate(checkin);
        setCheckoutDate(checkout);
        clickConfirmBooking();
    }

    // ── VERIFICATIONS ──

    /** Get the alert/error message text */
    public String getAlertMessage() {
        return getText(bookingAlert);
    }

    /** Check if alert is currently displayed */
    public boolean isAlertDisplayed() {
        return isDisplayed(bookingAlert);
    }

    /** Get the room name from the selected room banner */
    public String getSelectedRoomName() {
        return getText(bannerName);
    }

    /** Get the price shown in the banner */
    public String getBannerPrice() {
        return getText(bannerPrice);
    }

    /** Check if booking card form is visible */
    public boolean isBookingFormDisplayed() {
        return isDisplayed(bookingCard);
    }

    /** Check if booking page header is displayed */
    public boolean isBookingHeaderDisplayed() {
        return isDisplayed(bookingHeader);
    }

    /** Wait for redirect to confirmation page */
    public void waitForRedirectToConfirmation() {
        waitForUrl("confirmation.html");
    }
}
