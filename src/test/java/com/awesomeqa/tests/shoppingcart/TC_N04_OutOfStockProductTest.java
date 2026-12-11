package com.awesomeqa.tests.shoppingcart;

import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.cart.CartPage;
import com.awesomeqa.pages.catalog.ProductPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

public class TC_N04_OutOfStockProductTest extends BaseTest {

    @Test(groups = {"regression", "known-defect"},
            description = "TC_N04 - Add out of stock product to cart (BUG-002)")
    public void verifyOutOfStockProduct() {
        skipKnownDefect("BUG-002");

        ProductPage productPage = new ProductPage().open("40");
        assertTrue(productPage.availability().contains("Out Of Stock"),
                "The iPhone product page should report Out Of Stock");
        productPage.addToCart();

        CartPage cartPage = new CartPage().open();
        assertTrue(cartPage.hasStockWarning(),
                "The cart should warn that the product is not available in the desired quantity");
        assertTrue(cartPage.hasCheckoutButton(), "The cart should still render its Checkout button");

        String finalUrl = cartPage.openCheckout();
        assertTrue(finalUrl.contains("route=checkout/cart"),
                "Checkout should be blocked for an out-of-stock cart, but ended at: " + finalUrl);
    }
}
