package com.awesomeqa.tests.wishlist;

import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.catalog.CategoryPage;
import com.awesomeqa.pages.catalog.WishlistPage;
import com.awesomeqa.pages.common.HeaderComponent;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class TC_N08_AddToWishlistTest extends BaseTest {

    @Test(groups = {"smoke"}, description = "TC_N08 - Logged-in user adds a product to the Wish List from a category page")
    public void verifyAddToWishlist() {
        registerNewUser();
        CategoryPage desktops = new CategoryPage().open("20");
        HeaderComponent header = new HeaderComponent();

        int before = header.wishlistCount();
        desktops.addToWishlist("Apple Cinema 30\"");

        assertTrue(desktops.successAlert().contains("wish list"),
                "Expected a wish-list success message, but got: " + desktops.successAlert());
        assertEquals(header.wishlistCount(), before + 1,
                "The header Wish List counter should increase by one");

        header.goToWishlist();
        WishlistPage wishlistPage = new WishlistPage();
        assertTrue(wishlistPage.contains("Apple Cinema 30\""),
                "The Wish List page should list Apple Cinema 30\"");
    }
}
