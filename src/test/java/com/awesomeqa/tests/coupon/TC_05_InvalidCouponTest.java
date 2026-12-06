package com.awesomeqa.tests.coupon;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.cart.CartPage;
import com.awesomeqa.pages.catalog.ProductPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

@Epic("AwesomeQA eCommerce")
@Feature("Coupon Validation")
public class TC_05_InvalidCouponTest extends BaseTest {

    private static final String INVALID_COUPON = "INVALID123";
    private static final String PRODUCT = "MacBook Air";

    @Test(groups = {"regression"}, description = "TC_05 - Validate error handling for an invalid coupon code")
    @Description("Adds an in-stock product to the cart, applies an invalid coupon code and verifies that the "
            + "coupon is rejected with the standard warning, the cart keeps its contents and the totals are "
            + "unchanged.")
    @Severity(SeverityLevel.NORMAL)
    @Story("Invalid coupon error handling")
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
