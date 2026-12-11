package com.awesomeqa.tests.search;

import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.common.HeaderComponent;
import com.awesomeqa.pages.common.HomePage;
import com.awesomeqa.pages.search.SearchPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public class TC_N17_SearchExistingProductTest extends BaseTest {

    @Test(groups = {"smoke"}, description = "TC_N17 - Logged-in user searches for an existing product by name (iMac)")
    public void verifyExistingProductSearch() {
        registerNewUser();
        HomePage homePage = new HomePage().open();
        HeaderComponent header = homePage.header();
        header.search("iMac");

        SearchPage searchPage = new SearchPage();
        assertTrue(searchPage.heading().contains("Search - iMac"),
                "Expected the Search - iMac heading, but got: " + searchPage.heading());
        assertTrue(searchPage.hasProduct("iMac"), "The results should contain iMac");
        assertTrue(searchPage.resultCount() >= 1, "At least one product should be listed");
        assertFalse(searchPage.hasServerError(), "The results page should not contain a server error");
        assertTrue(header.isLoggedIn(), "The user should remain logged in while searching");
    }
}
