package com.awesomeqa.tests.registration;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.account.RegisterPage;
import com.awesomeqa.pages.common.HeaderComponent;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

@Epic("AwesomeQA eCommerce")
@Feature("Registration")
public class TC_N20_RegisterDuplicateEmailTest extends BaseTest {

    @Test(groups = {"regression"}, description = "TC-N20 - Register with an email that is already registered")
    @Description("Registers a new customer, signs out, then attempts to register again with the same email. "
            + "Verifies that the duplicate account is rejected with the registered-email warning.")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Duplicate email")
    public void verifyDuplicateEmailIsRejected() {
        registerNewUser();
        new HeaderComponent().logout();

        RegisterPage registerPage = new RegisterPage().open();
        registerPage.fill(user);
        registerPage.acceptPrivacy();
        registerPage.submit();

        assertTrue(registerPage.isOnRegisterPage(), "The user should remain on the Register page");
        assertTrue(registerPage.warning().contains("E-Mail Address is already registered"),
                "Expected the duplicate-email warning, but got: " + registerPage.warning());
    }
}
