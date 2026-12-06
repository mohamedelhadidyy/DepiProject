package com.awesomeqa.tests.sortingpagination;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.catalog.CategoryPage;
import org.testng.annotations.Test;

import java.util.HashSet;
import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

@Epic("AwesomeQA eCommerce")
@Feature("Sorting and Pagination")
public class TC_N10_SortByPriceTest extends BaseTest {

    @Test(groups = {"regression"}, description = "TC-N10 - Sort Desktops by Price (Low > High) and (High > Low)")
    @Description("Sorts the Desktops listing by price in both directions, verifies the price order and "
            + "confirms that both orders contain the same set of products.")
    @Severity(SeverityLevel.NORMAL)
    @Story("Sort by price")
    public void verifyPriceSorting() {
        CategoryPage page = new CategoryPage().open("20");

        page.sortBy("Price (Low > High)");
        List<Double> ascending = page.priceValues();
        List<String> ascendingNames = page.productNames();
        assertFalse(ascending.isEmpty(), "The Desktops listing should contain products");
        for (int index = 1; index < ascending.size(); index++) {
            assertTrue(ascending.get(index) >= ascending.get(index - 1),
                    "Prices should ascend, but found " + ascending);
        }

        page.sortBy("Price (High > Low)");
        List<Double> descending = page.priceValues();
        List<String> descendingNames = page.productNames();
        for (int index = 1; index < descending.size(); index++) {
            assertTrue(descending.get(index) <= descending.get(index - 1),
                    "Prices should descend, but found " + descending);
        }

        assertEquals(new HashSet<>(descendingNames), new HashSet<>(ascendingNames),
                "Both sort orders should contain the same products");
    }
}
