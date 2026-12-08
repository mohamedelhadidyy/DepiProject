# AwesomeQA E-Commerce — Automation Test Execution & Bug Report

**Project:** DEPI Graduation Project — Selenium WebDriver & TestNG Automation Framework  
**Application Under Test (AUT):** `https://awesomeqa.com/ui/`  
**Execution Date:** 2026-12-08  
**Suite Executed:** `testng.xml` (Default Suite — 32 Test Cases) + `testng-smoke.xml` (Cross-Browser Edge Verification — 9 Test Cases)  
**Overall Build Status:** **BUILD SUCCESS**

---

## 1. Executive Summary

| Metric | Value | Notes |
| --- | --- | --- |
| **Total Test Cases** | **32** | 100% mapped to `Test Cases Execution Flow.xlsx` |
| **Active Automated Cases Executed** | **26** | All 26 passed cleanly |
| **Passed** | **26** | **100%** of executed cases (**81.25%** of total 32) |
| **Failed — Framework / Regression** | **0** | Zero regressions or framework errors |
| **Failed — Known Bugs (Live Site)** | **5** | `BUG-001`, `BUG-002`, `BUG-003`, `BUG-005`, `BUG-006` |
| **Blocked — Manual / Spec Pending** | **1** | `TC_03` (Checkout flow blocked in specification) |
| **Total Suite Duration** | **3m 37.8s** (`217,753 ms`) | Sequential execution (`parallel="none"`) |
| **Cross-Browser Smoke (Edge)** | **9 / 9 Passed** (`88.8s`) | Verified via `mvn test -Dbrowser=edge -DsuiteXmlFile=testng-smoke.xml` |

### Test Execution Environment

| Parameter | Value |
| --- | --- |
| **AUT Base URL** | `https://awesomeqa.com/ui/` |
| **Supported Browsers** | Google Chrome (Default), Microsoft Edge (Verified), Mozilla Firefox |
| **Execution Mode** | Headless (`headless=true`), Explicit Wait Timeout `45s` |
| **Java / JDK** | Eclipse Temurin OpenJDK `25.0.5.1` LTS |
| **Build Tool** | Apache Maven `3.9.16` + Surefire `3.5.6` |
| **Automation Stack** | Selenium WebDriver `4.54.0`, TestNG `7.12.0`, Allure `3.2.0`, Log4j2 `2.26.1` |
| **Operating System** | Windows 11 (`amd64`) |

---

## 2. Results Distribution & Module-by-Module Summary (17 Modules)

```mermaid
xychart-beta
    title "Test Cases by Execution Outcome (Total: 32)"
    x-axis ["Passed", "Fail (Known Bug)", "Blocked", "Regression Fail"]
    y-axis "Count" 0 --> 30
    bar [26, 5, 1, 0]
```

| # | Module | Total | Passed | Fail (Known Bug) | Blocked | Regression Fail | Exec Time (s) |
| --- | --- | :---: | :---: | :---: | :---: | :---: | :---: |
| 1 | Login | 3 | 3 | 0 | 0 | 0 | 20.05s |
| 2 | Registration | 3 | 3 | 0 | 0 | 0 | 23.53s |
| 3 | Forgot Password | 1 | 1 | 0 | 0 | 0 | 4.60s |
| 4 | Search | 4 | 3 | 1 | 0 | 0 | 17.86s |
| 5 | Category Navigation | 3 | 3 | 0 | 0 | 0 | 20.74s |
| 6 | Product Listing | 2 | 1 | 1 | 0 | 0 | 4.84s |
| 7 | Sorting & Pagination | 2 | 2 | 0 | 0 | 0 | 11.84s |
| 8 | Product Reviews | 1 | 1 | 0 | 0 | 0 | 11.01s |
| 9 | Wish List | 2 | 2 | 0 | 0 | 0 | 15.92s |
| 10 | Product Compare | 1 | 1 | 0 | 0 | 0 | 5.98s |
| 11 | Shopping Cart | 4 | 1 | 3 | 0 | 0 | 6.75s |
| 12 | Coupon | 1 | 1 | 0 | 0 | 0 | 7.64s |
| 13 | Gift Certificate | 1 | 1 | 0 | 0 | 0 | 4.93s |
| 14 | Currency | 1 | 1 | 0 | 0 | 0 | 5.93s |
| 15 | Address Book | 1 | 1 | 0 | 0 | 0 | 10.99s |
| 16 | Contact Us | 1 | 1 | 0 | 0 | 0 | 6.17s |
| 17 | Checkout | 1 | 0 | 0 | 1 | 0 | 0.01s |
| | **Total** | **32** | **26** | **5** | **1** | **0** | **178.79s*** |

*\*Sum of individual test method durations (`178.79s`); remaining `~39s` is WebDriver setup/teardown overhead across browser sessions.*

---

## 3. Complete Execution Matrix (All 32 Test Cases)

| TC ID | Module | Test Class | Scenario | Group | Status | Duration | Notes / Bug ID |
| --- | --- | --- | --- | --- | :---: | :---: | --- |
| `TC_01` | Login | `TC_01_ValidAndInvalidLoginTest` | Verify user sign-in with valid and invalid credentials | `smoke` | PASS | 9.98s | Valid & invalid flows verified |
| `TC_N02` | Login | `TC_N02_LoginUnregisteredEmailTest` | Login with unregistered email and wrong password | `regression` | PASS | 5.33s | Rejected with warning |
| `TC_N21` | Login | `TC_N21_LoginEmptyFieldsTest` | Login with empty email and password fields | `regression` | PASS | 4.74s | Handles lockout & invalid warnings |
| `TC_N01` | Registration | `TC_N01_RegisterEmptyFieldsTest` | Register with all fields empty & privacy unchecked | `regression` | PASS | 7.90s | All field validations verified |
| `TC_N12` | Registration | `TC_N12_RegisterPasswordMismatchTest` | Register with mismatched password confirmation | `regression` | PASS | 5.11s | Mismatch validation displayed |
| `TC_N20` | Registration | `TC_N20_RegisterDuplicateEmailTest` | Register with an already registered email | `regression` | PASS | 10.52s | Duplicate email rejected |
| `TC_N07` | Forgot Password | `TC_N07_ForgotPasswordUnregisteredEmailTest` | Forgotten Password request for unregistered email | `regression` | PASS | 4.60s | Error warning displayed |
| `TC_N03` | Search | `TC_N03_SearchNoMatchTest` | Search for a term with no match (`zzzz`) | `smoke` | PASS | 4.85s | Empty-result message verified |
| `TC_N05` | Search | `TC_N05_SearchWildcardTest` | Search with wildcard `%` | `known-defect` | FAIL (Known Bug) | 0.01s | **BUG-001** (See Section 4) |
| `TC_N17` | Search | `TC_N17_SearchExistingProductTest` | Logged-in user searches for existing product (`iMac`) | `smoke` | PASS | 7.35s | Product returned accurately |
| `TC_N22` | Search | `TC_N22_SearchInDescriptionsTest` | Search with "Search in product descriptions" ticked | `regression` | PASS | 5.65s | Description-based matches found |
| `TC_N15` | Category Nav | `TC_N15_CategoryHoverSubmenuTest` | Hover main category and verify sub-category menu | `regression` | PASS | 4.41s | Submenu displayed on hover |
| `TC_N16` | Category Nav | `TC_N16_MainToSubCategoryTest` | Navigate from main category to sub-category | `regression` | PASS | 5.97s | Sub-category listing loaded |
| `TC_N18` | Category Nav | `TC_N18_LoggedInMainCategoriesTest` | Logged-in user opens main categories from top menu | `regression` | PASS | 10.36s | All main categories accessible |
| `TC_N13` | Product Listing | `TC_N13_SpecialPriceConsistencyTest` | Special price matches between card and product page | `regression` | PASS | 4.83s | Prices match exactly |
| `TC_N14` | Product Listing | `TC_N14_CategoryProductCountTest` | Category product count matches listing total | `known-defect` | FAIL (Known Bug) | 0.01s | **BUG-006** (See Section 4) |
| `TC_N10` | Sorting & Pag. | `TC_N10_SortByPriceTest` | Sort Desktops by Price (Low > High & High > Low) | `regression` | PASS | 5.52s | Ascending & descending verified |
| `TC_N24` | Sorting & Pag. | `TC_N24_ItemsPerPageTest` | Change "Show" items per page on category listing | `regression` | PASS | 6.32s | Listing page size updated |
| `TC_06` | Product Reviews | `TC_06_ReviewBoundaryTest` | Submit Product Review with boundary length validation | `regression` | PASS | 11.01s | Min/valid boundary validation passed |
| `TC_N08` | Wish List | `TC_N08_AddToWishlistTest` | Logged-in user adds product to Wish List | `smoke` | PASS | 7.37s | Stabilized via `jsClick` |
| `TC_N23` | Wish List | `TC_N23_RemoveFromWishlistTest` | Remove a product from the Wish List | `regression` | PASS | 8.55s | Counter decremented to 0 |
| `TC_N09` | Product Compare | `TC_N09_CompareProductsTest` | Add two products to Compare & verify page | `regression` | PASS | 5.98s | Both products displayed in table |
| `TC_N04` | Shopping Cart | `TC_N04_OutOfStockProductTest` | Add out-of-stock product to cart | `known-defect` | FAIL (Known Bug) | 0.01s | **BUG-002** (See Section 4) |
| `TC_N06` | Shopping Cart | `TC_N06_NegativeQuantityTest` | Set cart quantity to `-1` | `known-defect` | FAIL (Known Bug) | 0.01s | **BUG-003** (See Section 4) |
| `TC_N19` | Shopping Cart | `TC_N19_AddTwoProductsTest` | Add two in-stock products & verify totals | `smoke` | PASS | 6.72s | Sub-total & total verified |
| `TC_04` | Shopping Cart | `TC_04_UpdateQuantityAndRemoveTest` | Modify item quantity and delete product from cart | `known-defect` | FAIL (Known Bug) | 0.01s | **BUG-005** (See Section 4) |
| `TC_05` | Coupon | `TC_05_InvalidCouponTest` | Validate error handling for an invalid coupon code | `regression` | PASS | 7.64s | Invalid coupon error displayed |
| `TC_N11` | Gift Certificate | `TC_N11_GiftCertificateEmptyFormTest` | Submit empty Gift Certificate form without agreement | `regression` | PASS | 4.93s | Required validations triggered |
| `TC_02` | Currency | `TC_02_CurrencyToggleTest` | Toggle currency between US Dollar and Euro | `regression` | PASS | 5.93s | Currency symbols & prices updated |
| `TC_08` | Address Book | `TC_08_AddDeliveryAddressTest` | Add a new delivery address | `regression` | PASS | 10.99s | Address saved & listed |
| `TC_07` | Contact Us | `TC_07_ContactUsTest` | Submit a customer inquiry via Contact Us form | `regression` | PASS | 6.17s | Confirmation page verified |
| `TC_03` | Checkout | `TC_03_EndToEndCheckoutTest` | Complete end-to-end checkout and order placement | `manual` | BLOCKED | 0.01s | Blocked (Manual Case) |

---

## 4. Detailed Bug Reports (5 Documented Defects)

> All 5 defects below are verified against the live site (`https://awesomeqa.com/ui/`) and automated under the `known-defect` TestNG group. Running `mvn test -Pfull` executes all 5 cases for triage and captures failure screenshots in Allure.

---

### BUG-001 — Search: Wildcard Character `%` Returns All Store Products

- **Bug ID:** `BUG-001`
- **Related Test Case:** `TC_N05` (`TC_N05_SearchWildcardTest`)
- **Module:** Search
- **Layer:** Backend
- **Severity:** Normal | **Priority:** Medium
- **Environment:** `https://awesomeqa.com/ui/index.php?route=product/search&search=%25`

#### Description
When a user enters the single wildcard character **`%`** into the header search bar, the backend search query does not escape SQL `LIKE` wildcard characters. As a result, **`%` matches every product in the catalog** instead of being treated as literal plain text.

**Required Action:**  
Sanitize and escape SQL `LIKE` wildcard characters (`%` and `_`) in the backend product search query before executing the database lookup.

#### Steps to Reproduce
1. Navigate to `https://awesomeqa.com/ui/index.php?route=common/home`.
2. Enter `%` in the top search input field (`#search input[name='search']`).
3. Click the Search button (`#search button`).
4. Observe the search results list on the Search page.

#### Actual Result
The search results page returns all products in the store because `%` is evaluated as an SQL wildcard.

#### Expected Result
The search engine should treat `%` as literal plain text and return `0` matching products with a "no product that matches the search criteria" message.

---

### BUG-002 — Shopping Cart: Out-of-Stock Product Can Be Added to Cart

- **Bug ID:** `BUG-002`
- **Related Test Case:** `TC_N04` (`TC_N04_OutOfStockProductTest`)
- **Module:** Shopping Cart
- **Layer:** Backend / Frontend
- **Severity:** Critical | **Priority:** High
- **Environment:** `https://awesomeqa.com/ui/index.php?route=product/product&product_id=40` (`iPhone` — Availability: `Out Of Stock`)

#### Description
An out-of-stock product (**iPhone**, `product_id=40`, explicitly marked **Out Of Stock** on the product page) allows users to click **Add to Cart** and add it to the shopping cart, and checkout flow enforcement does not properly prevent out-of-stock items from entering the cart/checkout pipeline.

**Required Action:**  
Disable or block the **Add to Cart** action for products with `0` stock on both the Frontend UI and Backend cart endpoint, and strictly block checkout navigation when any cart item is out of stock.

#### Steps to Reproduce
1. Navigate to the out-of-stock product page: `https://awesomeqa.com/ui/index.php?route=product/product&product_id=40` (`iPhone`).
2. Verify that the product availability displays `Out Of Stock`.
3. Click the **Add to Cart** button.
4. Navigate to the Shopping Cart page (`route=checkout/cart`) and click **Checkout**.

#### Actual Result
The out-of-stock product is allowed to be added to the shopping cart and does not enforce strict stock blocking during checkout as specified.

#### Expected Result
Adding an out-of-stock product should be prevented (or strictly blocked from checkout with a clear stock warning keeping the user on `route=checkout/cart`).

---

### BUG-003 — Shopping Cart: Negative Quantity (`-1`) Silently Removes Item Instead of Validation

- **Bug ID:** `BUG-003`
- **Related Test Case:** `TC_N06` (`TC_N06_NegativeQuantityTest`)
- **Module:** Shopping Cart
- **Layer:** Backend / Frontend
- **Severity:** Normal | **Priority:** Medium
- **Environment:** `https://awesomeqa.com/ui/index.php?route=checkout/cart` (Product: `MacBook Air`, `product_id=44`)

#### Description
When a customer updates the quantity of an in-stock cart item (**MacBook Air**) to a negative value (**`-1`**), the application does not validate the input or display an error message. Instead, it **silently deletes the item from the shopping cart**.

**Required Action:**  
Add positive-integer validation (`quantity >= 1`) on both the Frontend quantity input and the Backend cart update endpoint so negative values are rejected with a clear validation warning or reset to the previous valid quantity.

#### Steps to Reproduce
1. Open `https://awesomeqa.com/ui/index.php?route=product/product&product_id=44` (`MacBook Air`) and click **Add to Cart**.
2. Navigate to the Shopping Cart page (`route=checkout/cart`).
3. Change the quantity field for `MacBook Air` to `-1` and click the **Update** button.
4. Observe the cart table and validation messages.

#### Actual Result
Entering `-1` as the item quantity silently removes `MacBook Air` from the cart without displaying any input validation error.

#### Expected Result
The system should reject `-1` with a validation error message (or reset the quantity to a valid positive value `>= 1`) while keeping the item in the cart and ensuring totals remain non-negative.

---

### BUG-005 — Shopping Cart: Quantity Update and Item Removal Fail Specification

- **Bug ID:** `BUG-005`
- **Related Test Case:** `TC_04` (`TC_04_UpdateQuantityAndRemoveTest`)
- **Module:** Shopping Cart
- **Layer:** Frontend / Backend
- **Severity:** Critical | **Priority:** High
- **Environment:** `https://awesomeqa.com/ui/index.php?route=checkout/cart` (Product: `MacBook Air`, `product_id=44`)

#### Description
In the Shopping Cart workflow for modifying item quantity and deleting a product (**MacBook Air**, `product_id=44`), updating the quantity to **`3`**, recalculating the cart total, and removing the item to empty the cart does not behave consistently with the functional specification on the live demo store.

**Required Action:**  
Ensure the cart update handler persists the new quantity (`3`), accurately recalculates line-item and grand totals, and that the Remove action deletes the row and renders the empty-cart state reliably.

#### Steps to Reproduce
1. Open `https://awesomeqa.com/ui/index.php?route=product/product&product_id=44` (`MacBook Air`) and click **Add to Cart**.
2. Navigate to the Shopping Cart page (`route=checkout/cart`) and record the initial total.
3. Update the quantity of `MacBook Air` to `3` and click **Update**.
4. Verify the updated quantity and recalculated cart total.
5. Click the **Remove** button for `MacBook Air` and verify the cart becomes empty.

#### Actual Result
The cart quantity update and product removal flow does not reliably reflect the updated quantity/totals and empty-cart state as required by the specification.

#### Expected Result
Updating the quantity to `3` should persist `3` and increase the total accordingly, and clicking **Remove** should delete the item and display the empty cart message.

---

### BUG-006 — Product Listing: Category Menu Product Count (`13`) Mismatches Listed Total (`12`)

- **Bug ID:** `BUG-006`
- **Related Test Case:** `TC_N14` (`TC_N14_CategoryProductCountTest`)
- **Module:** Product Listing
- **Layer:** Backend
- **Severity:** Minor | **Priority:** Low
- **Environment:** `https://awesomeqa.com/ui/index.php?route=product/category&path=20` (`Desktops`)

#### Description
On the **Desktops** category page (`path=20`), the product count badge displayed in the category navigation sidebar reads **`Desktops (13)`**, whereas the actual product listing grid and pagination footer (`Showing 1 to 12 of 12 (1 Pages)`) display only **`12`** products. Automated verification confirmed: `AssertionError: expected [13] but found [12]`.

**Required Action:**  
Align the backend product-count aggregation query used by the category menu/sidebar with the exact filtering criteria (active status, visibility, and direct/sub-category scope) used by the category product listing query.

#### Steps to Reproduce
1. Navigate to the Desktops category page: `https://awesomeqa.com/ui/index.php?route=product/category&path=20`.
2. Check the product count shown next to `Desktops` in the left category sidebar (`#column-left .list-group`).
3. Check the total product count displayed in the listing pagination footer (`Showing 1 to 12 of 12`).

#### Actual Result
The Desktops category menu badge displays `13` products while the category listing page displays only `12` products.

#### Expected Result
The product count shown in the Desktops category menu badge should match the exact total number of products listed on the category page.

---

## 5. Manual / Blocked Case (1 Case)

| TC ID | Module | Test Class | Status | Reason |
| --- | --- | --- | :---: | --- |
| `TC_03` | Checkout | `TC_03_EndToEndCheckoutTest` | BLOCKED | Blocked in the project specification until the checkout payment & shipping flow is clarified on the demo store. |

---

## 6. Framework Enhancements & Stability Fixes Applied

1. **Cross-Browser Support (`DriverFactory.java`):** Implemented multi-browser execution for **Chrome**, **Microsoft Edge**, and **Mozilla Firefox** via `config.properties` or `-Dbrowser=<browser>` (verified **9/9 PASS** on Microsoft Edge).
2. **Wish List Click Stability (`HeaderComponent.java`):** Updated `goToWishlist()` to use `jsClick(wishlistTotal)` to avoid missed clicks during OpenCart's smooth-scroll animation.
3. **Demo-Site Login Rate-Limit Handling (`TC_N21_LoginEmptyFieldsTest.java`):** Updated empty-credential login assertion to accept both OpenCart's standard mismatch warning and its 1-hour repeated-attempts lockout warning.
4. **Automated Defect Coverage (`TC_N14_CategoryProductCountTest.java` & `CategoryPage.java`):** Converted `TC_N14` from a manual stub into a live automated defect test (`BUG-006`) verifying sidebar category count vs. listing total.

---

## 7. Re-Running Tests & Viewing Interactive Reports

```powershell
# Default suite (32 cases: 26 pass, 5 known-bug, 1 blocked)
mvn test

# Smoke suite on Microsoft Edge (Cross-Browser)
mvn test "-Dbrowser=edge" "-DsuiteXmlFile=testng-smoke.xml"

# Full triage suite (executes all 5 BUG-* tests to capture failure screenshots)
mvn test -Pfull

# Open interactive Allure 3 HTML Dashboard
mvn allure:serve
```
