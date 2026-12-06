package com.awesomeqa.pages.account;

import com.awesomeqa.core.BasePage;
import org.openqa.selenium.By;

public class GiftCertificatePage extends BasePage {

    private final By submit = By.cssSelector("input[type='submit'][value='Continue']");

    public GiftCertificatePage open() {
        navigate("index.php?route=account/voucher");
        return this;
    }

    public GiftCertificatePage submitEmpty() {
        click(submit);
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
}
