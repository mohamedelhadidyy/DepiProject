package com.awesomeqa.pages.account;

import com.awesomeqa.core.BasePage;
import org.openqa.selenium.By;

public class MyAccountPage extends BasePage {

    private final By heading = By.cssSelector("#content h2");

    public boolean isLoaded() {
        return currentUrl().contains("route=account/account");
    }

    public String heading() {
        return text(heading);
    }
}
