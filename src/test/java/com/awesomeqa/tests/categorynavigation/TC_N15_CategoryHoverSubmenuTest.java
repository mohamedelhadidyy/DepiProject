package com.awesomeqa.tests.categorynavigation;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.common.HomePage;
import org.testng.annotations.Test;

import java.util.List;

import static org.testng.Assert.assertTrue;

@Epic("AwesomeQA eCommerce")
@Feature("Category Navigation")
public class TC_N15_CategoryHoverSubmenuTest extends BaseTest {

    @Test(groups = {"regression"}, description = "TC-N15 - Hover over a main category and verify its sub-category menu")
    @Description("Hovers over Desktops in the top menu and verifies that the dropdown exposes the PC and Mac "
            + "sub-categories and the Show All Desktops link.")
    @Severity(SeverityLevel.MINOR)
    @Story("Sub-category menu on hover")
    public void verifySubCategoryMenuOnHover() {
        HomePage homePage = new HomePage().open();
        homePage.hoverMainCategory("Desktops");

        List<String> items = homePage.visibleSubMenuItems("Desktops");
        assertTrue(items.stream().anyMatch(item -> item.contains("PC")),
                "The Desktops dropdown should list PC, but contained: " + items);
        assertTrue(items.stream().anyMatch(item -> item.contains("Mac")),
                "The Desktops dropdown should list Mac, but contained: " + items);
        assertTrue(items.stream().anyMatch(item -> item.contains("Show All Desktops")),
                "The Desktops dropdown should contain Show All Desktops, but contained: " + items);
    }
}
