package com.awesomeqa.tests.productreviews;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import com.awesomeqa.core.BaseTest;
import com.awesomeqa.pages.catalog.ProductPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

@Epic("AwesomeQA eCommerce")
@Feature("Product Reviews")
public class TC_06_ReviewBoundaryTest extends BaseTest {

    private static final String WARNING = "Review Text must be between 25 and 1000 characters";
    private static final String SUCCESS = "Thank you for your review";

    @Test(groups = {"regression"}, description = "TC_06 - Submit Product Review with boundary length validation")
    @Description("Submits reviews below the minimum, exactly at the minimum, exactly at the maximum and above "
            + "the maximum length and verifies the validation and success messages at each boundary.")
    @Severity(SeverityLevel.NORMAL)
    @Story("Review length boundary validation")
    public void verifyReviewLengthBoundaries() {
        registerNewUser();
        ProductPage productPage = new ProductPage().open("44");
        productPage.openReviews();

        productPage.submitReview("QA Reviewer", "short review", 5);
        assertTrue(productPage.reviewAlert().contains(WARNING),
                "A review shorter than 25 characters should be rejected: " + productPage.reviewAlert());

        String minimumReview = "1234567890123456789012345";
        assertEquals(minimumReview.length(), 25, "Test data should be exactly 25 characters");
        productPage.submitReview("QA Reviewer", minimumReview, 5);
        assertTrue(productPage.reviewAlert().contains(SUCCESS),
                "A 25-character review should be accepted: " + productPage.reviewAlert());

        String maximumReview = "a".repeat(1000);
        productPage.submitReview("QA Reviewer", maximumReview, 5);
        assertTrue(productPage.reviewAlert().contains(SUCCESS),
                "A 1000-character review should be accepted: " + productPage.reviewAlert());

        String overMaximumReview = "b".repeat(1001);
        productPage.submitReview("QA Reviewer", overMaximumReview, 5);
        assertTrue(productPage.reviewAlert().contains(WARNING),
                "A review longer than 1000 characters should be rejected: " + productPage.reviewAlert());
    }
}
