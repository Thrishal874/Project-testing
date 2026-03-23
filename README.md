# 🏨 Grand Plaza Hotel — Selenium Automation Project

A complete **Selenium WebDriver + Java + TestNG + Maven** automation testing framework built for the **Grand Plaza Hotel** booking website.

This project demonstrates a **Page Object Model (POM)** test architecture covering the full user flow: Login → Browse Rooms → Book → Confirm.

---

## 📂 Project Structure

```
D:\Selenium\
│
├── hotel-site\                         ← 🌐 Hotel Website (HTML/CSS/JS)
│   ├── index.html                      ← Home page
│   ├── login.html                      ← Login page
│   ├── rooms.html                      ← Rooms listing
│   ├── booking.html                    ← Booking form
│   ├── confirmation.html               ← Booking confirmation
│   ├── style.css                       ← Premium dark navy + gold theme
│   └── script.js                       ← Login/booking logic
│
└── selenium-hotel-automation\         ← ⚙️ Maven Automation Project
    ├── src\
    │   ├── main\java\
    │   │   ├── utils\
    │   │   │   ├── DriverManager.java  ← Singleton WebDriver (WebDriverManager)
    │   │   │   └── TestConfig.java     ← URLs, credentials, timeouts
    │   │   └── pages\
    │   │       ├── BasePage.java       ← Reusable Selenium helpers
    │   │       ├── LoginPage.java      ← Login page POM
    │   │       ├── RoomsPage.java      ← Rooms listing POM
    │   │       ├── BookingPage.java    ← Booking form POM
    │   │       └── ConfirmationPage.java ← Confirmation POM
    │   └── test\java\tests\
    │       ├── BaseTest.java           ← @BeforeMethod / @AfterMethod
    │       ├── LoginTest.java          ← 5 login test cases
    │       ├── BookingTest.java        ← 8 booking test cases
    │       └── NavigationTest.java     ← 6 navigation test cases
    ├── testng.xml                      ← TestNG suite configuration
    └── pom.xml                         ← Maven dependencies
```

---

## 🛠 Technologies Used

| Tool | Version | Purpose |
|---|---|---|
| Java | 11+ | Programming Language |
| Selenium WebDriver | 4.18.1 | Browser Automation |
| TestNG | 7.9.0 | Test Framework |
| Maven | 3.x | Build & Dependency Management |
| WebDriverManager | 5.7.0 | Auto ChromeDriver download |

---

## ⚙️ Test Scenarios (19 Total)

### 🔐 LoginTest (5 tests)
| ID | Test | Expected |
|---|---|---|
| TC_LOGIN_01 | Valid credentials login | Redirect to rooms.html |
| TC_LOGIN_02 | Invalid credentials | Error alert shown |
| TC_LOGIN_03 | Empty username | Error alert shown |
| TC_LOGIN_04 | Empty password | Error alert shown |
| TC_LOGIN_05 | Both fields empty | Error alert shown |

### 🛒 BookingTest (8 tests)
| ID | Test | Expected |
|---|---|---|
| TC_BOOK_01 | Rooms page loads after login | 3 room cards displayed |
| TC_BOOK_02 | Unauthenticated rooms access | Redirect to login |
| TC_BOOK_03 | Correct room names | Standard, Deluxe, Suite shown |
| TC_BOOK_04 | Select room → booking form | Navigates to booking.html |
| TC_BOOK_05 | Booking page shows selected room | Banner shows room name + price |
| TC_BOOK_06 | Complete booking flow | Lands on confirmation.html |
| TC_BOOK_07 | Confirmation page details | Booking ID (GPH...) + guest details |
| TC_BOOK_08 | Invalid email validation | Error alert shown |

### 🧭 NavigationTest (6 tests)
| ID | Test | Expected |
|---|---|---|
| TC_NAV_01 | Home page title | "Grand Plaza" in title |
| TC_NAV_02 | Login page title | "Login" or "Grand Plaza" in title |
| TC_NAV_03 | Rooms page title | "Rooms" or "Grand Plaza" in title |
| TC_NAV_04 | Logout flow | Redirect to login.html |
| TC_NAV_05 | Unauthenticated booking access | Redirect to login |
| TC_NAV_06 | Back to Home from confirmation | Navigate to index.html |

---

## 🚀 How to Run

### Prerequisites
- Java 11+ (check: `java -version`)
- Maven 3.x (check: `mvn -version`)
- Google Chrome browser

### Step 1: Open the Hotel Website
Open `D:\Selenium\hotel-site\index.html` in Chrome to browse the website manually.

**Login credentials:**
- Username: `admin`
- Password: `password123`

### Step 2: Run Automated Tests

```bash
cd D:\Selenium\selenium-hotel-automation
mvn test
```

Maven will:
1. Download dependencies (Selenium, TestNG, WebDriverManager)
2. WebDriverManager auto-downloads the correct ChromeDriver
3. Run all 19 test cases from `testng.xml`

### Step 3: View Results
Test results are printed in the console and saved to:
```
target\surefire-reports\
```

---

## 🎯 Design Patterns Used

- **Page Object Model (POM)**: Each page has its own class with locators + actions
- **Singleton Driver**: One ChromeDriver instance reused across a test session
- **BaseTest**: Shared `@BeforeMethod` setup and `@AfterMethod` teardown
- **BasePage**: Common Selenium utilities inherited by all page objects

---

## 👨‍💻 Author

🎓 Software Engineering Student  
💻 Interested in QA Automation & Software Testing  
🌍 Sri Lanka  

---

⭐ **Star this repo if it helped you learn Selenium automation!**
