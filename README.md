# AwesomeQA E-Commerce Automation Framework

A Selenium 4 + TestNG automation suite for the 32 test cases defined in
`AwesomeQA_Test_Cases.xlsx`, executed against [https://awesomeqa.com/ui/](https://awesomeqa.com/ui/).

Every test case is its own test class, grouped by functional module, so the code maps 1:1 to the Excel
sheet. Tests create their own customer accounts at runtime, so the suite needs no pre-existing test data.

## Tech Stack

| Component | Version |
| --- | --- |
| Java | 17 |
| Selenium WebDriver | 4.54.0 |
| TestNG | 7.12.0 |
| Maven Surefire | 3.5.6 |
| Browser | Google Chrome (default), Microsoft Edge, Mozilla Firefox |

Selenium Manager downloads the matching browser driver automatically, so no driver setup is needed.

## Prerequisites

- JDK 17 or newer on `JAVA_HOME`.
- Maven 3.9+ on `PATH`, or the Maven bundled with IntelliJ IDEA:

```powershell
& "C:\Program Files\JetBrains\IntelliJIdea2026.1\plugins\maven\lib\maven3\bin\mvn.cmd" test
```

## Configuration

Runtime settings live in `src/test/resources/config.properties`:

| Key | Default | Purpose |
| --- | --- | --- |
| `baseUrl` | `https://awesomeqa.com/ui/` | Application under test |
| `browser` | `chrome` | Browser to run (`chrome`, `edge`, or `firefox`) |
| `headless` | `false` | Run without a visible window |
| `timeout` | `45` | Explicit-wait timeout in seconds |

Every key can also be passed on the command line, for example `-Dbrowser=edge -Dheadless=true`.

## Running the Tests

```powershell
# Default: all 32 cases. Known defects and the manual case are reported as skipped.
mvn clean test

# Full: the same suite, but the known-defect tests really execute.
mvn clean test -Pfull

# Bugs only: just the tests in the "known-defect" group.
mvn clean test -Pbugs

# Smoke subset (9 happy-path cases)
mvn test "-DsuiteXmlFile=testng-smoke.xml"

# Cross-browser and/or headless
mvn test -Pfull -Dbrowser=edge
mvn test "-DsuiteXmlFile=testng-smoke.xml" -Dbrowser=firefox -Dheadless=true
```

| Mode | Command | Suite | Result |
| --- | --- | --- | --- |
| Default | `mvn clean test` | `testng.xml` | 32 found, 26 pass, 6 skipped |
| Full | `mvn clean test -Pfull` | `testng.xml` | Known defects run and fail while the bugs exist |
| Bugs only | `mvn clean test -Pbugs` | `testng-bugs.xml` | Only the 5 known-defect tests run |
| Smoke | `mvn test "-DsuiteXmlFile=testng-smoke.xml"` | `testng-smoke.xml` | 9 pass |

In IntelliJ, run a single case from the gutter arrow next to the class or method, or use a **TestNG** run
configuration with *Test kind* = Class/Method.

## Reporting and Screenshots

| Path | Contents |
| --- | --- |
| `target/surefire-reports/` | TestNG / Surefire HTML and XML reports |
| `screenshots/` | One PNG per failed test, named after the test method |

`mvn clean` removes `target/`; old screenshots stay in `screenshots/` until you delete them.

## Project Structure

```
src/test/java/com/awesomeqa/
  config/        ConfigReader
  core/          BasePage (helpers), BaseTest (driver, screenshot, known-defect skip)
  data/          TestData (unique user and address generation)
  pages/         Page objects grouped by area
    account/     Register, Login, Account (forgot password, gift certificate, my account), Address Book
    cart/        Cart
    catalog/     Category, Product, Wishlist, Compare
    common/      Home page, Header component
    information/ Contact Us
    search/      Search
  tests/
    login/ registration/ forgotpassword/ search/ categorynavigation/ productlisting/
    sortingpagination/ productreviews/ wishlist/ productcompare/ shoppingcart/
    coupon/ giftcertificate/ currency/ addressbook/ contactus/ checkout/
src/test/resources/
  config.properties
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

The five `BUG-*` cases document defects observed on the live site. In the default suite they throw
`SkipException` with the BUG-ID as the reason. `-Pfull` (or `-Pbugs`) passes `-DrunKnownDefects=true`, so
the same test bodies really execute:

- `BUG-001` — `%` is accepted as a search wildcard instead of being treated literally (`TC_N05`).
- `BUG-002` — An out-of-stock product can be added to the cart (`TC_N04`). This one currently passes on the
  live site because checkout now sends the customer back to the cart; the test stays in the known-defect
  group because it documents the original defect.
- `BUG-003` — A cart quantity of `-1` is accepted (`TC_N06`).
- `BUG-005` — Cart quantity updates and product removal do not behave as the specification requires (`TC_04`).
- `BUG-006` — The Desktops category menu count (13) does not match the listing total (12) (`TC_N14`).

### Manual Case

`TC_03` (checkout) throws `SkipException` with the reason "Manual test: blocked until the checkout
payment/shipping flow is clarified", so it appears as skipped instead of silently disappearing.

## Design Notes

- **Page Object Model** — page objects expose intent-level actions (`clickLogin`, `enterEmail`,
  `getErrorMessage`); assertions stay in the test classes.
- **One class per test case** — a class name such as `TC_N02_LoginUnregisteredEmailTest` maps directly to
  the Excel row, and its `@Test(description = ...)` repeats the TC ID.
- **Unique test data** — `TestData` builds a fresh e-mail from the current timestamp for every run, so the
  shared demo store keeps working across runs.
- **Simple driver setup** — `BaseTest` starts Chrome by default and switches to Edge or Firefox with a plain
  `if/else` on the `browser` property. It also hides `navigator.webdriver` and retries navigation once
  because the site sometimes shows a bot check before the real page.
- **Known-defect handling** — `BaseTest.skipKnownDefect("BUG-00x")` throws `SkipException` unless
  `-DrunKnownDefects=true` is set. No listener is needed.
- **Stable locators** — selectors are scoped to `#content` where the theme duplicates header and page markup.
- **Sequential runs** — the suite targets a shared public demo site, so tests run one after another.
