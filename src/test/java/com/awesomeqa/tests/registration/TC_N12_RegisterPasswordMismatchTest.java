package com.awesomeqa.tests.registration;

import com.awesomeqa.core.BaseTest;
import com.awesomeqa.data.TestData;
import com.awesomeqa.pages.account.RegisterPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

public class TC_N12_RegisterPasswordMismatchTest extends BaseTest {

    @Test(groups = {"regression"}, description = "TC_N12 - Register with mismatched Password and Password Confirm")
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
