package com.awesomeqa.tests.productlisting;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.catalog.CategoryPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

@Epic("AwesomeQA eCommerce")
@Feature("Product Listing")
public class TC_N14_CategoryProductCountTest extends BaseTest {

    @Test(groups = {"known-defect"}, description = "TC-N14 - Category product count matches the number of listed products (BUG-006)")
    @Description("Opens the Desktops category and verifies that the product count displayed in the category menu "
            + "matches the actual total number of products listed on the page. Fails on the live site because the "
            + "menu displays 13 while only 12 products are listed (BUG-006).")
    @Severity(SeverityLevel.MINOR)
    @Story("Product count consistency")
    public void verifyCategoryProductCount() {
        CategoryPage desktops = new CategoryPage().open("20");
        int menuCount = desktops.sidebarCategoryCount("Desktops");
        int listingTotal = desktops.showingTotal();

        assertEquals(listingTotal, menuCount,
                "The listed product total should match the Desktops category count shown in the menu");
    }
}
