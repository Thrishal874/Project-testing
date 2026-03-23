package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.stream.Collectors;

/**
 * RoomsPage — Page Object for rooms.html
 * Contains all locators and actions for the rooms listing page.
 */
public class RoomsPage extends BasePage {

    // ── LOCATORS ──
    private final By roomsGrid       = By.id("roomsGrid");
    private final By roomCards       = By.cssSelector(".room-card");
    private final By pageHeader      = By.id("pageHeader");
    private final By logoutBtn       = By.id("logoutBtn");

    // Book buttons by room ID
    private final By bookStandardBtn = By.id("bookBtn-standard");
    private final By bookDeluxeBtn   = By.id("bookBtn-deluxe");
    private final By bookSuiteBtn    = By.id("bookBtn-suite");

    // Room name headings inside cards
    private final By roomNames       = By.cssSelector(".room-card .room-body h3");


    public RoomsPage(WebDriver driver) {
        super(driver);
    }

    // ── NAVIGATION ──

    public RoomsPage open(String roomsUrl) {
        navigateTo(roomsUrl);
        return this;
    }

    // ── ACTIONS ──

    /** Click "Book Now" on the Standard room */
    public void bookStandardRoom() {
        click(bookStandardBtn);
    }

    /** Click "Book Now" on the Deluxe room */
    public void bookDeluxeRoom() {
        click(bookDeluxeBtn);
    }

    /** Click "Book Now" on the Presidential Suite */
    public void bookSuiteRoom() {
        click(bookSuiteBtn);
    }

    /** Click "Book Now" by index (0=Standard, 1=Deluxe, 2=Suite) */
    public void bookRoomByIndex(int index) {
        List<WebElement> btns = driver.findElements(By.cssSelector("[id^='bookBtn-']"));
        if (index < btns.size()) {
            btns.get(index).click();
        }
    }

    /** Click Logout button */
    public void clickLogout() {
        click(logoutBtn);
    }

    // ── VERIFICATIONS ──

    /** Get list of all room card WebElements */
    public List<WebElement> getRoomCards() {
        return driver.findElements(roomCards);
    }

    /** Get number of room cards displayed */
    public int getRoomCount() {
        return driver.findElements(roomCards).size();
    }

    /** Get all room name texts */
    public List<String> getRoomNames() {
        wait.until(ExpectedConditions.presenceOfElementLocated(roomNames));
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {} // wait for fadeUp animation
        return driver.findElements(roomNames)
                .stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    /** Check if the rooms grid container is displayed */
    public boolean isRoomsGridDisplayed() {
        return isDisplayed(roomsGrid);
    }

    /** Check if page header is displayed */
    public boolean isPageHeaderDisplayed() {
        return isDisplayed(pageHeader);
    }

    /** Wait for redirect to booking page */
    public void waitForRedirectToBooking() {
        waitForUrl("booking.html");
    }

    /** Wait for redirect to login page (unauthenticated access) */
    public void waitForRedirectToLogin() {
        waitForUrl("login.html");
    }
}
