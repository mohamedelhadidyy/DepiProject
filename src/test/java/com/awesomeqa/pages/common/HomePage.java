package com.awesomeqa.pages.common;

import com.awesomeqa.core.BasePage;
import com.awesomeqa.pages.catalog.CategoryPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.stream.Collectors;

public class HomePage extends BasePage {

    public HomePage open() {
        navigate("index.php?route=common/home");
        return this;
    }

    public HeaderComponent header() {
        return new HeaderComponent();
    }

    public HomePage hoverMainCategory(String name) {
        WebElement item = visible(By.xpath("//nav[@id='menu']//a[normalize-space()='" + name + "']"));
        new Actions(driver).moveToElement(item).perform();
        return this;
    }

    private By subMenuItems(String parent) {
        return By.xpath("//nav[@id='menu']//li[contains(@class,'dropdown')]"
                + "[a[normalize-space()='" + parent + "']]"
                + "//div[contains(@class,'dropdown-menu')]//a");
    }

    public List<String> visibleSubMenuItems(String parent) {
        By locator = subMenuItems(parent);
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        return findAll(locator).stream()
                .filter(WebElement::isDisplayed)
                .map(WebElement::getText)
                .map(String::trim)
                .filter(value -> !value.isEmpty())
                .collect(Collectors.toList());
    }

    public boolean isSubCategoryVisible(String parent, String child) {
        return visibleSubMenuItems(parent).stream().anyMatch(item -> item.contains(child));
    }

    public CategoryPage clickMainCategory(String name) {
        // Top-level menu links carry Bootstrap's data-toggle="dropdown", which cancels the click. Navigate
        // to the link target directly so the category page actually loads.
        WebElement link = visible(By.xpath("//nav[@id='menu']//a[normalize-space()='" + name + "']"));
        navigateAbsolute(link.getAttribute("href"));
        return new CategoryPage();
    }

    public CategoryPage clickSubCategory(String parent, String child) {
        hoverMainCategory(parent);
        click(By.xpath("//nav[@id='menu']//li[contains(@class,'dropdown')]"
                + "[a[normalize-space()='" + parent + "']]"
                + "//div[contains(@class,'dropdown-menu')]//a[contains(normalize-space(),'" + child + "')]"));
        return new CategoryPage();
    }

    public CategoryPage clickShowAll(String category) {
        hoverMainCategory(category);
        click(By.xpath("//nav[@id='menu']//a[contains(normalize-space(),'Show All " + category + "')]"));
        return new CategoryPage();
    }

    public String featuredPrice(String productName) {
        return text(By.xpath("//div[contains(@class,'product-thumb')]"
                + "[.//h4/a[normalize-space()='" + productName + "']]"
                + "//p[contains(@class,'price')]"));
    }
}
