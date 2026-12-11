package com.awesomeqa.tests.categorynavigation;

import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.catalog.CategoryPage;
import com.awesomeqa.pages.common.HeaderComponent;
import com.awesomeqa.pages.common.HomePage;
import org.testng.annotations.Test;

import java.util.List;

import static org.testng.Assert.assertTrue;

public class TC_N18_LoggedInMainCategoriesTest extends BaseTest {

    private static final List<String> MAIN_CATEGORIES = List.of(
            "Desktops", "Laptops & Notebooks", "Components", "MP3 Players");

    @Test(groups = {"regression"}, description = "TC_N18 - Logged-in user opens different main categories from the top menu")
    public void verifyMainCategoriesForLoggedInUser() {
        registerNewUser();
        HomePage homePage = new HomePage().open();
        assertTrue(new HeaderComponent().isLoggedIn(), "The customer should be signed in before navigating");

        for (String category : MAIN_CATEGORIES) {
            CategoryPage page = homePage.clickMainCategory(category);

            assertTrue(page.heading().contains(category),
                    "Expected the " + category + " heading, but got: " + page.heading());
            assertTrue(page.breadcrumbTexts().contains(category),
                    "The breadcrumb should include " + category + ", but was: " + page.breadcrumbTexts());
            assertTrue(page.hasProducts() || page.hasSubCategories() || page.isEmpty(),
                    "The " + category + " page should list products, sub-categories, or the empty-category message");
            assertTrue(new HeaderComponent().isLoggedIn(),
                    "The customer should remain signed in on the " + category + " page");

            homePage.open();
        }
    }
}
