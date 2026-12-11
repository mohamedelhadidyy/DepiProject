package com.awesomeqa.pages.catalog;

import com.awesomeqa.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CategoryPage extends BasePage {

    private static final Pattern SHOWING_TOTAL = Pattern.compile("of\\s+([0-9,]+)");
    private static final Pattern PARENTHETICAL_COUNT = Pattern.compile("\\((\\d+)\\)");

    // this theme renders category titles as h2, other pages use h1
    private final By heading = By.cssSelector("#content h1, #content h2");
    private final By breadcrumb = By.cssSelector(".breadcrumb li");
    private final By productCards = By.cssSelector(".product-thumb");
    private final By productNames = By.cssSelector(".product-thumb .caption h4 a");
    private final By subCategoryLinks = By.cssSelector("#content .row .col-sm-3 ul li a");
    private final By prices = By.cssSelector(".product-thumb .price");
    private final By sort = By.id("input-sort");
    private final By limit = By.id("input-limit");
    private final By successBanner = By.cssSelector(".alert-success");

    public CategoryPage open(String path) {
        navigate("index.php?route=product/category&path=" + path);
        return this;
    }

    public String heading() {
        return text(heading);
    }

    public List<String> breadcrumbTexts() {
        List<String> values = new ArrayList<>();
        for (WebElement element : findAll(breadcrumb)) {
            String value = element.getText().trim();
            if (!value.isEmpty()) {
                values.add(value);
            }
        }
        return values;
    }

    public List<String> productNames() {
        List<String> names = new ArrayList<>();
        for (WebElement element : findAll(productNames)) {
            String name = element.getText().trim();
            if (!name.isEmpty()) {
                names.add(name);
            }
        }
        return names;
    }

    public int productCount() {
        return findAll(productCards).size();
    }

    public boolean hasProducts() {
        return productCount() > 0;
    }

    public boolean isEmpty() {
        return contentText().contains("There are no products to list in this category.");
    }

    public boolean hasSubCategories() {
        // parent categories such as Components only list their sub-categories
        for (WebElement link : findAll(subCategoryLinks)) {
            if (link.isDisplayed()) {
                return true;
            }
        }
        return false;
    }

    public List<Double> priceValues() {
        List<Double> values = new ArrayList<>();
        for (WebElement element : findAll(prices)) {
            values.add(parseMoney(element.getText().trim()));
        }
        return values;
    }

    private String showingText() {
        for (WebElement element : findAll(By.cssSelector("#content .text-right"))) {
            String value = element.getText().trim();
            if (value.startsWith("Showing")) {
                return value;
            }
        }
        return "";
    }

    public int showingTotal() {
        Matcher matcher = SHOWING_TOTAL.matcher(showingText());
        if (!matcher.find()) {
            return 0;
        }
        return Integer.parseInt(matcher.group(1).replace(",", ""));
    }

    public int sidebarCategoryCount(String categoryName) {
        String label = "";
        for (WebElement link : findAll(By.cssSelector("#column-left .list-group a"))) {
            String value = link.getText().trim();
            if (value.startsWith(categoryName)) {
                label = value;
                break;
            }
        }
        if (label.isEmpty()) {
            throw new IllegalStateException("Category '" + categoryName + "' was not found in the left sidebar");
        }
        Matcher matcher = PARENTHETICAL_COUNT.matcher(label);
        if (!matcher.find()) {
            throw new IllegalStateException("No product count found in sidebar label: " + label);
        }
        return Integer.parseInt(matcher.group(1));
    }

    public CategoryPage sortBy(String visibleText) {
        selectAndNavigate(sort, visibleText);
        return this;
    }

    public CategoryPage showPerPage(String value) {
        selectAndNavigate(limit, value);
        return this;
    }

    private void selectAndNavigate(By locator, String visibleText) {
        WebElement select = visible(locator);
        String optionUrl = (String) executeScript(
                "const select = arguments[0];"
                        + "const wanted = arguments[1].trim();"
                        + "const option = Array.from(select.options).find(o => o.text.trim() === wanted);"
                        + "return option ? option.value : null;",
                select, visibleText);

        if (optionUrl == null || optionUrl.isBlank()) {
            throw new IllegalArgumentException(
                    "No option '" + visibleText + "' is available in the dropdown " + locator);
        }

        navigateAbsolute(optionUrl);
    }

    private By card(String productName) {
        return By.xpath("//div[contains(@class,'product-thumb')][.//h4/a[normalize-space()='" + productName + "']]");
    }

    private void waitForSuccessBanner(String productName) {
        wait.until(driver -> {
            try {
                return driver.findElement(successBanner).getText().contains(productName);
            } catch (NoSuchElementException | StaleElementReferenceException exception) {
                return false;
            }
        });
    }

    public CategoryPage addToCart(String productName) {
        return clickCardButton(productName, "button[onclick*='cart.add']");
    }

    public CategoryPage addToWishlist(String productName) {
        return clickCardButton(productName, "button[onclick*='wishlist.add']");
    }

    public CategoryPage addToCompare(String productName) {
        return clickCardButton(productName, "button[onclick*='compare.add']");
    }

    private CategoryPage clickCardButton(String productName, String selector) {
        executeScript("arguments[0].click();",
                visible(card(productName)).findElement(By.cssSelector(selector)));
        waitForSuccessBanner(productName);
        return this;
    }

    public ProductPage openProduct(String productName) {
        visible(card(productName)).findElement(By.cssSelector("h4 a")).click();
        return new ProductPage();
    }

    public String cardPrice(String productName) {
        return visible(card(productName)).findElement(By.cssSelector(".price")).getText().trim();
    }
}
