package com.awesomeqa.tests.shoppingcart;

import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.cart.CartPage;
import com.awesomeqa.pages.catalog.ProductPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class TC_04_UpdateQuantityAndRemoveTest extends BaseTest {

    @Test(groups = {"regression", "known-defect"},
            description = "TC_04 - Modify item quantity and delete product from cart (BUG-005)")
    public void verifyQuantityUpdateAndRemoval() {
        skipKnownDefect("BUG-005");

        ProductPage productPage = new ProductPage().open("44");
        productPage.addToCart();

        CartPage cartPage = new CartPage().open();
        double originalTotal = cartPage.totalAmount();

        cartPage.updateQuantity("MacBook Air", "3");
        assertEquals(cartPage.quantity("MacBook Air"), "3", "The quantity should update to 3");
        assertTrue(cartPage.totalAmount() > originalTotal,
                "The total should increase after the quantity is updated");

        cartPage.remove("MacBook Air");
        assertTrue(cartPage.isEmpty(), "The cart should be empty after the product is removed");
    }
}
