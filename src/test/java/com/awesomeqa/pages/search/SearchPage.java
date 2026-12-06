package com.awesomeqa.pages.search;

import com.awesomeqa.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.stream.Collectors;

public class SearchPage extends BasePage {

    private final By heading = By.cssSelector("#content h1");
    private final By searchInput = By.id("input-search");
    private final By description = By.id("description");
    private final By searchButton = By.id("button-search");
    private final By productNames = By.cssSelector(".product-thumb .caption h4 a");
    private final By productCards = By.cssSelector(".product-thumb");

    public SearchPage open() {
        navigate("index.php?route=product/search");
        return this;
    }

    public SearchPage search(String term, boolean inDescriptions) {
        type(searchInput, term);
        WebElement checkbox = visible(description);
        if (checkbox.isSelected() != inDescriptions) {
            click(description);
        }
        click(searchButton);
        if (inDescriptions) {
            wait.until(ExpectedConditions.urlContains("description=true"));
        } else {
            wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("description=true")));
        }
        waitForText(heading, "Search - " + term);
        return this;
    }

    public String heading() {
        return text(heading);
    }

    public List<String> productNames() {
        return findAll(productNames).stream()
                .map(WebElement::getText)
                .map(String::trim)
                .filter(value -> !value.isEmpty())
                .collect(Collectors.toList());
    }

    public int resultCount() {
        return findAll(productCards).size();
    }

    public boolean hasProduct(String name) {
        return productNames().stream().anyMatch(product -> product.equalsIgnoreCase(name));
    }

    public String noResultMessage() {
        return contentText();
    }

    public boolean hasServerError() {
        String page = contentText().toLowerCase();
        return page.contains("fatal error") || page.contains("parse error") || page.contains("uncaught");
    }
}
