package com.awesomeqa.pages.account;

import com.awesomeqa.core.BasePage;
import com.awesomeqa.data.TestData;
import org.openqa.selenium.By;

public class RegisterPage extends BasePage {

    private final By firstName = By.id("input-firstname");
    private final By lastName = By.id("input-lastname");
    private final By email = By.id("input-email");
    private final By telephone = By.id("input-telephone");
    private final By password = By.id("input-password");
    private final By confirm = By.id("input-confirm");
    private final By agree = By.name("agree");
    private final By submit = By.cssSelector("input[type='submit'][value='Continue']");
    private final By heading = By.cssSelector("#content h1");

    public RegisterPage open() {
        navigate("index.php?route=account/register");
        return this;
    }

    public RegisterPage fill(TestData.User user) {
        type(firstName, user.firstName());
        type(lastName, user.lastName());
        type(email, user.email());
        type(telephone, user.telephone());
        type(password, user.password());
        type(confirm, user.password());
        return this;
    }

    public RegisterPage setPasswordConfirm(String value) {
        type(confirm, value);
        return this;
    }

    public RegisterPage acceptPrivacy() {
        if (!visible(agree).isSelected()) {
            click(agree);
        }
        return this;
    }

    public RegisterPage submit() {
        click(submit);
        wait.until(driver -> driver.getCurrentUrl().contains("route=account/success")
                || !driver.findElements(By.cssSelector(".alert-danger")).isEmpty()
                || !driver.findElements(By.cssSelector(".text-danger")).isEmpty());
        return this;
    }

    public void register(TestData.User user) {
        fill(user);
        acceptPrivacy();
        submit();
        waitForUrlContains("route=account/success");
    }

    public String heading() {
        return text(heading);
    }

    public String warning() {
        return dangerAlert();
    }

    public int validationErrorCount() {
        return errorCount();
    }

    public boolean isOnRegisterPage() {
        return currentUrl().contains("route=account/register");
    }
}
