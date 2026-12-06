package com.awesomeqa.tests.productlisting;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import com.awesomeqa.core.BaseTest;
import org.testng.SkipException;
import org.testng.annotations.Test;

@Epic("AwesomeQA eCommerce")
@Feature("Product Listing")
public class TC_N14_CategoryProductCountTest extends BaseTest {

    @Test(groups = {"manual"}, description = "TC-N14 - Category product count matches the number of listed products")
    @Description("Manual test. The specification records this case as 'Pass (with note)' and the live menu "
            + "count (13) does not match the listing total (12), so it is kept out of the automated run until "
            + "the expected behaviour is clarified.")
    @Severity(SeverityLevel.MINOR)
    @Story("Product count consistency")
    public void verifyCategoryProductCount() {
        throw new SkipException("Manual test: the menu count and listing total need a business clarification");
    }
}
