---
marp: true
theme: default
paginate: true
backgroundColor: #F7F9FC
color: #1F2937

---

# AwesomeQA Test Automation
## Selenium 4 + TestNG Framework

**Project:** Automated E-Commerce Testing  
**Website:** https://awesomeqa.com/ui/

---

# 1. Project Objective

- Automate 32 e-commerce test cases
- Validate the main customer journeys
- Keep the code reusable and easy to maintain
- Capture a screenshot for every failed test
- Support Chrome, Edge, and Firefox

---

# 2. Tested Application

**AwesomeQA Demo E-Commerce Website**

https://awesomeqa.com/ui/

Main areas covered:

- Account registration and login
- Search and navigation
- Products, wish list, and compare
- Shopping cart and checkout
- Address book and contact form

---

# 3. Technology Stack

| Component | Technology |
|---|---|
| Programming | Java 17 |
| Browser Automation | Selenium WebDriver 4.54.0 |
| Test Framework | TestNG 7.12.0 |
| Build Tool | Maven |
| Test Runner | Maven Surefire 3.5.6 |
| Browsers | Chrome, Edge, Firefox |

The suite uses only Selenium, TestNG, and Surefire. There is no Allure, no Log4j, and no custom
listener: TestNG's own reports, plus failure screenshots, are the test evidence.

---

# 4. Framework Architecture

```text
Test Class
    ↓
Page Object
    ↓
Base Page / Base Test
    ↓
WebDriver / Selenium
    ↓
AwesomeQA Website
```

The framework separates test logic, page interactions, configuration, and browser management.

---

# 5. Page Object Model

- One Java class per page or shared component
- Tests call readable business methods
- Selenium locators stay inside page classes
- Assertions stay in the test classes
- A UI change is usually a one-file edit

Example: `LoginPage.login()`, `CartPage.updateQuantity()`, `HeaderComponent.search()`

---

# 6. Page Objects (13 classes)

```text
pages/
├── account/      AccountPage, AddressBookPage, LoginPage, RegisterPage
├── cart/         CartPage
├── catalog/      CategoryPage, ComparePage, ProductPage, WishlistPage
├── common/       HeaderComponent, HomePage
├── information/  ContactUsPage
└── search/       SearchPage
```

`AccountPage` holds the small account screens (my account, forgot password, gift certificate) so the
package stays readable. `HeaderComponent` stays separate because every page uses the header.

---

# 7. Project Structure

```text
src/test/java/com/awesomeqa/
├── config/       ConfigReader
├── core/         BasePage (helpers), BaseTest (driver, screenshot, skip)
├── data/         TestData (unique users and addresses)
├── pages/        Page Object classes
└── tests/        One test class per test case

src/test/resources/
└── config.properties
```

---

# 8. Test Coverage by Module

- Login and registration
- Forgot password
- Search
- Category navigation
- Product listing and sorting
- Reviews and wish list
- Product compare
- Shopping cart and coupon
- Gift certificate and currency
- Address book and contact form
- Checkout scenario

---

# 9. One Class per Test Case

- 32 test cases → 32 test classes
- Class name = TC ID + short scenario, for example `TC_N02_LoginUnregisteredEmailTest`
- `@Test(description = "TC_N02 - ...")` repeats the TC ID
- Packages match the module: `tests/login`, `tests/cart`, ...
- The code maps 1:1 to the `AwesomeQA_Test_Cases.xlsx` sheet

---

# 10. Test Suites

| Suite | Cases | Purpose |
|---|---:|---|
| `testng.xml` | 32 | Default suite |
| `testng-smoke.xml` | 9 | Quick happy-path check |
| `testng-bugs.xml` | 5 | Known-defect triage only |

TestNG suite files decide which cases run. No listener or custom runner is needed.

---

# 11. Smoke Suite

The smoke suite gives a fast confidence check:

- Login
- No-result search
- Existing-product search
- Currency switching
- Add to wish list
- Add two products to the cart
- Logged-in category navigation

Nine tests, about two minutes on the demo site.

---

# 12. Configuration

`src/test/resources/config.properties`

```properties
baseUrl=https://awesomeqa.com/ui/
browser=chrome
headless=false
timeout=45
```

`ConfigReader` reads the file once, and a `-D` value from the command line wins over the file:

```powershell
mvn test "-Dbrowser=edge" "-Dheadless=true"
```

---

# 13. Supported Browser Execution

```powershell
mvn test "-Dbrowser=chrome"
mvn test "-Dbrowser=edge"
mvn test "-Dbrowser=firefox"
```

`BaseTest` picks the driver with a plain `if/else`, and Selenium Manager downloads the matching
driver automatically. No driver setup on the machine.

---

# 14. Running a Single Test

In IntelliJ IDEA:

1. Open a test class
2. Click the green arrow next to the method
3. The browser opens because `headless=false`
4. Selenium performs the test automatically

Example: `TC_02_CurrencyToggleTest.verifyCurrencyToggle()`

---

# 15. The Three Execution Modes

```powershell
# Default: all 32 cases, known defects skipped
mvn clean test

# Full: known-defect tests really execute
mvn clean test -Pfull

# Bugs only: just the known-defect group
mvn clean test -Pbugs

# Smoke subset (9 cases)
mvn test "-DsuiteXmlFile=testng-smoke.xml"
```

| Mode | Run | Pass | Fail | Skip |
|---|---:|---:|---:|---:|
| Default | 32 | 26 | 0 | 6 |
| Full | 32 | 27 | 4 | 1 |
| Bugs only | 5 | 1 | 4 | 0 |
| Smoke | 9 | 9 | 0 | 0 |

---

# 16. Reusable Test Setup

`BaseTest` provides the shared setup and teardown:

- Create the WebDriver for the chosen browser
- Set page-load timeout, implicit wait, and window size
- Register a fresh customer when a test needs one
- Take a screenshot on failure
- Quit the browser safely
- Skip known-defect tests unless they are enabled

Tests inherit this behaviour instead of repeating browser code.

---

# 17. Test Data Management

`TestData` generates data at runtime:

- Unique e-mail address per run (timestamp based)
- Random first and last name
- Address values for the address book

This avoids conflicts on the shared demo store and needs no permanent test accounts.

---

# 18. Synchronization and Stability

Synchronization:

- Explicit `WebDriverWait` for visible and clickable elements
- No fixed `Thread.sleep` in page actions
- URL and text waits for navigation and alerts

Stability:

- `EAGER` page-load strategy
- Desktop viewport in headless runs, so responsive header text stays visible
- Retry navigation once, because the site sometimes shows a bot check first
- CDP script hides `navigator.webdriver`
- Selectors scoped to `#content` where the theme repeats markup

---

# 19. Reporting and Evidence

| Path | Contents |
|---|---|
| `target/surefire-reports/` | TestNG / Surefire HTML and XML reports |
| `screenshots/` | One PNG per failed test, named after the method |

There is no external report tool. TestNG's report plus the screenshot is the evidence for each run.

---

# 20. Defect and Manual Case Handling

Known defects are marked with a defect ID:

- `BUG-001` — wildcard search behaviour (`TC_N05`)
- `BUG-002` — out-of-stock product (`TC_N04`)
- `BUG-003` — negative cart quantity (`TC_N06`)
- `BUG-005` — cart update and removal (`TC_04`)
- `BUG-006` — category count mismatch (`TC_N14`)

`BaseTest.skipKnownDefect("BUG-00x")` throws `SkipException` in the default run. With
`-DrunKnownDefects=true` (`-Pfull`, `-Pbugs`) the same test body executes and fails while the bug exists.
Assertions are never relaxed to hide a defect.

`TC_03` (checkout) throws its own `SkipException` and is reported as a manual case.

---

# 21. Demo and Conclusion

### Demonstration

1. Run one test method visibly and watch the browser
2. Run the smoke suite for a fast green result
3. Run `-Pbugs` to show the documented defects failing
4. Open `target/surefire-reports`
5. Show a failure screenshot in `screenshots/`

### Conclusion

A small Selenium + TestNG framework that maps one test class to each test case, runs in three
modes, and keeps known defects visible instead of hiding them.
