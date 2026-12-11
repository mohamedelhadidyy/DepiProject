package com.awesomeqa.tests.search;

import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.common.HeaderComponent;
import com.awesomeqa.pages.common.HomePage;
import com.awesomeqa.pages.search.SearchPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;

public class TC_N05_SearchWildcardTest extends BaseTest {

    @Test(groups = {"regression", "known-defect"},
            description = "TC_N05 - Search with wildcard % (BUG-001)")
    public void verifyWildcardSearch() {
        skipKnownDefect("BUG-001");

        new HomePage().open();
        new HeaderComponent().search("%");

        SearchPage searchPage = new SearchPage();
        assertFalse(searchPage.hasServerError(), "The results page should not contain a server error");
        assertEquals(searchPage.resultCount(), 0,
                "BUG-001: '%' should be treated as plain text and return no products");
    }
}
