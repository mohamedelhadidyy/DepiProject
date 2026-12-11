package com.awesomeqa.tests.coupon;

import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.cart.CartPage;
import com.awesomeqa.pages.catalog.ProductPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class TC_05_InvalidCouponTest extends BaseTest {

    private static final String INVALID_COUPON = "INVALID123";
    private static final String PRODUCT = "MacBook Air";

    @Test(groups = {"regression"}, description = "TC_05 - Validate error handling for an invalid coupon code")
    public void verifyInvalidCouponIsRejected() {
        new ProductPage().open("44").addToCart();

        CartPage cartPage = new CartPage().open();
        double totalBefore = cartPage.totalAmount();
        assertTrue(totalBefore > 0, "The cart total should be positive before applying the coupon");
        assertTrue(cartPage.contains(PRODUCT), "The cart should contain " + PRODUCT);

        cartPage.applyCoupon(INVALID_COUPON);

        String warning = cartPage.dangerAlert();
        assertTrue(warning.contains("Coupon is either invalid, expired or reached its usage limit"),
                "Expected the invalid-coupon warning, but got: " + warning);
        assertEquals(cartPage.totalAmount(), totalBefore, 0.01,
                "The cart total must not change when the coupon is rejected");
        assertTrue(cartPage.contains(PRODUCT), "The product should remain in the cart after the rejection");
    }
}
