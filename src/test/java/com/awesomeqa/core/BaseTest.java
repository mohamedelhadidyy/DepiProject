package com.awesomeqa.core;

import io.qameta.allure.Allure;
import io.qameta.allure.AttachmentOptions;
import com.awesomeqa.data.TestData;
import com.awesomeqa.pages.account.LoginPage;
import com.awesomeqa.pages.account.RegisterPage;
import com.awesomeqa.utils.ScreenshotUtils;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.ByteArrayInputStream;

public abstract class BaseTest {

    protected TestData.User user;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverFactory.init();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            try {
                Allure.attachment("Screenshot on failure", "image/png",
                        new ByteArrayInputStream(ScreenshotUtils.capture()),
                        AttachmentOptions.withFileExtension("png"));
            } catch (Exception ignored) {
                // Driver may already be gone; the original failure is more important.
            }
        }
        DriverFactory.quit();
    }

    protected void registerNewUser() {
        user = TestData.newUser();
        new RegisterPage().open().register(user);
    }

    protected void loginAsRegisteredUser() {
        if (user == null) {
            registerNewUser();
            return;
        }
        new LoginPage().open().login(user.email(), user.password());
    }
}
