---
marp: true
theme: default
paginate: true
backgroundColor: #F7F9FC
color: #1F2937

---

# AwesomeQA Test Automation
## Selenium 4 + TestNG Framework

**Presentation:** Automated E-Commerce Testing  
**Website:** https://awesomeqa.com/ui/

---

# 1. Project Objective

- Automate 32 e-commerce test cases
- Validate core customer journeys
- Provide reusable and maintainable test automation
- Generate readable logs, reports, and screenshots
- Support Chrome, Edge, and Firefox

---

# 2. Tested Application

**AwesomeQA Demo E-Commerce Website**

https://awesomeqa.com/ui/

Main areas covered:

- Account registration and login
- Search and navigation
- Products and wishlist
- Shopping cart and checkout
- Address book and contact form

---

# 3. Technology Stack

| Component | Technology |
|---|---|
| Programming | Java 25 |
| Browser Automation | Selenium WebDriver 4.54 |
| Test Framework | TestNG 7.12 |
| Build Tool | Maven |
| Reporting | Allure 3.2 |
| Logging | Log4j2 |
| Browsers | Chrome, Edge, Firefox |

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

- Each web page has a dedicated Java class
- Tests call readable business methods
- Selenium locators stay inside page classes
- Assertions remain visible in test classes
- UI changes require fewer test edits

Example: `LoginPage.login()`, `CartPage.updateQuantity()`

---

# 6. Project Structure

```text
src/test/java/com/awesomeqa/
├── config/       Configuration reader
├── core/         Base classes and WebDriver factory
├── data/         Test-data generation
├── pages/        Page Object classes
├── tests/        TestNG test cases
└── utils/        Reports, screenshots, listeners

src/test/resources/
└── config.properties
```

---

# 7. Test Coverage by Module

- Login and registration
- Forgot password
- Search
- Category navigation
- Product listing and sorting
- Reviews and wishlist
- Product compare
- Shopping cart and coupons
- Gift certificates and currency
- Address book and contact form
- Checkout scenario

---

# 8. Test Suites

| Suite | Cases | Purpose |
|---|---:|---|
| `testng.xml` | 32 | Default suite |
| `testng-smoke.xml` | 9 | Quick happy-path validation |
| `testng-all.xml` | 32 | Full defect-triage execution |

Test suites control which cases run and in which order.

---

# 9. Smoke Suite

The smoke suite provides a fast confidence check for essential flows:

- Login
- Existing-product search
- Currency switching
- Price sorting
- Items-per-page selection
- Add to wishlist
- Add two cart products
- Add delivery address
- Contact form

---

# 10. Browser Configuration

Configuration file:

`src/test/resources/config.properties`

```properties
baseUrl=https://awesomeqa.com/ui/
browser=chrome
headless=false
timeout=45
```

Set `headless=false` to watch the browser and `headless=true` for background execution.

---

# 11. Supported Browser Execution

Run tests in Chrome:

```powershell
mvn test "-Dbrowser=chrome"
```

Run tests in Edge:

```powershell
mvn test "-Dbrowser=edge"
```

Run tests in Firefox:

```powershell
mvn test "-Dbrowser=firefox"
```

Selenium Manager resolves compatible drivers automatically.

---

# 12. Running Individual Test Cases

In IntelliJ IDEA:

1. Open a test Java class
2. Select a test method
3. Click the green Run button
4. The browser opens because `headless=false`
5. Selenium performs the test automatically

Example test method:

`verifyValidAndInvalidLogin()`

---

# 13. Running the Complete Suite

```powershell
mvn test
```

Run only smoke tests:

```powershell
mvn test "-DsuiteXmlFile=testng-smoke.xml"
```

Run visible browser mode explicitly:

```powershell
mvn test "-Dheadless=false"
```

---

# 14. Reusable Test Setup

`BaseTest` provides shared setup and teardown:

- Initialize WebDriver
- Open the application
- Register or log in test users
- Configure suite listeners
- Quit the browser safely

Tests inherit setup behavior instead of repeating browser code.

---

# 15. Test Data Management

The framework generates test data at runtime:

- Unique email addresses
- Random user names
- Address values
- Repeatable product scenarios

This helps prevent conflicts between test executions and avoids dependence on permanent test accounts.

---

# 16. Synchronization Strategy

The framework uses explicit Selenium waits.

Benefits:

- Waits for actual page conditions
- Reduces flaky timing failures
- Uses bounded timeout values
- Handles dynamically loaded elements
- Prevents fixed sleeps in most scenarios

---

# 17. Browser Stability Features

- Unique temporary browser profiles
- `EAGER` page-load strategy
- Increased Selenium wait timeout
- Browser-specific options
- Stealth settings for Cloudflare-sensitive website behavior
- Bounded WebDriver teardown

---

# 18. Reporting and Evidence

All test artifacts are stored in:

`test-output/`

Includes:

- Allure raw results
- Static Allure report
- Surefire reports
- Execution logs
- Screenshot attachments for failures

---

# 19. Defect and Manual Case Handling

Known defect cases are clearly marked with defect IDs.

Example:

- `BUG-001` — wildcard search behavior
- `BUG-002` — out-of-stock product
- `BUG-003` — negative cart quantity
- `BUG-005` — cart update/removal behavior
- `BUG-006` — category count mismatch

The default suite reports these cases as skipped. The full suite can execute them for triage.

---

# 20. Demo and Conclusion

### Demonstration

1. Run one test method visibly
2. Watch the browser navigate and interact
3. Observe pass/fail status
4. Open Allure reporting
5. Review logs and screenshots

### Conclusion

A reusable Selenium + TestNG framework for visible, maintainable, and reportable browser automation.

