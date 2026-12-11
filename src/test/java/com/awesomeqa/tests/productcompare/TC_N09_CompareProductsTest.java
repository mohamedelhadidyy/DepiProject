package com.awesomeqa.tests.productcompare;

import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.catalog.CategoryPage;
import com.awesomeqa.pages.catalog.ComparePage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

public class TC_N09_CompareProductsTest extends BaseTest {

    @Test(groups = {"regression"}, description = "TC_N09 - Add two products to Product Compare and verify the page")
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
