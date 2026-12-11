package com.awesomeqa.tests.login;

import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.account.LoginPage;
import com.awesomeqa.pages.common.HeaderComponent;
import org.testng.annotations.Test;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public class TC_N21_LoginEmptyFieldsTest extends BaseTest {

    @Test(groups = {"regression"}, description = "TC_N21 - Login with empty email and password fields")
    public void verifyEmptyCredentialsAreRejected() {
        LoginPage loginPage = new LoginPage().open();
        loginPage.loginExpectingFailure("", "");

        assertTrue(loginPage.isOnLoginPage(), "The user should remain on the Login page");
        String warning = loginPage.warning();
        assertTrue(warning.contains("No match for E-Mail Address and/or Password")
                        || warning.contains("exceeded allowed number of login attempts"),
                "Expected a validation warning, but got: " + warning);
        assertFalse(new HeaderComponent().isLoggedIn(), "No session should be created for empty credentials");
    }
}
