package com.awesomeqa.pages.account;

import com.awesomeqa.core.BasePage;
import org.openqa.selenium.By;

public class ForgotPasswordPage extends BasePage {

    public ForgotPasswordPage open() {
        navigate("index.php?route=account/forgotten");
        return this;
    }

    public ForgotPasswordPage submit(String emailValue) {
        type(EMAIL_INPUT, emailValue);
        click(CONTINUE_BUTTON);
        wait.until(driver -> !driver.findElements(By.cssSelector(".alert-danger")).isEmpty());
        return this;
    }

    public String warning() {
        return dangerAlert();
    }
}
