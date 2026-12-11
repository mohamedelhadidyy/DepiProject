package com.awesomeqa.tests.shoppingcart;

import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.cart.CartPage;
import com.awesomeqa.pages.catalog.ProductPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;
import static org.testng.Assert.fail;

public class TC_N06_NegativeQuantityTest extends BaseTest {

    @Test(groups = {"regression", "known-defect"},
            description = "TC_N06 - Cart quantity -1 (BUG-003)")
    public void verifyNegativeQuantity() {
        skipKnownDefect("BUG-003");

        ProductPage productPage = new ProductPage().open("44");
        productPage.addToCart();

        CartPage cartPage = new CartPage().open();
        cartPage.updateQuantity("MacBook Air", "-1");

        assertTrue(cartPage.totalAmount() >= 0, "The cart total must never become negative");
        if (cartPage.rowCount() == 0) {
            fail("BUG-003: a negative quantity removed the item instead of rejecting or resetting it");
        }
        int quantity = Integer.parseInt(cartPage.quantity("MacBook Air"));
        assertTrue(quantity >= 1, "The quantity should be rejected or reset to a valid positive value");
    }
}
