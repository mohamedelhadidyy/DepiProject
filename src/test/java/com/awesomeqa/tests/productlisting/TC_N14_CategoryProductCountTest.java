package com.awesomeqa.tests.productlisting;

import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.catalog.CategoryPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class TC_N14_CategoryProductCountTest extends BaseTest {

    @Test(groups = {"known-defect"},
            description = "TC_N14 - Category product count matches the number of listed products (BUG-006)")
    public void verifyCategoryProductCount() {
        skipKnownDefect("BUG-006");

        CategoryPage desktops = new CategoryPage().open("20");
        int menuCount = desktops.sidebarCategoryCount("Desktops");
        int listingTotal = desktops.showingTotal();

        assertEquals(listingTotal, menuCount,
                "The listed product total should match the Desktops category count shown in the menu");
    }
}
