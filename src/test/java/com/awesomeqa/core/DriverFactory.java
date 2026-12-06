package com.awesomeqa.core;

import com.awesomeqa.config.ConfigReader;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;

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

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();
    private static final ThreadLocal<ChromeDriverService> SERVICE = new ThreadLocal<>();
    private static final ThreadLocal<Path> PROFILE = new ThreadLocal<>();

    private DriverFactory() {
    }

    public static void init() {
        if (DRIVER.get() != null) {
            return;
        }

        Path profile = createProfileDirectory();

        ChromeOptions options = new ChromeOptions();
        if (Boolean.parseBoolean(ConfigReader.get("headless", "true"))) {
            options.addArguments("--headless=new");
        }
        // awesomeqa.com loads many images and third-party resources. Eager loading returns as soon as the
        // DOM is ready so a slow sub-resource cannot stall the whole test.
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        options.addArguments("--window-size=1440,1000");
        options.addArguments("--disable-gpu");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--incognito");
        // A unique, known profile directory lets teardown identify and kill only this driver's Chrome
        // processes if quit() ever hangs on a wedged renderer.
        options.addArguments("--user-data-dir=" + profile.toAbsolutePath());

        // awesomeqa.com sits behind a Cloudflare browser check. These standard stealth options stop the
        // check from looping forever when the suite runs in headless Chrome.
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.setExperimentalOption("excludeSwitches", List.of("enable-automation"));
        options.setExperimentalOption("useAutomationExtension", false);

        ChromeDriverService service = ChromeDriverService.createDefaultService();
        ChromeDriver driver = new ChromeDriver(service, options);
        driver.executeCdpCommand("Page.addScriptToEvaluateOnNewDocument",
                Map.of("source", "Object.defineProperty(navigator, 'webdriver', {get: () => undefined});"));
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(45));
        DRIVER.set(driver);
        SERVICE.set(service);
        PROFILE.set(profile);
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
        ChromeDriverService service = SERVICE.get();
        Path profile = PROFILE.get();

        boolean quitCleanly = false;
        if (driver != null) {
            try {
                // A wedged renderer can make quit() hang. Never let one browser block the rest of the suite.
                CompletableFuture.runAsync(driver::quit).get(15, TimeUnit.SECONDS);
                quitCleanly = true;
            } catch (Exception ignored) {
                // Force-kill this driver's Chrome processes below.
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

    private static Path createProfileDirectory() {
        try {
            return Files.createTempDirectory("awesomeqa-chrome-");
        } catch (IOException exception) {
            throw new IllegalStateException("Could not create a Chrome profile directory", exception);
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
