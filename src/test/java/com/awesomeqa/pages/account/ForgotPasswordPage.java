package com.awesomeqa.pages.account;

import com.awesomeqa.core.BasePage;
import org.openqa.selenium.By;

public class ForgotPasswordPage extends BasePage {

    private final By email = By.id("input-email");
    private final By submit = By.cssSelector("input[type='submit'][value='Continue']");

    public ForgotPasswordPage open() {
        navigate("index.php?route=account/forgotten");
        return this;
    }

    public ForgotPasswordPage submit(String emailValue) {
        type(email, emailValue);
        click(submit);
        wait.until(driver -> !driver.findElements(By.cssSelector(".alert-danger")).isEmpty());
        return this;
    }

    public String warning() {
        return dangerAlert();
    }
}
