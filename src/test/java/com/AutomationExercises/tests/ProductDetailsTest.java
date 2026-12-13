package com.AutomationExercises.tests;

import com.AutomationExercises.drivers.GUIDriver;
import com.AutomationExercises.drivers.UITest;
import com.AutomationExercises.pages.components.NavigationBarComponent;
import com.AutomationExercises.pages.components.ProductsPage;
import com.AutomationExercises.utils.DataReader.JsonReader;
import com.AutomationExercises.utils.DataReader.PropertyReader;
import io.qameta.allure.*;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProductDetailsTest extends BaseTest {

    @Epic("Automation Management")
    @Feature("UI Product Details")
    @Story("Products details")
    @Severity(SeverityLevel.CRITICAL)
    @Owner("Hana Amin")
    @Test
    @UITest
    public void verifyProductDetailsWithoutLoginTC() {
        new ProductsPage(driver).navigate()
                .clickViewProduct(testData.getJsonData("product.name"))
                .verifyProductDetails(testData.getJsonData("product.name"),testData.getJsonData("product.price"));

    }

    @Test
    public void verifyReviewMessageWithoutLoginTC() {
        new ProductsPage(driver).navigate()
                .clickViewProduct(testData.getJsonData("product.name"))
                .addReview(testData.getJsonData("review.name"),testData.getJsonData("review.email"),testData.getJsonData("review.review"))
                .verifyReviewMsg(testData.getJsonData("messages.review"));

    }

    //Configuration
    @BeforeClass
    protected void preCondition() {
        testData = new JsonReader("products-details-data"); // Load test data from JSON file before running the tests

    }

    @BeforeMethod
    public void setUp() {
        PropertyReader.loadProperties();
        driver = new GUIDriver();
        new NavigationBarComponent(driver).navigate();
    }
}
