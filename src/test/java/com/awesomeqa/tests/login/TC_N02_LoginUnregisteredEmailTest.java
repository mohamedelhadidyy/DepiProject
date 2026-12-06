package com.awesomeqa.tests.login;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import com.awesomeqa.core.BaseTest;
import com.awesomeqa.data.TestData;
import com.awesomeqa.pages.account.LoginPage;
import com.awesomeqa.pages.common.HeaderComponent;
import org.testng.annotations.Test;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

@Epic("AwesomeQA eCommerce")
@Feature("Login")
public class TC_N02_LoginUnregisteredEmailTest extends BaseTest {

    @Test(groups = {"regression"}, description = "TC-N02 - Login with an unregistered email and a wrong password")
    @Description("Verifies that an unregistered email address combined with a wrong password is rejected "
            + "and that no authenticated session is created.")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Invalid credentials")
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
