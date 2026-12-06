package com.awesomeqa.pages.catalog;

import com.awesomeqa.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

public class ComparePage extends BasePage {

    private final By heading = By.cssSelector("#content h1");
    private final By productLinks = By.cssSelector("#content table a[href*='product_id']");

    public ComparePage open() {
        navigate("index.php?route=product/compare");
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

    public boolean hasDetailRow(String label) {
        return !driver.findElements(By.xpath("//table[contains(@class,'table-bordered')]//td[normalize-space()='"
                + label + "']")).isEmpty();
    }
}
