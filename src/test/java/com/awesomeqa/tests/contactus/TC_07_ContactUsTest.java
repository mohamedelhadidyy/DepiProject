package com.awesomeqa.tests.contactus;

import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.information.ContactUsPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public class TC_07_ContactUsTest extends BaseTest {

    @Test(groups = {"regression"}, description = "TC_07 - Submit a customer inquiry via the Contact Us form")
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
