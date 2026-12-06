package com.awesomeqa.tests.addressbook;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.account.AddressBookPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

@Epic("AwesomeQA eCommerce")
@Feature("Customer Address Book")
public class TC_08_AddDeliveryAddressTest extends BaseTest {

    private static final String STREET = "123 Automation Street";
    private static final String CITY = "Dubai";
    private static final String POSTCODE = "00000";
    private static final String COUNTRY = "United Arab Emirates";
    private static final String ZONE = "Dubai";

    @Test(groups = {"regression"}, description = "TC_08 - Add a new delivery address in the customer address book")
    @Description("Registers and keeps a customer signed in, opens the address book, adds a new delivery address "
            + "with valid data and verifies that the address is stored and displayed in the Address Book list.")
    @Severity(SeverityLevel.NORMAL)
    @Story("Add delivery address")
    public void verifyAddDeliveryAddress() {
        registerNewUser();

        AddressBookPage page = new AddressBookPage().open();
        page.newAddress();
        page.fill("QA", "Tester", STREET, CITY, POSTCODE, COUNTRY, ZONE);
        page.submit();

        String addressBook = page.addressText();
        assertTrue(addressBook.contains(STREET),
                "The new address should be listed with its street, but got: " + addressBook);
        assertTrue(addressBook.contains(CITY),
                "The new address should be listed with its city, but got: " + addressBook);
        assertTrue(addressBook.contains(COUNTRY),
                "The new address should be listed with its country, but got: " + addressBook);
    }
}
