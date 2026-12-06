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

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

@Epic("AwesomeQA eCommerce")
@Feature("Search")
public class TC_N03_SearchNoMatchTest extends BaseTest {

    @Test(groups = {"smoke"}, description = "TC-N03 - Search for a term with no match (zzzz)")
    @Description("Searches for a term that does not exist and verifies that no products are listed, "
            + "the no-result message is displayed and the page does not crash.")
    @Severity(SeverityLevel.NORMAL)
    @Story("No-result search")
    public void verifyNoResultSearch() {
        new HomePage().open();
        new HeaderComponent().search("zzzz");

        SearchPage searchPage = new SearchPage();
        assertTrue(searchPage.heading().contains("Search - zzzz"),
                "Expected the Search - zzzz heading, but got: " + searchPage.heading());
        assertEquals(searchPage.resultCount(), 0, "No products should be listed");
        assertTrue(searchPage.noResultMessage().contains("There is no product that matches the search criteria"),
                "Expected the no-result message");
        assertFalse(searchPage.hasServerError(), "The results page should not contain a server error");
    }
}
