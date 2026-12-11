package com.awesomeqa.core;

import com.awesomeqa.config.ConfigReader;
import com.awesomeqa.data.TestData;
import com.awesomeqa.pages.account.RegisterPage;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.ITestResult;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.util.Map;

public abstract class BaseTest {

    private static final String STEALTH_SCRIPT =
            "Object.defineProperty(navigator, 'webdriver', {get: () => undefined});";

    protected static WebDriver driver;
    protected TestData.User user;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        driver = createDriver();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            takeScreenshot(result.getName());
        }
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    private WebDriver createDriver() {
        String browser = ConfigReader.get("browser", "chrome");
        boolean headless = Boolean.parseBoolean(ConfigReader.get("headless", "false"));
        WebDriver driver;

        if (browser.equalsIgnoreCase("edge")) {
            EdgeOptions options = new EdgeOptions();
            if (headless) {
                options.addArguments("--headless=new");
            }
            options.setPageLoadStrategy(PageLoadStrategy.EAGER);
            options.addArguments("--disable-blink-features=AutomationControlled");
            driver = new EdgeDriver(options);
        } else if (browser.equalsIgnoreCase("firefox")) {
            FirefoxOptions options = new FirefoxOptions();
            if (headless) {
                options.addArguments("-headless");
            }
            options.setPageLoadStrategy(PageLoadStrategy.EAGER);
            options.addPreference("dom.webdriver.enabled", false);
            driver = new FirefoxDriver(options);
        } else {
            ChromeOptions options = new ChromeOptions();
            if (headless) {
                options.addArguments("--headless=new");
            }
            options.setPageLoadStrategy(PageLoadStrategy.EAGER);
            options.addArguments("--disable-blink-features=AutomationControlled");
            ChromeDriver chrome = new ChromeDriver(options);
            // hide navigator.webdriver so the site's bot check does not block the pages
            chrome.executeCdpCommand("Page.addScriptToEvaluateOnNewDocument", Map.of("source", STEALTH_SCRIPT));
            driver = chrome;
        }

        driver.manage().window().maximize();
        if (headless) {
            // headless Chrome starts at 800x600, where the theme hides some header text
            driver.manage().window().setSize(new Dimension(1920, 1080));
        }
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(
                Long.parseLong(ConfigReader.get("timeout", "45"))));
        return driver;
    }

    private void takeScreenshot(String testName) {
        try {
            File folder = new File("screenshots");
            folder.mkdirs();
            File image = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(image.toPath(), new File(folder, testName + ".png").toPath(),
                    StandardCopyOption.REPLACE_EXISTING);
        } catch (Exception ignored) {
            // the original failure is more important than the screenshot
        }
    }

    protected void registerNewUser() {
        user = TestData.newUser();
        new RegisterPage().open().register(user);
    }

    protected void skipKnownDefect(String bugId) {
        // known-defect tests only execute when the suite passes -DrunKnownDefects=true
        if (!Boolean.parseBoolean(System.getProperty("runKnownDefects", "false"))) {
            throw new SkipException("Known defect " + bugId);
        }
    }

    public static WebDriver getDriver() {
        return driver;
    }
}
