package com.awesomeqa.tests.wishlist;

import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.catalog.CategoryPage;
import com.awesomeqa.pages.catalog.WishlistPage;
import com.awesomeqa.pages.common.HeaderComponent;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public class TC_N23_RemoveFromWishlistTest extends BaseTest {

    @Test(groups = {"regression"}, description = "TC_N23 - Remove a product from the Wish List")
    public void verifyRemoveFromWishlist() {
        registerNewUser();
        CategoryPage desktops = new CategoryPage().open("20");
        desktops.addToWishlist("Apple Cinema 30\"");
        new HeaderComponent().goToWishlist();

        WishlistPage wishlistPage = new WishlistPage();
        assertTrue(wishlistPage.contains("Apple Cinema 30\""),
                "The product should be present before removal");

        wishlistPage.remove("Apple Cinema 30\"");
        assertTrue(wishlistPage.successAlert().contains("modified your wish list"),
                "Expected the wish-list update message, but got: " + wishlistPage.successAlert());
        assertFalse(wishlistPage.contains("Apple Cinema 30\""),
                "The product should be removed from the Wish List");
        assertEquals(new HeaderComponent().wishlistCount(), 0,
                "The header Wish List counter should decrease to zero");
    }
}
