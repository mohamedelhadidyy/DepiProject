package com.awesomeqa.tests.login;

import com.awesomeqa.core.BaseTest;
import com.awesomeqa.data.TestData;
import com.awesomeqa.pages.account.LoginPage;
import com.awesomeqa.pages.common.HeaderComponent;
import org.testng.annotations.Test;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public class TC_N02_LoginUnregisteredEmailTest extends BaseTest {

    @Test(groups = {"regression"}, description = "TC_N02 - Login with an unregistered email and a wrong password")
    public void verifyUnregisteredEmailIsRejected() {
        String unregisteredEmail = TestData.uniqueEmail();

        LoginPage loginPage = new LoginPage().open();
        loginPage.loginExpectingFailure(unregisteredEmail, "WrongPass!1");

        assertTrue(loginPage.isOnLoginPage(), "The user should remain on the Login page");
        assertTrue(loginPage.warning().contains("No match for E-Mail Address and/or Password"),
                "Expected the standard no-match warning, but got: " + loginPage.warning());
        assertFalse(new HeaderComponent().isLoggedIn(), "No session should be created for invalid credentials");
    }
}
