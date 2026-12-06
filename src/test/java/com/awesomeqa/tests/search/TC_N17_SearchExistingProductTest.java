package com.awesomeqa.tests.search;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.common.HeaderComponent;
import com.awesomeqa.pages.common.HomePage;
import com.awesomeqa.pages.search.SearchPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

@Epic("AwesomeQA eCommerce")
@Feature("Search")
public class TC_N17_SearchExistingProductTest extends BaseTest {

    @Test(groups = {"smoke"}, description = "TC-N17 - Logged-in user searches for an existing product by name (iMac)")
    @Description("Registers and keeps a customer signed in, searches for iMac from the header and verifies "
            + "that the results page lists iMac with no server error.")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Search by product name (positive)")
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
