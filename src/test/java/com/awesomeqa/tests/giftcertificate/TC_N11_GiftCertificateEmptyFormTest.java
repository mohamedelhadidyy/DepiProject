package com.awesomeqa.tests.giftcertificate;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.account.GiftCertificatePage;
import com.awesomeqa.pages.cart.CartPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

@Epic("AwesomeQA eCommerce")
@Feature("Gift Certificate")
public class TC_N11_GiftCertificateEmptyFormTest extends BaseTest {

    @Test(groups = {"regression"}, description = "TC-N11 - Submit the empty Gift Certificate form without agreement")
    @Description("Submits the Gift Certificate form with every field empty and the non-refundable agreement "
            + "unchecked. Verifies that the certificate is not added to the cart, that every required field is "
            + "flagged and that the non-refundable warning is displayed.")
    @Severity(SeverityLevel.NORMAL)
    @Story("Form validation")
    public void verifyEmptyGiftCertificateForm() {
        GiftCertificatePage page = new GiftCertificatePage().open();
        page.submitEmpty();

        assertTrue(page.warning().contains("non-refundable"),
                "Expected the non-refundable agreement warning, but got: " + page.warning());
        assertTrue(page.validationErrorCount() >= 5,
                "Expected a validation error for each required field, but found " + page.validationErrorCount());

        assertTrue(new CartPage().open().isEmpty(),
                "The gift certificate must not be added to the cart when validation fails");
    }
}
