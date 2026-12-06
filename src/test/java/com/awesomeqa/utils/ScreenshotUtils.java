package com.awesomeqa.utils;

import com.awesomeqa.core.DriverFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public final class ScreenshotUtils {

    private ScreenshotUtils() {
    }

    public static byte[] capture() {
        return ((TakesScreenshot) DriverFactory.get()).getScreenshotAs(OutputType.BYTES);
    }
}
