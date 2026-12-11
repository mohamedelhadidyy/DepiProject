package com.awesomeqa.tests.registration;

import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.account.RegisterPage;
import com.awesomeqa.pages.common.HeaderComponent;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

public class TC_N20_RegisterDuplicateEmailTest extends BaseTest {

    @Test(groups = {"regression"}, description = "TC_N20 - Register with an email that is already registered")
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
