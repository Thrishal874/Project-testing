package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * ConfirmationPage — Page Object for confirmation.html
 * Contains all locators and getters for the booking confirmation page.
 */
public class ConfirmationPage extends BasePage {

    // ── LOCATORS ──
    private final By confirmationHeading = By.id("confirmationHeading");
    private final By confirmationMessage = By.id("confirmationMessage");
    private final By confirmBookingId    = By.id("confirmBookingId");
    private final By confirmName         = By.id("confirmName");
    private final By confirmEmail        = By.id("confirmEmail");
    private final By confirmRoom         = By.id("confirmRoom");
    private final By confirmCheckin      = By.id("confirmCheckin");
    private final By confirmCheckout     = By.id("confirmCheckout");
    private final By confirmNights       = By.id("confirmNights");
    private final By confirmTotal        = By.id("confirmTotal");
    private final By backToHomeBtn       = By.id("backToHomeBtn");
    private final By bookAnotherBtn      = By.id("bookAnotherBtn");
    private final By confirmCard         = By.id("confirmCard");


    public ConfirmationPage(WebDriver driver) {
        super(driver);
    }

    // ── NAVIGATION ──

    public ConfirmationPage open(String confirmUrl) {
        navigateTo(confirmUrl);
        return this;
    }

    // ── ACTIONS ──

    /** Click "Back to Home" button */
    public void clickBackToHome() {
        click(backToHomeBtn);
    }

    /** Click "Book Another Room" button */
    public void clickBookAnother() {
        click(bookAnotherBtn);
    }

    // ── VERIFICATIONS / GETTERS ──

    /** Get the booking ID displayed on the page */
    public String getBookingId() {
        return getText(confirmBookingId);
    }

    /** Get the confirmation heading text */
    public String getConfirmationHeading() {
        return getText(confirmationHeading);
    }

    /** Get the confirmation message text */
    public String getConfirmationMessage() {
        return getText(confirmationMessage);
    }

    /** Get the guest name shown */
    public String getGuestName() {
        return getText(confirmName);
    }

    /** Get the guest email shown */
    public String getGuestEmail() {
        return getText(confirmEmail);
    }

    /** Get the room name shown */
    public String getRoomName() {
        return getText(confirmRoom);
    }

    /** Get check-in date text */
    public String getCheckin() {
        return getText(confirmCheckin);
    }

    /** Get check-out date text */
    public String getCheckout() {
        return getText(confirmCheckout);
    }

    /** Get number of nights text */
    public String getNights() {
        return getText(confirmNights);
    }

    /** Get total amount text */
    public String getTotal() {
        return getText(confirmTotal);
    }

    /** Check if the confirmation card is displayed */
    public boolean isConfirmCardDisplayed() {
        return isDisplayed(confirmCard);
    }

    /** Check if booking ID starts with expected prefix */
    public boolean hasValidBookingId() {
        String bid = getBookingId();
        return bid != null && bid.startsWith("GPH") && bid.length() > 3;
    }

    /** Wait for confirmation page to fully load */
    public void waitForConfirmationPage() {
        waitForUrl("confirmation.html");
        waitForElement(confirmBookingId);
    }
}
