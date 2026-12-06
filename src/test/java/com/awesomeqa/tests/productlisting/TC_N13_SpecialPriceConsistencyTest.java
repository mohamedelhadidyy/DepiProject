package com.awesomeqa.tests.productlisting;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.catalog.CategoryPage;
import com.awesomeqa.pages.catalog.ProductPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

@Epic("AwesomeQA eCommerce")
@Feature("Product Listing")
public class TC_N13_SpecialPriceConsistencyTest extends BaseTest {

    @Test(groups = {"regression"}, description = "TC-N13 - Special price on category card matches the product page")
    @Description("Reads the Apple Cinema 30\" special price, old price and ex-tax price on the Desktops card, "
            + "opens the product page and verifies that the same three amounts are displayed.")
    @Severity(SeverityLevel.NORMAL)
    @Story("Price consistency (listing vs product page)")
    public void verifySpecialPriceConsistency() {
        String productName = "Apple Cinema 30\"";
        CategoryPage desktops = new CategoryPage().open("20");

        String cardPrice = desktops.cardPrice(productName);
        assertTrue(cardPrice.contains("110.00"), "Card should show the special price $110.00: " + cardPrice);
        assertTrue(cardPrice.contains("122.00"), "Card should show the old price $122.00: " + cardPrice);
        assertTrue(cardPrice.contains("90.00"), "Card should show the ex-tax price $90.00: " + cardPrice);

        ProductPage productPage = desktops.openProduct(productName);
        assertEquals(productPage.name(), productName, "The product page should show the same product");

        String productPrice = productPage.priceBlockText();
        assertTrue(productPrice.contains("110.00"), "Product page should show the special price: " + productPrice);
        assertTrue(productPrice.contains("122.00"), "Product page should show the old price: " + productPrice);
        assertTrue(productPrice.contains("90.00"), "Product page should show the ex-tax price: " + productPrice);
    }
}
