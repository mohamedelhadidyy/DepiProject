package com.awesomeqa.core;

import com.awesomeqa.config.ConfigReader;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeDriverService;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.GeckoDriverService;
import org.openqa.selenium.remote.service.DriverService;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;

public final class DriverFactory {

    private static final String STEALTH_SCRIPT =
            "Object.defineProperty(navigator, 'webdriver', {get: () => undefined});";

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();
    private static final ThreadLocal<DriverService> SERVICE = new ThreadLocal<>();
    private static final ThreadLocal<Path> PROFILE = new ThreadLocal<>();

    private DriverFactory() {
    }

    public static void init() {
        if (DRIVER.get() != null) {
            return;
        }

        String browser = ConfigReader.get("browser", "chrome").toLowerCase(Locale.ROOT);
        boolean headless = Boolean.parseBoolean(ConfigReader.get("headless", "false"));

        switch (browser) {
            case "chrome" -> initChrome(headless);
            case "edge" -> initEdge(headless);
            case "firefox" -> initFirefox(headless);
            default -> throw new IllegalArgumentException(
                    "Unsupported browser: '" + browser + "'. Supported browsers: chrome, edge, firefox");
        }
    }

    private static void initChrome(boolean headless) {
        Path profile = createProfileDirectory("awesomeqa-chrome-");
        ChromeOptions options = buildChromeOptions(headless, profile);

        ChromeDriverService service = ChromeDriverService.createDefaultService();
        ChromeDriver driver = new ChromeDriver(service, options);
        if (!headless) {
            driver.manage().window().maximize();
        }
        driver.executeCdpCommand("Page.addScriptToEvaluateOnNewDocument", Map.of("source", STEALTH_SCRIPT));
        configureTimeouts(driver);

        DRIVER.set(driver);
        SERVICE.set(service);
        PROFILE.set(profile);
    }

    private static ChromeOptions buildChromeOptions(boolean headless, Path profile) {
        ChromeOptions options = new ChromeOptions();
        if (headless) {
            options.addArguments("--headless=new", "--window-size=1440,1000");
        } else {
            options.addArguments("--start-maximized");
        }
        // awesomeqa.com loads many images and third-party resources. Eager loading returns as soon as the
        // DOM is ready so a slow sub-resource cannot stall the whole test.
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        options.addArguments("--disable-gpu");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--incognito");
        // A unique, known profile directory lets teardown identify and kill only this driver's browser
        // processes if quit() ever hangs on a wedged renderer.
        options.addArguments("--user-data-dir=" + profile.toAbsolutePath());

        // awesomeqa.com sits behind a Cloudflare browser check. These standard stealth options stop the
        // check from looping forever when the suite runs in headless Chrome.
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.setExperimentalOption("excludeSwitches", List.of("enable-automation"));
        options.setExperimentalOption("useAutomationExtension", false);
        return options;
    }

    private static void initEdge(boolean headless) {
        Path profile = createProfileDirectory("awesomeqa-edge-");
        EdgeOptions options = buildEdgeOptions(headless, profile);

        EdgeDriverService service = EdgeDriverService.createDefaultService();
        EdgeDriver driver = new EdgeDriver(service, options);
        if (!headless) {
            driver.manage().window().maximize();
        }
        driver.executeCdpCommand("Page.addScriptToEvaluateOnNewDocument", Map.of("source", STEALTH_SCRIPT));
        configureTimeouts(driver);

        DRIVER.set(driver);
        SERVICE.set(service);
        PROFILE.set(profile);
    }

    private static EdgeOptions buildEdgeOptions(boolean headless, Path profile) {
        EdgeOptions options = new EdgeOptions();
        if (headless) {
            options.addArguments("--headless=new", "--window-size=1440,1000");
        } else {
            options.addArguments("--start-maximized");
        }
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        options.addArguments("--disable-gpu");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--inprivate");
        options.addArguments("--user-data-dir=" + profile.toAbsolutePath());

        options.addArguments("--disable-blink-features=AutomationControlled");
        options.setExperimentalOption("excludeSwitches", List.of("enable-automation"));
        options.setExperimentalOption("useAutomationExtension", false);
        return options;
    }

    private static void initFirefox(boolean headless) {
        FirefoxOptions options = buildFirefoxOptions(headless);

        GeckoDriverService service = GeckoDriverService.createDefaultService();
        FirefoxDriver driver = new FirefoxDriver(service, options);
        if (headless) {
            driver.manage().window().setSize(new Dimension(1440, 1000));
        } else {
            driver.manage().window().maximize();
        }
        configureTimeouts(driver);

        DRIVER.set(driver);
        SERVICE.set(service);
    }

    private static FirefoxOptions buildFirefoxOptions(boolean headless) {
        FirefoxOptions options = new FirefoxOptions();
        if (headless) {
            options.addArguments("-headless", "--width=1440", "--height=1000");
        }
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        options.addPreference("dom.webdriver.enabled", false);
        options.addPreference("useAutomationExtension", false);
        return options;
    }

    private static void configureTimeouts(WebDriver driver) {
        // Explicit waits are used throughout; a non-zero implicit wait would stack with them.
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        long timeout = Long.parseLong(ConfigReader.get("timeout", "45"));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(timeout));
    }

    public static WebDriver get() {
        WebDriver driver = DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException("WebDriver has not been initialised for this thread");
        }
        return driver;
    }

    public static void quit() {
        WebDriver driver = DRIVER.get();
        DriverService service = SERVICE.get();
        Path profile = PROFILE.get();

        boolean quitCleanly = false;
        if (driver != null) {
            try {
                // A wedged renderer can make quit() hang. Never let one browser block the rest of the suite.
                CompletableFuture.runAsync(driver::quit).get(15, TimeUnit.SECONDS);
                quitCleanly = true;
            } catch (Exception ignored) {
                // Force-kill this driver's browser processes below.
            }
        }

        if (service != null) {
            try {
                service.stop();
            } catch (Exception ignored) {
                // The service may already be gone.
            }
        }

        if (!quitCleanly && profile != null) {
            killProcessesUsingProfile(profile);
        }

        DRIVER.remove();
        SERVICE.remove();
        PROFILE.remove();

        if (profile != null) {
            deleteQuietly(profile);
        }
    }

    private static Path createProfileDirectory(String prefix) {
        try {
            return Files.createTempDirectory(prefix);
        } catch (IOException exception) {
            throw new IllegalStateException("Could not create a browser profile directory", exception);
        }
    }

    private static void killProcessesUsingProfile(Path profile) {
        String marker = profile.toAbsolutePath().toString().toLowerCase(Locale.ROOT);
        ProcessHandle.allProcesses()
                .filter(handle -> handle.info().commandLine()
                        .map(command -> command.toLowerCase(Locale.ROOT).contains(marker))
                        .orElse(false))
                .forEach(handle -> {
                    handle.descendants().forEach(ProcessHandle::destroyForcibly);
                    handle.destroyForcibly();
                });
    }

    private static void deleteQuietly(Path directory) {
        // Chrome may still hold file handles briefly; leftovers in the temp directory are harmless.
        try (Stream<Path> paths = Files.walk(directory)) {
            paths.sorted(Comparator.reverseOrder()).forEach(path -> {
                try {
                    Files.deleteIfExists(path);
                } catch (IOException ignored) {
                    // Best-effort cleanup only.
                }
            });
        } catch (IOException ignored) {
            // Best-effort cleanup only.
        }
    }
}
