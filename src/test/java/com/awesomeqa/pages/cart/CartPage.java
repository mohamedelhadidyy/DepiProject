package com.awesomeqa.pages.cart;

import com.awesomeqa.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {

    private final By quantityInputs = By.cssSelector("input[name^='quantity']");
    private final By cartAlerts = By.cssSelector(".alert-success, .alert-danger");

    public CartPage open() {
        navigate("index.php?route=checkout/cart");
        return this;
    }

    public String openCheckout() {
        navigate("index.php?route=checkout/checkout");
        return currentUrl();
    }

    public int rowCount() {
        return findAll(quantityInputs).size();
    }

    public boolean isEmpty() {
        return contentText().contains("Your shopping cart is empty!");
    }

    public boolean contains(String productName) {
        return contentText().contains(productName);
    }

    private By row(String productName) {
        return By.xpath("//div[@id='content']//tr[.//a[normalize-space()='" + productName + "']]");
    }

    private WebElement rowElement(String productName) {
        return visible(row(productName));
    }

    public String quantity(String productName) {
        WebElement input = rowElement(productName).findElement(By.cssSelector("input[name^='quantity']"));
        return input.getAttribute("value");
    }

    public double unitPrice(String productName) {
        return parseMoney(rowElement(productName).findElements(By.tagName("td")).get(4).getText());
    }

    public double lineTotal(String productName) {
        return parseMoney(rowElement(productName).findElements(By.tagName("td")).get(5).getText());
    }

    public CartPage updateQuantity(String productName, String quantity) {
        WebElement row = rowElement(productName);
        WebElement input = row.findElement(By.cssSelector("input[name^='quantity']"));
        input.clear();
        input.sendKeys(quantity);
        row.findElement(By.cssSelector("button[title='Update']")).click();
        waitForCartUpdate();
        return this;
    }

    public CartPage remove(String productName) {
        rowElement(productName).findElement(By.cssSelector("button[onclick*='cart.remove']")).click();
        waitForCartUpdate();
        return this;
    }

    private void waitForCartUpdate() {
        wait.until(driver -> {
            try {
                if (!driver.findElements(cartAlerts).isEmpty()) {
                    return true;
                }
                return driver.findElement(By.id("content")).getText().contains("Your shopping cart is empty!");
            } catch (NoSuchElementException | StaleElementReferenceException exception) {
                return false;
            }
        });
    }

    public boolean hasStockWarning() {
        String alert = dangerAlert();
        return alert.contains("***") || alert.contains("not available in the desired quantity");
    }

    private String subTotal() {
        return text(By.xpath("//div[@id='content']//strong[normalize-space()='Sub-Total:']/ancestor::tr/td[last()]"));
    }

    private String ecoTax() {
        return text(By.xpath("//div[@id='content']//strong[contains(normalize-space(),'Eco Tax')]"
                + "/ancestor::tr/td[last()]"));
    }

    private String vat() {
        return text(By.xpath("//div[@id='content']//strong[contains(normalize-space(),'VAT')]"
                + "/ancestor::tr/td[last()]"));
    }

    private String total() {
        return text(By.xpath("//div[@id='content']//strong[normalize-space()='Total:']/ancestor::tr/td[last()]"));
    }

    public double subTotalAmount() {
        return rowCount() == 0 ? 0.0d : parseMoney(subTotal());
    }

    public double ecoTaxAmount() {
        return rowCount() == 0 ? 0.0d : parseMoney(ecoTax());
    }

    public double vatAmount() {
        return rowCount() == 0 ? 0.0d : parseMoney(vat());
    }

    public double totalAmount() {
        return rowCount() == 0 ? 0.0d : parseMoney(total());
    }

    public boolean hasCheckoutButton() {
        return !findAll(By.cssSelector("#content a[href*='route=checkout/checkout']")).isEmpty();
    }

    public CartPage applyCoupon(String code) {
        if (findAll(By.id("input-coupon")).isEmpty() || !findAll(By.id("input-coupon")).getFirst().isDisplayed()) {
            click(By.cssSelector("a[href='#collapse-coupon']"));
        }
        type(By.id("input-coupon"), code);
        click(By.id("button-coupon"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".alert-danger")));
        return this;
    }
}
