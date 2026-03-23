package utils;

import java.io.File;

/**
 * TestConfig — Centralised configuration for test constants.
 * Change FILE_BASE_URL to reflect the actual path to your hotel-site folder.
 */
public class TestConfig {

    // ── PATH TO HOTEL WEBSITE ──
    // Update this path if your hotel-site folder is in a different location
    private static final String HOTEL_SITE_PATH =
            new File("D:/Selenium/hotel-site").getAbsolutePath().replace("\\", "/");

    public static final String BASE_URL       = "file:///" + HOTEL_SITE_PATH + "/";
    public static final String LOGIN_URL      = BASE_URL + "login.html";
    public static final String HOME_URL       = BASE_URL + "index.html";
    public static final String ROOMS_URL      = BASE_URL + "rooms.html";
    public static final String BOOKING_URL    = BASE_URL + "booking.html";
    public static final String CONFIRM_URL    = BASE_URL + "confirmation.html";

    // ── VALID CREDENTIALS ──
    public static final String VALID_USERNAME = "admin";
    public static final String VALID_PASSWORD = "password123";

    // ── INVALID CREDENTIALS ──
    public static final String WRONG_USERNAME = "wronguser";
    public static final String WRONG_PASSWORD = "wrongpassword";

    // ── BOOKING DETAILS ──
    public static final String GUEST_NAME     = "John Doe";
    public static final String GUEST_EMAIL    = "john.doe@example.com";

    // ── TIMEOUTS ──
    public static final int IMPLICIT_WAIT_SECS  = 5;
    public static final int EXPLICIT_WAIT_SECS  = 10;
    public static final int PAGE_LOAD_WAIT_SECS = 15;
}
