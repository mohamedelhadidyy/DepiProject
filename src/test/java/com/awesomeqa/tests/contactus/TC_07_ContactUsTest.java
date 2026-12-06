package com.awesomeqa.tests.contactus;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.information.ContactUsPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

@Epic("AwesomeQA eCommerce")
@Feature("Contact Us")
public class TC_07_ContactUsTest extends BaseTest {

    @Test(groups = {"regression"}, description = "TC_07 - Submit a customer inquiry via the Contact Us form")
    @Description("Submits a valid enquiry and verifies the confirmation message, then reopens the form and "
            + "submits an invalid e-mail with a very short enquiry and verifies that validation errors are "
            + "shown and the enquiry is not sent.")
    @Severity(SeverityLevel.NORMAL)
    @Story("Submit enquiry form")
    public void verifyContactUsForm() {
        ContactUsPage page = new ContactUsPage().open();
        page.submit("QA Tester", "qa.tester@example.com",
                "This is a valid enquiry that is comfortably longer than ten characters.");
        String confirmation = page.waitForSuccess();
        assertTrue(confirmation.contains("successfully sent to the store owner"),
                "Expected the enquiry confirmation, but got: " + confirmation);

        page = new ContactUsPage().open();
        page.submit("QA", "not-an-email", "short");

        assertEquals(page.validationErrorCount(), 3,
                "Expected validation errors for the name, e-mail and enquiry fields");
        assertTrue(page.contentText().contains("E-Mail Address does not appear to be valid"),
                "Expected the invalid e-mail error, but got: " + page.contentText());
        assertTrue(page.currentUrl().contains("information/contact"),
                "The user should remain on the Contact Us page after invalid input");
        assertFalse(page.currentUrl().contains("information/contact/success"),
                "An invalid enquiry must not reach the success page");
    }
}
