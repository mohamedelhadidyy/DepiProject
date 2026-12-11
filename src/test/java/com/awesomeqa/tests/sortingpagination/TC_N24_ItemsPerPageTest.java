package com.awesomeqa.tests.sortingpagination;

import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.catalog.CategoryPage;
import org.testng.annotations.Test;

import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class TC_N24_ItemsPerPageTest extends BaseTest {

    @Test(groups = {"regression"}, description = "TC_N24 - Change 'Show' items per page on a category listing")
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
