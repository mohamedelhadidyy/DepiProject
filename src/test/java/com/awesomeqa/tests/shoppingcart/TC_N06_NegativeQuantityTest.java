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
import static org.testng.Assert.fail;

@Epic("AwesomeQA eCommerce")
@Feature("Shopping Cart")
public class TC_N06_NegativeQuantityTest extends BaseTest {

    @Test(groups = {"regression", "known-defect"},
            description = "TC-N06 - Cart quantity -1 (BUG-003)")
    @Description("Known defect BUG-003: adds an in-stock product, sets its quantity to -1 and verifies that "
            + "the value is rejected or reset while the totals never become negative.")
    @Severity(SeverityLevel.NORMAL)
    @Story("Quantity validation")
    public void verifyNegativeQuantity() {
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
