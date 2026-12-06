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

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

@Epic("AwesomeQA eCommerce")
@Feature("Shopping Cart")
public class TC_N19_AddTwoProductsTest extends BaseTest {

    @Test(groups = {"smoke"}, description = "TC-N19 - Add two different in-stock products to the cart and verify totals")
    @Description("Adds MacBook Air and Sony VAIO to the cart, then verifies that both products appear once "
            + "with quantity 1, line totals equal unit price times quantity and the summary totals reconcile.")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Add products and verify totals")
    public void verifyTwoProductsAndTotals() {
        ProductPage firstProduct = new ProductPage().open("44");
        firstProduct.addToCart();
        assertTrue(firstProduct.successAlert().contains("shopping cart"),
                "MacBook Air should be added to the cart");

        ProductPage secondProduct = new ProductPage().open("46");
        secondProduct.addToCart();
        assertTrue(secondProduct.successAlert().contains("shopping cart"),
                "Sony VAIO should be added to the cart");

        CartPage cartPage = new CartPage().open();
        assertTrue(cartPage.contains("MacBook Air"), "The cart should contain MacBook Air");
        assertTrue(cartPage.contains("Sony VAIO"), "The cart should contain Sony VAIO");
        assertEquals(cartPage.rowCount(), 2, "The cart should contain exactly two product rows");
        assertEquals(cartPage.quantity("MacBook Air"), "1", "MacBook Air quantity should be 1");
        assertEquals(cartPage.quantity("Sony VAIO"), "1", "Sony VAIO quantity should be 1");

        assertEquals(cartPage.lineTotal("MacBook Air"), cartPage.unitPrice("MacBook Air"), 0.01,
                "MacBook Air line total should equal its unit price");
        assertEquals(cartPage.lineTotal("Sony VAIO"), cartPage.unitPrice("Sony VAIO"), 0.01,
                "Sony VAIO line total should equal its unit price");

        assertTrue(cartPage.subTotalAmount() > 0, "The sub-total should be positive");
        assertTrue(cartPage.totalAmount() > 0, "The total should be positive");
        assertEquals(cartPage.totalAmount(),
                cartPage.subTotalAmount() + cartPage.ecoTaxAmount() + cartPage.vatAmount(), 0.01,
                "Sub-total plus taxes should equal the total");
        assertTrue(cartPage.hasCheckoutButton(), "The cart should offer a Checkout button");
    }
}
