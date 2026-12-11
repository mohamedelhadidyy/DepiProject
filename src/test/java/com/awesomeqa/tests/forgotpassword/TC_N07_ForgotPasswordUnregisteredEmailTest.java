package com.awesomeqa.tests.forgotpassword;

import com.awesomeqa.core.BaseTest;
import com.awesomeqa.data.TestData;
import com.awesomeqa.pages.account.AccountPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

public class TC_N07_ForgotPasswordUnregisteredEmailTest extends BaseTest {

    @Test(groups = {"regression"}, description = "TC_N07 - Forgotten Password request with an unregistered email")
    public void verifyUnregisteredResetRequestIsRejected() {
        String unregisteredEmail = TestData.uniqueEmail();

        AccountPage page = new AccountPage().openForgotPassword();
        page.submitForgotPassword(unregisteredEmail);

        assertTrue(page.currentUrl().contains("route=account/forgotten"),
                "The user should remain on the Forgotten Password page");
        assertTrue(page.warning().contains("E-Mail Address was not found in our records"),
                "Expected the email-not-found warning, but got: " + page.warning());
    }
}
