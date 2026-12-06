package com.awesomeqa.tests.registration;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.account.RegisterPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

@Epic("AwesomeQA eCommerce")
@Feature("Registration")
public class TC_N01_RegisterEmptyFieldsTest extends BaseTest {

    @Test(groups = {"regression"}, description = "TC-N01 - Register with all fields empty and privacy policy unchecked")
    @Description("Submits the empty Register form without accepting the Privacy Policy and verifies that "
            + "the account is not created, every required field is flagged and the privacy warning is shown.")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Empty fields / privacy policy validation")
    public void verifyEmptyRegistrationIsRejected() {
        RegisterPage registerPage = new RegisterPage().open();
        registerPage.submit();

        assertTrue(registerPage.isOnRegisterPage(), "The user should remain on the Register page");
        assertTrue(registerPage.warning().contains("You must agree to the Privacy Policy"),
                "Expected the privacy-policy warning, but got: " + registerPage.warning());
        assertTrue(registerPage.validationErrorCount() >= 5,
                "Expected a validation error for each required field, but found "
                        + registerPage.validationErrorCount());
    }
}
