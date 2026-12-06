package com.awesomeqa.pages.account;

import com.awesomeqa.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class AddressBookPage extends BasePage {

    private final By newAddressButton = By.cssSelector("a[href*='route=account/address/add']");
    private final By firstName = By.id("input-firstname");
    private final By lastName = By.id("input-lastname");
    private final By address1 = By.id("input-address-1");
    private final By city = By.id("input-city");
    private final By postcode = By.id("input-postcode");
    private final By country = By.id("input-country");
    private final By zone = By.id("input-zone");
    private final By submit = By.cssSelector("input[type='submit'][value='Continue']");
    private final By addressBookHeading = By.cssSelector("#content h2");

    public AddressBookPage open() {
        navigate("index.php?route=account/address");
        return this;
    }

    public AddressBookPage newAddress() {
        click(newAddressButton);
        waitForUrlContains("route=account/address/add");
        return this;
    }

    public AddressBookPage fill(String first, String last, String street, String cityName,
                                String zip, String countryName, String zoneName) {
        type(firstName, first);
        type(lastName, last);
        type(address1, street);
        type(city, cityName);
        type(postcode, zip);
        selectCountry(countryName);
        selectByText(zone, zoneName);
        return this;
    }

    /**
     * The country select disables itself while its change handler loads the matching zones, so the native
     * Select helper would throw. Set the value with JavaScript, fire the change event and wait for the
     * request to finish before touching the zone select.
     */
    private void selectCountry(String countryName) {
        WebElement countrySelect = visible(country);
        String value = new Select(countrySelect).getOptions().stream()
                .filter(option -> option.getText().trim().equals(countryName))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Country not found: " + countryName))
                .getAttribute("value");

        executeScript("var select = arguments[0];"
                + "select.value = arguments[1];"
                + "select.dispatchEvent(new Event('change', {bubbles: true}));", countrySelect, value);

        wait.until(driver -> driver.findElement(country).isEnabled()
                && driver.findElements(By.cssSelector("#input-zone option")).size() > 1);
    }

    public AddressBookPage submit() {
        click(submit);
        waitForText(addressBookHeading, "Address Book Entries");
        return this;
    }

    public String success() {
        return successAlert();
    }

    public String addressText() {
        return contentText();
    }

    public int validationErrorCount() {
        return errorCount();
    }
}
