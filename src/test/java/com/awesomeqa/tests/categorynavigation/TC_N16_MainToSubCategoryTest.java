package com.awesomeqa.tests.categorynavigation;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.catalog.CategoryPage;
import com.awesomeqa.pages.common.HomePage;
import org.testng.annotations.Test;

import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

@Epic("AwesomeQA eCommerce")
@Feature("Category Navigation")
public class TC_N16_MainToSubCategoryTest extends BaseTest {

    @Test(groups = {"regression"}, description = "TC-N16 - Select a main category, then a sub-category, and verify the page")
    @Description("Opens Show All Desktops and verifies its heading and breadcrumb, then opens the Mac "
            + "sub-category and verifies its heading, breadcrumb and products.")
    @Severity(SeverityLevel.NORMAL)
    @Story("Main to sub-category selection")
    public void verifyMainAndSubCategoryNavigation() {
        HomePage homePage = new HomePage().open();

        CategoryPage desktops = homePage.clickShowAll("Desktops");
        assertEquals(desktops.heading(), "Desktops", "The main category heading should be Desktops");
        assertTrue(desktops.breadcrumbTexts().contains("Desktops"),
                "The Desktops breadcrumb should be present, but was: " + desktops.breadcrumbTexts());

        homePage.open();
        CategoryPage mac = homePage.clickSubCategory("Desktops", "Mac");
        assertEquals(mac.heading(), "Mac", "The sub-category heading should be Mac");

        List<String> breadcrumbs = mac.breadcrumbTexts();
        assertTrue(breadcrumbs.contains("Desktops"),
                "The breadcrumb should include Desktops, but was: " + breadcrumbs);
        assertTrue(breadcrumbs.contains("Mac"),
                "The breadcrumb should include Mac, but was: " + breadcrumbs);
        assertTrue(mac.hasProducts(), "The Mac sub-category should list its products");
    }
}
