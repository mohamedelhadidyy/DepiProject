package com.awesomeqa.pages.catalog;

import com.awesomeqa.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.stream.Collectors;

public class WishlistPage extends BasePage {

    private final By heading = By.cssSelector("#content h2");
    private final By productLinks = By.cssSelector("#content table a[href*='product_id']");
    private final By successBanner = By.cssSelector(".alert-success");

    public WishlistPage open() {
        navigate("index.php?route=account/wishlist");
        return this;
    }

    public String heading() {
        return text(heading);
    }

    public List<String> productNames() {
        return findAll(productLinks).stream()
                .map(WebElement::getText)
                .map(String::trim)
                .filter(value -> !value.isEmpty())
                .distinct()
                .collect(Collectors.toList());
    }

    public boolean contains(String productName) {
        return productNames().stream().anyMatch(name -> name.equalsIgnoreCase(productName));
    }

    public boolean isEmpty() {
        return contentText().contains("Your wish list is empty.");
    }

    public WishlistPage remove(String productName) {
        click(By.xpath("//tr[.//a[normalize-space()='" + productName + "']]//a[contains(@href,'remove=')]"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(successBanner));
        return this;
    }
}
