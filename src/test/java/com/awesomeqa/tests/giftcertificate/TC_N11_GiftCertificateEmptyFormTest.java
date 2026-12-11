package com.awesomeqa.tests.giftcertificate;

import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.account.AccountPage;
import com.awesomeqa.pages.cart.CartPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

public class TC_N11_GiftCertificateEmptyFormTest extends BaseTest {

    @Test(groups = {"regression"}, description = "TC_N11 - Submit the empty Gift Certificate form without agreement")
    public void verifyEmptyGiftCertificateForm() {
        AccountPage page = new AccountPage().openGiftCertificate();
        page.submitEmptyGiftCertificate();

        assertTrue(page.warning().contains("non-refundable"),
                "Expected the non-refundable agreement warning, but got: " + page.warning());
        assertTrue(page.validationErrorCount() >= 5,
                "Expected a validation error for each required field, but found " + page.validationErrorCount());

        assertTrue(new CartPage().open().isEmpty(),
                "The gift certificate must not be added to the cart when validation fails");
    }
}
