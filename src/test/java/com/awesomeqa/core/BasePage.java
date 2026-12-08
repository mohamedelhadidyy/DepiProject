package com.awesomeqa.core;

import com.awesomeqa.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public abstract class BasePage {

    private static final Pattern MONEY = Pattern.compile("([0-9][0-9,]*\\.[0-9]{2})");

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage() {
        this.driver = DriverFactory.get();
        long timeout = Long.parseLong(ConfigReader.get("timeout", "20"));
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
    }

    protected void navigate(String route) {
        navigateAbsolute(ConfigReader.get("baseUrl") + route);
    }

    /**
     * Navigates to an absolute URL, retrying once because awesomeqa.com occasionally serves a Cloudflare
     * challenge instead of the requested page.
     */
    protected void navigateAbsolute(String url) {
        TimeoutException lastFailure = null;

        for (int attempt = 1; attempt <= 2; attempt++) {
            try {
                driver.get(url);
                // The real page always contains #content; the Cloudflare interstitial does not. Waiting for
                // it gives the challenge time to resolve before the page object starts looking for fields.
                wait.until(ExpectedConditions.presenceOfElementLocated(By.id("content")));
                waitForBrowserCheck();
                return;
            } catch (TimeoutException exception) {
                lastFailure = exception;
                try {
                    driver.navigate().refresh();
                } catch (Exception ignored) {
                    // Retry with a fresh request below.
                }
            }
        }

        throw lastFailure;
    }

    /**
     * awesomeqa.com occasionally serves a Cloudflare "Checking your browser" interstitial before the real
     * page. Wait for it to disappear so that element waits do not race the challenge.
     */
    private void waitForBrowserCheck() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(15)).until(driver -> {
                try {
                    String title = driver.getTitle();
                    if (title == null || title.contains("Just a moment") || title.contains("Attention Required")) {
                        return false;
                    }
                    String body = driver.findElement(By.tagName("body")).getText();
                    return !body.contains("Checking your browser");
                } catch (NoSuchElementException | StaleElementReferenceException exception) {
                    return false;
                }
            });
        } catch (TimeoutException ignored) {
            // Continue so that the real assertion reports the actual page state.
        }
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement present(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    protected WebElement clickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void click(By locator) {
        clickable(locator).click();
    }

    protected void type(By locator, String value) {
        WebElement element = visible(locator);
        element.clear();
        element.sendKeys(value);
    }

    protected String text(By locator) {
        return visible(locator).getText().trim();
    }

    protected String value(By locator) {
        return visible(locator).getAttribute("value");
    }

    protected boolean isVisible(By locator) {
        try {
            return visible(locator).isDisplayed();
        } catch (TimeoutException | NoSuchElementException exception) {
            return false;
        }
    }

    protected List<WebElement> all(By locator) {
        return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
    }

    /**
     * Finds all current matches without waiting. Useful when an empty result is a valid outcome.
     */
    protected List<WebElement> findAll(By locator) {
        return driver.findElements(locator);
    }

    protected Object executeScript(String script, Object... arguments) {
        return ((JavascriptExecutor) driver).executeScript(script, arguments);
    }

    protected void jsClick(By locator) {
        executeScript("arguments[0].click();", visible(locator));
    }

    protected void scrollTo(By locator) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", visible(locator));
    }

    protected void selectByText(By locator, String visibleText) {
        new Select(visible(locator)).selectByVisibleText(visibleText);
    }

    protected void waitForUrlContains(String fragment) {
        wait.until(ExpectedConditions.urlContains(fragment));
    }

    protected void waitForText(By locator, String fragment) {
        wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, fragment));
    }

    protected void waitForTextToAppear(By locator, String fragment) {
        wait.until(driver -> {
            try {
                return driver.findElement(locator).getText().contains(fragment);
            } catch (NoSuchElementException | StaleElementReferenceException exception) {
                return false;
            }
        });
    }

    /**
     * Returns the trimmed text of the first match, or an empty string when the element is absent.
     */
    public String optionalText(By locator) {
        List<WebElement> elements = driver.findElements(locator);
        return elements.isEmpty() ? "" : elements.getFirst().getText().trim();
    }

    public String successAlert() {
        return optionalText(By.cssSelector(".alert-success"));
    }

    public String dangerAlert() {
        return optionalText(By.cssSelector(".alert-danger"));
    }

    public int errorCount() {
        return driver.findElements(By.cssSelector(".text-danger")).size();
    }

    public String contentText() {
        return text(By.id("content"));
    }

    /**
     * Selenium declares {@link WebDriver#getCurrentUrl()} as nullable; expose an empty string instead so
     * callers can safely use string methods.
     */
    public String currentUrl() {
        String url = driver.getCurrentUrl();
        return url == null ? "" : url;
    }

    protected boolean currentUrlContains(String fragment) {
        return currentUrl().contains(fragment);
    }

    /**
     * Parses the first monetary amount (for example "$1,202.00" or "€1.00") from the supplied text.
     */
    public static double parseMoney(String text) {
        Matcher matcher = MONEY.matcher(text == null ? "" : text);
        if (!matcher.find()) {
            return 0.0d;
        }
        return Double.parseDouble(matcher.group(1).replace(",", ""));
    }
}
