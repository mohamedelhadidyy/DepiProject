package com.awesomeqa.tests.registration;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import com.awesomeqa.core.BaseTest;
import com.awesomeqa.data.TestData;
import com.awesomeqa.pages.account.RegisterPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

@Epic("AwesomeQA eCommerce")
@Feature("Registration")
public class TC_N12_RegisterPasswordMismatchTest extends BaseTest {

    @Test(groups = {"regression"}, description = "TC-N12 - Register with mismatched Password and Password Confirm")
    @Description("Fills the Register form with valid data but supplies a different confirmation password. "
            + "Verifies that the account is not created and the confirmation-mismatch error is displayed.")
    @Severity(SeverityLevel.NORMAL)
    @Story("Password confirmation mismatch")
    public void verifyPasswordConfirmationMismatch() {
        TestData.User candidate = TestData.newUser();

        RegisterPage registerPage = new RegisterPage().open();
        registerPage.fill(candidate);
        registerPage.setPasswordConfirm("Different@123");
        registerPage.acceptPrivacy();
        registerPage.submit();

        assertTrue(registerPage.isOnRegisterPage(), "The user should remain on the Register page");
        assertTrue(registerPage.contentText().contains("Password confirmation does not match password"),
                "Expected the password confirmation mismatch error");
        assertTrue(registerPage.validationErrorCount() >= 1, "The confirmation field should be flagged");
    }
}
