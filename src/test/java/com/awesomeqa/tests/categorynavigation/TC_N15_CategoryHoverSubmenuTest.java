package com.awesomeqa.tests.categorynavigation;

import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.common.HomePage;
import org.testng.annotations.Test;

import java.util.List;

import static org.testng.Assert.assertTrue;

public class TC_N15_CategoryHoverSubmenuTest extends BaseTest {

    @Test(groups = {"regression"}, description = "TC_N15 - Hover over a main category and verify its sub-category menu")
    public void verifySubCategoryMenuOnHover() {
        HomePage homePage = new HomePage().open();
        homePage.hoverMainCategory("Desktops");

        List<String> items = homePage.visibleSubMenuItems("Desktops");
        assertTrue(hasItem(items, "PC"), "The Desktops dropdown should list PC, but contained: " + items);
        assertTrue(hasItem(items, "Mac"), "The Desktops dropdown should list Mac, but contained: " + items);
        assertTrue(hasItem(items, "Show All Desktops"),
                "The Desktops dropdown should contain Show All Desktops, but contained: " + items);
    }

    private boolean hasItem(List<String> items, String text) {
        for (String item : items) {
            if (item.contains(text)) {
                return true;
            }
        }
        return false;
    }
}
