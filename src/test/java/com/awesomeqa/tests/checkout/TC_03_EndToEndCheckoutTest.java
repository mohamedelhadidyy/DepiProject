package com.awesomeqa.tests.checkout;

import com.awesomeqa.core.BaseTest;
import org.testng.SkipException;
import org.testng.annotations.Test;

public class TC_03_EndToEndCheckoutTest extends BaseTest {

    @Test(groups = {"manual"}, description = "TC_03 - Complete end-to-end checkout and order placement")
    public void verifyEndToEndCheckout() {
        throw new SkipException("Manual test: blocked until the checkout payment/shipping flow is clarified");
    }
}
