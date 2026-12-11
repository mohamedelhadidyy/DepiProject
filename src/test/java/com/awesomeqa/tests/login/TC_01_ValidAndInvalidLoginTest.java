package com.awesomeqa.tests.login;

import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.account.AccountPage;
import com.awesomeqa.pages.account.LoginPage;
import com.awesomeqa.pages.common.HeaderComponent;
import org.testng.annotations.Test;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public class TC_01_ValidAndInvalidLoginTest extends BaseTest {

    @Test(groups = {"smoke"}, description = "TC_01 - Verify user sign-in with valid and invalid credentials")
    public void verifyValidAndInvalidLogin() {
        registerNewUser();

        HeaderComponent header = new HeaderComponent();
        header.logout();

        LoginPage loginPage = new LoginPage().open();
        loginPage.login(user.getEmail(), user.getPassword());

        assertTrue(new AccountPage().isLoaded(), "Valid login should land on the My Account page");
        assertTrue(header.isLoggedIn(), "Logout link should be available after a successful login");

        header.logout();
        loginPage = new LoginPage().open();
        loginPage.loginExpectingFailure(user.getEmail(), "WrongPass!1");

        assertTrue(loginPage.isOnLoginPage(), "Invalid login should stay on the Login page");
        assertTrue(loginPage.warning().contains("No match for E-Mail Address and/or Password"),
                "Expected the standard no-match warning, but got: " + loginPage.warning());
        assertFalse(header.isLoggedIn(), "Invalid login must not create a session");
    }
}
