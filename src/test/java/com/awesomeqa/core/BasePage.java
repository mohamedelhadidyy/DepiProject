package com.awesomeqa.core;

import com.awesomeqa.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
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

    protected static final By EMAIL_INPUT = By.id("input-email");
    protected static final By CONTINUE_BUTTON = By.cssSelector("input[type='submit'][value='Continue']");

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage() {
        driver = BaseTest.getDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(
                Long.parseLong(ConfigReader.get("timeout", "20"))));
    }

    protected void navigate(String route) {
        navigateAbsolute(ConfigReader.get("baseUrl") + route);
    }

    protected void navigateAbsolute(String url) {
        // retry once because the site sometimes shows a Cloudflare check instead of the page
        for (int attempt = 1; attempt <= 2; attempt++) {
            try {
                driver.get(url);
                wait.until(ExpectedConditions.presenceOfElementLocated(By.id("content")));
                return;
            } catch (TimeoutException exception) {
                if (attempt == 2) {
                    throw exception;
                }
            }
        }
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void type(By locator, String value) {
        WebElement element = visible(locator);
        element.clear();
        element.sendKeys(value);
    }

    protected String text(By locator) {
        return visible(locator).getText().trim();
    }

    protected List<WebElement> findAll(By locator) {
        return driver.findElements(locator);
    }

    protected Object executeScript(String script, Object... arguments) {
        return ((JavascriptExecutor) driver).executeScript(script, arguments);
    }

    protected void jsClick(By locator) {
        executeScript("arguments[0].click();", visible(locator));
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

    public String contentText() {
        return text(By.id("content"));
    }

    public String currentUrl() {
        return driver.getCurrentUrl() == null ? "" : driver.getCurrentUrl();
    }

    protected boolean currentUrlContains(String fragment) {
        return currentUrl().contains(fragment);
    }

    public String successAlert() {
        List<WebElement> alerts = findAll(By.cssSelector(".alert-success"));
        return alerts.isEmpty() ? "" : alerts.get(0).getText().trim();
    }

    public String dangerAlert() {
        List<WebElement> alerts = findAll(By.cssSelector(".alert-danger"));
        return alerts.isEmpty() ? "" : alerts.get(0).getText().trim();
    }

    public int errorCount() {
        return findAll(By.cssSelector(".text-danger")).size();
    }

    public static double parseMoney(String text) {
        Matcher matcher = MONEY.matcher(text == null ? "" : text);
        if (!matcher.find()) {
            return 0.0d;
        }
        return Double.parseDouble(matcher.group(1).replace(",", ""));
    }
}
