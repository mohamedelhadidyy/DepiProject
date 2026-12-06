package com.awesomeqa.tests.productcompare;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.catalog.CategoryPage;
import com.awesomeqa.pages.catalog.ComparePage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

@Epic("AwesomeQA eCommerce")
@Feature("Product Compare")
public class TC_N09_CompareProductsTest extends BaseTest {

    @Test(groups = {"regression"}, description = "TC-N09 - Add two products to Product Compare and verify the page")
    @Description("Adds MacBook and MacBook Air to the comparison list from the Desktops listing and verifies "
            + "that both products and the key comparison rows are shown on the Product Comparison page.")
    @Severity(SeverityLevel.NORMAL)
    @Story("Compare two products")
    public void verifyProductComparison() {
        CategoryPage desktops = new CategoryPage().open("20");
        desktops.addToCompare("MacBook");
        desktops.addToCompare("MacBook Air");

        ComparePage comparePage = new ComparePage().open();
        assertTrue(comparePage.contains("MacBook"), "The comparison should contain MacBook");
        assertTrue(comparePage.contains("MacBook Air"), "The comparison should contain MacBook Air");
        assertTrue(comparePage.hasDetailRow("Price"), "The comparison should show the Price row");
        assertTrue(comparePage.hasDetailRow("Model"), "The comparison should show the Model row");
        assertTrue(comparePage.hasDetailRow("Brand"), "The comparison should show the Brand row");
        assertTrue(comparePage.hasDetailRow("Availability"), "The comparison should show the Availability row");
        assertTrue(comparePage.hasDetailRow("Rating"), "The comparison should show the Rating row");
    }
}
