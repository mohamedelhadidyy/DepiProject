package com.awesomeqa.tests.search;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.search.SearchPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

@Epic("AwesomeQA eCommerce")
@Feature("Search")
public class TC_N22_SearchInDescriptionsTest extends BaseTest {

    @Test(groups = {"regression"}, description = "TC-N22 - Search with 'Search in product descriptions' ticked")
    @Description("Searches for a term that only appears in a product description. Verifies that it returns "
            + "no results without the option and finds the matching product once the option is ticked.")
    @Severity(SeverityLevel.NORMAL)
    @Story("Search in product descriptions")
    public void verifySearchInProductDescriptions() {
        SearchPage searchPage = new SearchPage().open();

        searchPage.search("Leopard", false);
        assertEquals(searchPage.resultCount(), 0,
                "Leopard should not match a product name, so no results are expected without descriptions");
        assertTrue(searchPage.noResultMessage().contains("There is no product that matches the search criteria"),
                "Expected the no-result message");

        searchPage.search("Leopard", true);
        assertTrue(searchPage.hasProduct("iMac"),
                "Ticking 'Search in product descriptions' should find iMac through its description");
        assertFalse(searchPage.hasServerError(), "The results page should not contain a server error");
    }
}
