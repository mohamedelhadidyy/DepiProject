# AwesomeQA E-Commerce Automation Framework

A Selenium 4 + TestNG automation suite for the 32 test cases defined in
`Test Cases Execution Flow.xlsx`, executed against [https://awesomeqa.com/ui/](https://awesomeqa.com/ui/).

Every test case is implemented as its own test class, grouped by functional module. Tests create their own
user accounts at runtime, so the suite has no dependency on pre-existing credentials or test data.

## Tech Stack

| Component | Version |
| --- | --- |
| Java | 25 |
| Selenium WebDriver | 4.54.0 |
| TestNG | 7.12.0 |
| Allure Report | 3.2.0 |
| Log4j2 | 2.26.1 |
| Maven Surefire | 3.5.6 |
| Browser | Google Chrome, Microsoft Edge, Mozilla Firefox (Selenium Manager resolves drivers) |

## Prerequisites

- JDK 25 on `JAVA_HOME`.
- Maven 3.9+ on `PATH` (or use the Maven bundled with IntelliJ IDEA).
- Google Chrome installed.

On this workstation Maven is not on `PATH`; the bundled distribution can be used instead:

```powershell
& "C:\Program Files\JetBrains\IntelliJIdea2026.1\plugins\maven\lib\maven3\bin\mvn.cmd" test
```

Selenium Manager automatically downloads a compatible ChromeDriver, so no manual driver setup is required.

## Configuration

Runtime settings live in `src/test/resources/config.properties`:

| Key | Default | Purpose |
| --- | --- | --- |
| `baseUrl` | `https://awesomeqa.com/ui/` | Application under test |
| `browser` | `chrome` | Browser to run (`chrome`, `edge`, or `firefox`) |
| `headless` | `false` | Run without a visible window (set `true` for CI) |
| `timeout` | `45` | Explicit-wait timeout in seconds |

Tests launch a visible, maximized browser by default. Pass `-Dheadless=true` (or set `headless=true` in
`config.properties`) for CI or headless machines.

## Running the Tests

```powershell
# Default suite: all 32 cases; documented defects and manual cases are reported as skipped
mvn test

# Smoke subset (9 happy-path cases)
mvn test -DsuiteXmlFile=testng-smoke.xml

# Cross-browser execution (chrome, edge, or firefox)
mvn test -Dbrowser=edge -DsuiteXmlFile=testng-smoke.xml
mvn test -Dbrowser=firefox -DsuiteXmlFile=testng-smoke.xml

# Headless execution (visible browser is the default)
mvn test -Dheadless=true
mvn test -Dbrowser=edge -Dheadless=true -DsuiteXmlFile=testng-smoke.xml

# Defect triage: known-defect tests execute; manual cases still skip
mvn test -Pfull

# Single test (the suite XML is bypassed so -Dtest is honoured)
mvn test -Psingle -Dtest=TC_01_ValidAndInvalidLoginTest
mvn test -Psingle -Dtest=TC_01_ValidAndInvalidLoginTest#verifyValidAndInvalidLogin

# Any custom suite
mvn test -DsuiteXmlFile=path/to/suite.xml
```

| Suite file | Cases | Notes |
| --- | --- | --- |
| `testng.xml` | 32 | Default; 26 pass, 6 reported as skipped with a reason |
| `testng-smoke.xml` | 9 | Happy-path confidence check |

In IntelliJ, run a single case from the gutter arrow next to the class or method, or add a **TestNG**
run configuration with *Test kind* = Class/Method. VM options such as `-Dbrowser=edge -Dheadless=false`
work the same way as on the command line.

## Reporting and Test Output

Every test artifact is written to one easy-to-find folder at the project root: `test-output/`.

| Path | Contents |
| --- | --- |
| `test-output/allure-report/index.html` | Static Allure HTML report — open this file |
| `test-output/allure-results/` | Raw Allure results (XML/JSON and attachments) |
| `test-output/surefire-reports/` | TestNG / Surefire HTML and XML reports |
| `test-output/logs/test-execution.log` | Full run log for the latest run |

```powershell
# Run the tests, then build the static report
mvn clean test
mvn allure:report

# Build and open the report locally
mvn allure:serve
```

A screenshot of the failing page is attached to the report automatically for every failed test.
Logs are written to both the console and `test-output/logs/test-execution.log`.

`mvn clean` removes `test-output/` together with `target/`, so each run starts from a clean slate.

## Project Structure

```
src/test/java/com/awesomeqa/
  config/        ConfigReader
  core/          BasePage, BaseTest, DriverFactory
  data/          TestData (unique user and address generation)
  pages/         Page objects grouped by area
    account/     Register, Login, Forgot Password, Address Book, Gift Certificate, My Account
    cart/        Cart
    catalog/     Category, Product, Wishlist, Compare
    common/      Home, Header component
    information/ Contact Us
    search/      Search
  utils/         ScreenshotUtils, TestListener, KnownDefectSkipListener
  tests/
    login/ registration/ forgotpassword/ search/ categorynavigation/ productlisting/
    sortingpagination/ productreviews/ wishlist/ productcompare/ shoppingcart/
    coupon/ giftcertificate/ currency/ addressbook/ contactus/ checkout/
src/test/resources/
  config.properties
  log4j2.xml
test-output/                 Generated: Allure report, raw results, Surefire reports, logs
```

## Coverage

| Module | Case | Scenario | Group |
| --- | --- | --- | --- |
| Login | `TC_01` | Sign in with valid and invalid credentials | smoke |
| Login | `TC_N02` | Login with an unregistered email and wrong password | regression |
| Login | `TC_N21` | Login with empty email and password | regression |
| Registration | `TC_N01` | Register with all fields empty and privacy unchecked | regression |
| Registration | `TC_N12` | Register with mismatched password confirmation | regression |
| Registration | `TC_N20` | Register with an already registered email | regression |
| Forgot Password | `TC_N07` | Forgotten-password request for an unregistered email | regression |
| Search | `TC_N03` | Search for a term with no match | smoke |
| Search | `TC_N05` | Search with the `%` wildcard (`BUG-001`) | known-defect |
| Search | `TC_N17` | Logged-in user searches for an existing product | smoke |
| Search | `TC_N22` | Search including product descriptions | regression |
| Category Navigation | `TC_N15` | Hover a main category and verify its submenu | regression |
| Category Navigation | `TC_N16` | Navigate from a main category to a sub-category | regression |
| Category Navigation | `TC_N18` | Logged-in user opens the main categories | regression |
| Product Listing | `TC_N13` | Special price matches between card and product page | regression |
| Product Listing | `TC_N14` | Category product count matches the listing total (`BUG-006`) | known-defect |
| Sorting and Pagination | `TC_N10` | Sort by price ascending and descending | regression |
| Sorting and Pagination | `TC_N24` | Change items shown per page | regression |
| Product Reviews | `TC_06` | Review submission with boundary length validation | regression |
| Wish List | `TC_N08` | Add a product to the wish list | smoke |
| Wish List | `TC_N23` | Remove a product from the wish list | regression |
| Product Compare | `TC_N09` | Add two products and verify the comparison page | regression |
| Shopping Cart | `TC_N04` | Add an out-of-stock product (`BUG-002`) | known-defect |
| Shopping Cart | `TC_N06` | Set cart quantity to `-1` (`BUG-003`) | known-defect |
| Shopping Cart | `TC_N19` | Add two products and verify totals | smoke |
| Shopping Cart | `TC_04` | Update quantity and remove a product (`BUG-005`) | known-defect |
| Coupon | `TC_05` | Invalid coupon error handling | regression |
| Gift Certificate | `TC_N11` | Submit the empty gift-certificate form | regression |
| Currency | `TC_02` | Toggle between US Dollar and Euro | regression |
| Address Book | `TC_08` | Add a new delivery address | regression |
| Contact Us | `TC_07` | Submit a customer inquiry | regression |
| Checkout | `TC_03` | Complete end-to-end checkout | manual |

### Known Defects

The five `BUG-*` cases document defects observed on the live site. In the default suite they are reported
as **skipped**, with the test description (including the BUG-ID) as the skip reason. Running `-Pfull`
executes them for triage; they are expected to fail while the defects remain:

- `BUG-001` — `%` is accepted as a search wildcard instead of being treated literally.
- `BUG-002` — An out-of-stock product can be added to the cart.
- `BUG-003` — A cart quantity of `-1` is accepted.
- `BUG-005` — Cart quantity updates and product removal do not behave as the specification requires.
- `BUG-006` — The Desktops category menu count (13) does not match the listing total (12).

### Manual Cases

- `TC_03` — Checkout is blocked in the specification until the payment/shipping flow is clarified.

It throws `SkipException` with the reason above, so it appears as skipped in every suite rather than
silently disappearing.

## Design Notes

- **Page Object Model** — page objects expose intent-level actions; assertions stay in the test classes.
- **Data-driven test data** — `TestData` generates unique emails and address values for each run.
- **Self-registration** — `BaseTest.registerNewUser()` and `loginAsRegisteredUser()` create and sign in a
  fresh account, so tests remain independent.
- **Thread-local driver** — `DriverFactory` keeps a `WebDriver` per thread, ready for future parallel runs.
- **Known-defect visibility** — the default suite registers `KnownDefectSkipListener`, which reports each
  `known-defect` test as skipped with its BUG-ID. `-Pfull` (or `-DskipKnownDefects=false`) switches the
  same listener off so those tests run for triage.
- **Resilient navigation** — Chrome uses `PageLoadStrategy.EAGER`, stealth options, and a CDP override for
  `navigator.webdriver` so slow resources and the site's Cloudflare check do not stall navigation.
- **Bounded teardown** — each driver gets a unique temporary Chrome profile. If `quit()` hangs, teardown stops
  the driver service and force-kills only the Chrome processes using that profile.
- **Dropdown navigation** — category sort and page-size selects are driven by the selected option's URL,
  which is the same navigation their `onchange` handler performs.
- **Bootstrap-safe menu navigation** — top-level menu links carry `data-toggle="dropdown"`, which cancels a
  normal click, so `clickMainCategory` navigates to the link's `href` instead.
- **Stable locators** — selectors are scoped to `#content` where the theme duplicates header and page markup.

## Notes

- The suite runs sequentially (`parallel="none"`) because it targets a shared public demo site.
- Registration, login, and review flows write data to the live demo store; unique generated emails keep the
  runs isolated from each other.
