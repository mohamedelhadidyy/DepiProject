package com.awesomeqa.pages.common;

import com.awesomeqa.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;

public class HeaderComponent extends BasePage {

    private final By searchInput = By.cssSelector("#search input[name='search']");
    private final By searchButton = By.cssSelector("#search button");
    private final By cartTotal = By.id("cart-total");
    private final By wishlistTotal = By.id("wishlist-total");
    private final By currencyToggle = By.cssSelector("#form-currency button.dropdown-toggle");
    private final By currencySymbol = By.cssSelector("#form-currency strong");
    private final By myAccountToggle = By.cssSelector("#top-links li.dropdown > a[title='My Account']");
    private final By logoutLink = By.cssSelector("a[href*='route=account/logout']");
    private final By cartLink = By.cssSelector("#cart a[href*='route=checkout/cart']");

    public void search(String term) {
        type(searchInput, term);
        click(searchButton);
    }

    public String cartTotalText() {
        return text(cartTotal);
    }

    public String wishlistText() {
        return text(wishlistTotal);
    }

    public int wishlistCount() {
        String digits = wishlistText().replaceAll("\\D+", "");
        return digits.isEmpty() ? 0 : Integer.parseInt(digits);
    }

    public void selectCurrency(String code) {
        String previousSymbol = activeCurrencySymbol();
        click(currencyToggle);
        jsClick(By.cssSelector("#form-currency button[name='" + code + "']"));
        wait.until(driver -> {
            try {
                return !driver.findElement(currencySymbol).getText().trim().equals(previousSymbol);
            } catch (NoSuchElementException | StaleElementReferenceException exception) {
                return false;
            }
        });
    }

    public String activeCurrencySymbol() {
        return text(currencySymbol);
    }

    public void logout() {
        click(myAccountToggle);
        click(logoutLink);
        waitForUrlContains("route=account/logout");
    }

    public boolean isLoggedIn() {
        return !driver.findElements(logoutLink).isEmpty();
    }

    public void goToWishlist() {
        jsClick(wishlistTotal);
        waitForUrlContains("route=account/wishlist");
    }

    public void goToCart() {
        click(cartLink);
        waitForUrlContains("route=checkout/cart");
    }
}
