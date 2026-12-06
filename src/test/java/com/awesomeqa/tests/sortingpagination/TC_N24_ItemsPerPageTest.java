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

import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

@Epic("AwesomeQA eCommerce")
@Feature("Sorting and Pagination")
public class TC_N24_ItemsPerPageTest extends BaseTest {

    @Test(groups = {"regression"}, description = "TC-N24 - Change 'Show' items per page on a category listing")
    @Description("Changes the Show dropdown on the Desktops listing and verifies that the number of product "
            + "cards never exceeds the selected page size and the overall total remains unchanged.")
    @Severity(SeverityLevel.MINOR)
    @Story("Items per page")
    public void verifyItemsPerPage() {
        CategoryPage page = new CategoryPage().open("20");

        int total = page.showingTotal();
        assertTrue(total > 0, "The Desktops listing should report a product total");
        assertEquals(page.productCount(), Math.min(total, 20),
                "The default page should show at most 20 products");

        for (String limit : List.of("25", "50", "75", "100")) {
            page.showPerPage(limit);
            int pageSize = Integer.parseInt(limit);
            assertEquals(page.productCount(), Math.min(total, pageSize),
                    "The page should show at most " + limit + " products");
            assertEquals(page.showingTotal(), total,
                    "The overall product total should not change when the page size changes");
        }
    }
}
