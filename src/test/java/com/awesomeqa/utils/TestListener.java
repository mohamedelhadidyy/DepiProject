package com.awesomeqa.utils;

import com.awesomeqa.core.DriverFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    private static final Logger LOGGER = LogManager.getLogger(TestListener.class);

    @Override
    public void onTestStart(ITestResult result) {
        LOGGER.info("STARTED: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        LOGGER.info("PASSED: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        LOGGER.error("FAILED: {} -> {}", result.getMethod().getMethodName(),
                result.getThrowable() == null ? "unknown" : result.getThrowable().getMessage());
        logPageState();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        LOGGER.warn("SKIPPED: {} -> {}", result.getMethod().getMethodName(),
                result.getThrowable() == null ? "no reason supplied" : result.getThrowable().getMessage());
    }

    private void logPageState() {
        try {
            WebDriver driver = DriverFactory.get();
            Object readyState = ((JavascriptExecutor) driver).executeScript("return document.readyState");
            LOGGER.error("  url={} title={} readyState={} headingCount={} contentCount={} bodyLength={}",
                    driver.getCurrentUrl(),
                    driver.getTitle(),
                    readyState,
                    driver.findElements(By.cssSelector("#content h1, #content h2")).size(),
                    driver.findElements(By.id("content")).size(),
                    driver.findElement(By.tagName("body")).getText().length());
        } catch (Exception ignored) {
            // The driver may already be gone; the original failure is more important.
        }
    }
}
