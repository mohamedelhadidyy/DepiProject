package com.awesomeqa.pages.information;

import com.awesomeqa.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;

public class ContactUsPage extends BasePage {

    private final By name = By.id("input-name");
    private final By email = By.id("input-email");
    private final By enquiry = By.id("input-enquiry");
    private final By submit = By.cssSelector("input[type='submit'][value='Submit']");

    public ContactUsPage open() {
        navigate("index.php?route=information/contact");
        return this;
    }

    public ContactUsPage submit(String nameValue, String emailValue, String enquiryValue) {
        type(name, nameValue);
        type(email, emailValue);
        type(enquiry, enquiryValue);
        click(submit);
        wait.until(driver -> driver.getCurrentUrl().contains("information/contact/success")
                || !driver.findElements(By.cssSelector(".text-danger")).isEmpty()
                || !driver.findElements(By.cssSelector(".alert-danger")).isEmpty());
        return this;
    }

    public String waitForSuccess() {
        wait.until(driver -> {
            try {
                return driver.getCurrentUrl().contains("information/contact/success")
                        || driver.findElement(By.id("content")).getText()
                        .contains("successfully sent to the store owner");
            } catch (NoSuchElementException | StaleElementReferenceException exception) {
                return false;
            }
        });
        return contentText();
    }

    public String warning() {
        return dangerAlert();
    }

    public int validationErrorCount() {
        return errorCount();
    }
}
