package com.awesomeqa.pages.catalog;

import com.awesomeqa.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductPage extends BasePage {

    private final By productName = By.cssSelector("#content h1");
    private final By priceBlock = By.xpath("//div[@id='content']//h2[contains(text(),'$')]/ancestor::ul[1]");
    private final By availability = By.xpath("//div[@id='content']//li[contains(normalize-space(),'Availability:')]");
    private final By addToCart = By.id("button-cart");
    private final By wishlistButton = By.cssSelector("#content button[onclick*='wishlist.add']");
    private final By compareButton = By.cssSelector("#content button[onclick*='compare.add']");
    private final By successBanner = By.cssSelector(".alert-success");
    private final By reviewsTab = By.cssSelector("a[href='#tab-review']");
    private final By reviewName = By.id("input-name");
    private final By reviewText = By.id("input-review");
    private final By reviewSubmit = By.id("button-review");
    private final By reviewAlert = By.cssSelector("#tab-review .alert");

    public ProductPage open(String productId) {
        navigate("index.php?route=product/product&product_id=" + productId);
        return this;
    }

    public String name() {
        return text(productName);
    }

    public String priceBlockText() {
        return text(priceBlock);
    }

    public String availability() {
        return text(availability);
    }

    public ProductPage addToCart() {
        click(addToCart);
        wait.until(ExpectedConditions.visibilityOfElementLocated(successBanner));
        return this;
    }

    public ProductPage addToWishlist() {
        click(wishlistButton);
        wait.until(ExpectedConditions.visibilityOfElementLocated(successBanner));
        return this;
    }

    public ProductPage addToCompare() {
        click(compareButton);
        wait.until(ExpectedConditions.visibilityOfElementLocated(successBanner));
        return this;
    }

    public ProductPage openReviews() {
        click(reviewsTab);
        return this;
    }

    public ProductPage submitReview(String name, String review, int rating) {
        clearReviewAlert();
        type(reviewName, name);
        type(reviewText, review);
        click(By.cssSelector("input[name='rating'][value='" + rating + "']"));
        click(reviewSubmit);
        wait.until(ExpectedConditions.visibilityOfElementLocated(reviewAlert));
        return this;
    }

    private void clearReviewAlert() {
        ((JavascriptExecutor) driver).executeScript(
                "document.querySelectorAll('#tab-review .alert').forEach(function (element) { element.remove(); });");
    }

    public String reviewAlert() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(reviewAlert));
            return text(reviewAlert);
        } catch (TimeoutException exception) {
            return "";
        }
    }
}
