package com.awesomeqa.tests.login;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.account.LoginPage;
import com.awesomeqa.pages.common.HeaderComponent;
import org.testng.annotations.Test;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

@Epic("AwesomeQA eCommerce")
@Feature("Login")
public class TC_N21_LoginEmptyFieldsTest extends BaseTest {

    @Test(groups = {"regression"}, description = "TC-N21 - Login with empty email and password fields")
    @Description("Submits the Login form with both fields empty and verifies that login is rejected "
            + "with a validation/warning message and no session is created.")
    @Severity(SeverityLevel.NORMAL)
    @Story("Empty fields validation")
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
