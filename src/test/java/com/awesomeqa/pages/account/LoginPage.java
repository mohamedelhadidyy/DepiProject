package com.awesomeqa.pages.account;

import com.awesomeqa.core.BasePage;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private final By email = By.id("input-email");
    private final By password = By.id("input-password");
    private final By loginButton = By.cssSelector("input[type='submit'][value='Login']");

    public LoginPage open() {
        navigate("index.php?route=account/login");
        return this;
    }

    public LoginPage loginExpectingFailure(String emailValue, String passwordValue) {
        type(email, emailValue);
        type(password, passwordValue);
        click(loginButton);
        wait.until(driver -> !driver.findElements(By.cssSelector(".alert-danger")).isEmpty()
                || driver.getCurrentUrl().contains("route=account/account"));
        return this;
    }

    public void login(String emailValue, String passwordValue) {
        loginExpectingFailure(emailValue, passwordValue);
        waitForUrlContains("route=account/account");
    }

    public String warning() {
        return dangerAlert();
    }

    public boolean isOnLoginPage() {
        return currentUrl().contains("route=account/login");
    }
}
