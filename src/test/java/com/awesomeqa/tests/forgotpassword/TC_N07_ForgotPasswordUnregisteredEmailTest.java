package com.awesomeqa.tests.forgotpassword;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import com.awesomeqa.core.BaseTest;
import com.awesomeqa.data.TestData;
import com.awesomeqa.pages.account.ForgotPasswordPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

@Epic("AwesomeQA eCommerce")
@Feature("Forgot Password")
public class TC_N07_ForgotPasswordUnregisteredEmailTest extends BaseTest {

    @Test(groups = {"regression"}, description = "TC-N07 - Forgotten Password request with an unregistered email")
    @Description("Requests a password reset for an email that is not registered and verifies that no reset "
            + "is sent and the not-found warning is displayed.")
    @Severity(SeverityLevel.NORMAL)
    @Story("Reset request with unregistered email")
    public void verifyUnregisteredResetRequestIsRejected() {
        String unregisteredEmail = TestData.uniqueEmail();

        ForgotPasswordPage page = new ForgotPasswordPage().open();
        page.submit(unregisteredEmail);

        assertTrue(page.currentUrl().contains("route=account/forgotten"),
                "The user should remain on the Forgotten Password page");
        assertTrue(page.warning().contains("E-Mail Address was not found in our records"),
                "Expected the email-not-found warning, but got: " + page.warning());
    }
}
