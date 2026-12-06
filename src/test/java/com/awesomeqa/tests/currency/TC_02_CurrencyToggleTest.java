package com.awesomeqa.tests.currency;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import com.awesomeqa.core.BasePage;
import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.common.HeaderComponent;
import com.awesomeqa.pages.common.HomePage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertTrue;

@Epic("AwesomeQA eCommerce")
@Feature("Currency")
public class TC_02_CurrencyToggleTest extends BaseTest {

    private static final String PRODUCT = "MacBook";

    @Test(groups = {"regression"}, description = "TC_02 - Verify currency toggle between US Dollar and Euro")
    @Description("Reads a featured product price in the default US Dollar currency, switches to Euro, verifies "
            + "that the symbol and the converted amount change, then switches back to US Dollar and verifies "
            + "that the original symbol and amount are restored without breaking the page.")
    @Severity(SeverityLevel.NORMAL)
    @Story("Currency switch (USD / Euro)")
    public void verifyCurrencyToggle() {
        HomePage homePage = new HomePage().open();
        HeaderComponent header = homePage.header();

        assertEquals(header.activeCurrencySymbol(), "$", "The default currency should be the US Dollar");
        String usdPriceText = homePage.featuredPrice(PRODUCT);
        double usdPrice = BasePage.parseMoney(usdPriceText);
        assertTrue(usdPriceText.contains("$"), "The USD price should show the $ symbol: " + usdPriceText);
        assertTrue(usdPrice > 0, "The USD price should be positive: " + usdPriceText);

        header.selectCurrency("EUR");

        assertEquals(header.activeCurrencySymbol(), "\u20ac", "The active currency symbol should switch to Euro");
        String eurPriceText = homePage.featuredPrice(PRODUCT);
        double eurPrice = BasePage.parseMoney(eurPriceText);
        assertTrue(eurPriceText.contains("\u20ac"), "The Euro price should show the \u20ac symbol: " + eurPriceText);
        assertTrue(eurPrice > 0, "The Euro price should be positive: " + eurPriceText);
        assertNotEquals(eurPrice, usdPrice, 0.01,
                "The price should be converted when the currency changes");

        header.selectCurrency("USD");

        assertEquals(header.activeCurrencySymbol(), "$", "The active currency symbol should switch back to US Dollar");
        String restoredPriceText = homePage.featuredPrice(PRODUCT);
        assertEquals(BasePage.parseMoney(restoredPriceText), usdPrice, 0.01,
                "Switching back to US Dollar should restore the original price");
    }
}
