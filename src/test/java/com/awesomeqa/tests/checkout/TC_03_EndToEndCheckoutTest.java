package com.awesomeqa.tests.checkout;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import com.awesomeqa.core.BaseTest;
import org.testng.SkipException;
import org.testng.annotations.Test;

@Epic("AwesomeQA eCommerce")
@Feature("Checkout")
public class TC_03_EndToEndCheckoutTest extends BaseTest {

    @Test(groups = {"manual"}, description = "TC_03 - Complete end-to-end checkout and order placement")
    @Description("Manual test. The specification records this case as Blocked: the payment/shipping methods "
            + "and the order-confirmation flow must be validated manually before it can be automated.")
    @Severity(SeverityLevel.CRITICAL)
    @Story("End-to-end order placement")
    public void verifyEndToEndCheckout() {
        throw new SkipException("Manual test: blocked until the checkout payment/shipping flow is clarified");
    }
}
