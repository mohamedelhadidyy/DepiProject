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

@Epic("AwesomeQA eCommerce")
@Feature("Search")
public class TC_N05_SearchWildcardTest extends BaseTest {

    @Test(groups = {"regression", "known-defect"},
            description = "TC-N05 - Search with wildcard % (BUG-001)")
    @Description("Known defect BUG-001: searching for the wildcard character '%' currently returns every "
            + "product instead of treating the character as plain text. The test asserts the expected behaviour.")
    @Severity(SeverityLevel.NORMAL)
    @Story("Wildcard / special character search")
    public void verifyWildcardSearch() {
        new HomePage().open();
        new HeaderComponent().search("%");

        SearchPage searchPage = new SearchPage();
        assertFalse(searchPage.hasServerError(), "The results page should not contain a server error");
        assertEquals(searchPage.resultCount(), 0,
                "BUG-001: '%' should be treated as plain text and return no products");
    }
}
