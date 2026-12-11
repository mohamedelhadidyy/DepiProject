package com.awesomeqa.pages.account;

import com.awesomeqa.core.BasePage;
import org.openqa.selenium.By;

public class AccountPage extends BasePage {

    public AccountPage openForgotPassword() {
        navigate("index.php?route=account/forgotten");
        return this;
    }

    public AccountPage submitForgotPassword(String emailValue) {
        type(EMAIL_INPUT, emailValue);
        click(CONTINUE_BUTTON);
        wait.until(driver -> !driver.findElements(By.cssSelector(".alert-danger")).isEmpty());
        return this;
    }

    public AccountPage openGiftCertificate() {
        navigate("index.php?route=account/voucher");
        return this;
    }

    public AccountPage submitEmptyGiftCertificate() {
        click(CONTINUE_BUTTON);
        wait.until(driver -> !driver.findElements(By.cssSelector(".alert-danger")).isEmpty()
                || !driver.findElements(By.cssSelector(".text-danger")).isEmpty());
        return this;
    }

    public String warning() {
        return dangerAlert();
    }

    public int validationErrorCount() {
        return errorCount();
    }

    public boolean isLoaded() {
        return currentUrlContains("route=account/account");
    }
}
