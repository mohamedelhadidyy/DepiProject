package com.awesomeqa.pages.catalog;

import com.awesomeqa.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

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
        List<String> names = new ArrayList<>();
        for (WebElement element : findAll(productLinks)) {
            String name = element.getText().trim();
            if (!name.isEmpty() && !names.contains(name)) {
                names.add(name);
            }
        }
        return names;
    }

    public boolean contains(String productName) {
        for (String name : productNames()) {
            if (name.equalsIgnoreCase(productName)) {
                return true;
            }
        }
        return false;
    }

    public boolean hasDetailRow(String label) {
        return !driver.findElements(By.xpath("//table[contains(@class,'table-bordered')]//td[normalize-space()='"
                + label + "']")).isEmpty();
    }
}
