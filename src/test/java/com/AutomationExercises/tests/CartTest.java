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

public class CartTest extends BaseTest{

    @Epic("Cart Management")
    @Feature("UI cart details")
    @Story("Cart Details")
    @Severity(SeverityLevel.CRITICAL)
    @Owner("Hana Amin")
    @UITest
    @Test
    public void verifyProductDetailsOnCartWithoutLogin(){
        new ProductsPage(driver).navigate().clickAddToCart(testData.getJsonData("product.name"))
                .validateItemAddedLabel(testData.getJsonData("messages.cartAdded"))
                .clickOnViewCart()
                .verifyProductDetailsOnCart(testData.getJsonData("product.name"),
                        testData.getJsonData("product.price"),
                        testData.getJsonData("product.quantity"),
                        testData.getJsonData("product.total"));
    }





    //Configuration
    @BeforeClass
    protected void preCondition() {
        testData = new JsonReader("cart-data"); // Load test data from JSON file before running the tests

    }

    @BeforeMethod
    public void setUp() {
        PropertyReader.loadProperties();
        driver = new GUIDriver();
        new NavigationBarComponent(driver).navigate();
    }
}
