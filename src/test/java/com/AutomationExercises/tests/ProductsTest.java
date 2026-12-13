package com.AutomationExercises.tests;

import com.AutomationExercises.drivers.GUIDriver;
import com.AutomationExercises.drivers.UITest;
import com.AutomationExercises.pages.components.NavigationBarComponent;
import com.AutomationExercises.pages.components.ProductsPage;
import com.AutomationExercises.utils.DataReader.JsonReader;
import com.AutomationExercises.utils.DataReader.PropertyReader;
import com.AutomationExercises.utils.TimeManager;
import io.qameta.allure.*;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


@Epic("Automation Exercises")
@Feature("UI Products Management Tests")
@Story("Products Management")
@Severity(SeverityLevel.CRITICAL)
@Owner("Hana Amin")
@UITest
public class ProductsTest extends BaseTest {
    private final String timestamp = TimeManager.getSimpleTimeStamp();


    @Test
    @Description("Search for a product and validate its details")
    public void searchForProductWithoutLogin(){
        new ProductsPage(driver).navigate().searchProduct(testData.getJsonData("searchedProduct.name"))
                .validateProductDetails(
                        testData.getJsonData("searchedProduct.name"),
                        testData.getJsonData("searchedProduct.price"));

    }

    @Test
    @Description("Add a product to cart without login")
    public void addProductToCartWithoutLogin() {

        ProductsPage productsPage = new ProductsPage(driver);

        productsPage.navigate();

        String productName = testData.getJsonData("product1.name");

        System.out.println("Product name from JSON: " + productName);

        productsPage.hoverOverProductAction(productName);
    }




    //Configuration
    @BeforeClass
    protected void preCondition() {
        testData = new JsonReader("products-data"); // Load test data from JSON file before running the tests

    }

    @BeforeMethod
    public void setUp() {
        PropertyReader.loadProperties();
        driver = new GUIDriver();
        new NavigationBarComponent(driver).navigate();
    }


}
