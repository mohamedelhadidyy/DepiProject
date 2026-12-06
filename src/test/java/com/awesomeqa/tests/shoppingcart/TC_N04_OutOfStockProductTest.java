package com.awesomeqa.tests.shoppingcart;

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

import static org.testng.Assert.assertTrue;

@Epic("AwesomeQA eCommerce")
@Feature("Shopping Cart")
public class TC_N04_OutOfStockProductTest extends BaseTest {

    @Test(groups = {"regression", "known-defect"},
            description = "TC-N04 - Add out of stock product to cart (BUG-002)")
    @Description("Known defect BUG-002: adds an out-of-stock product, verifies the stock warning in the cart "
            + "and verifies that the checkout flow is blocked and returns the customer to the cart.")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Out-of-stock product")
    public void verifyOutOfStockProduct() {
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
