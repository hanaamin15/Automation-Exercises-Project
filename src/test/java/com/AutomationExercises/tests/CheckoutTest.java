package com.AutomationExercises.tests;

import com.AutomationExercises.apis.UserManagementAPI;
import com.AutomationExercises.drivers.GUIDriver;
import com.AutomationExercises.drivers.UITest;
import com.AutomationExercises.pages.components.CartPage;
import com.AutomationExercises.pages.components.NavigationBarComponent;
import com.AutomationExercises.pages.components.ProductsPage;
import com.AutomationExercises.pages.components.SignupLoginPage;
import com.AutomationExercises.utils.DataReader.JsonReader;
import com.AutomationExercises.utils.DataReader.PropertyReader;
import com.AutomationExercises.utils.TimeManager;
import io.qameta.allure.*;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


@Epic("Checkout Management")
@Feature("UI checkout management")
@Story("Checkout Management")
@Severity(SeverityLevel.CRITICAL)
@Owner("Hana Amin")
@UITest
public class CheckoutTest extends BaseTest{
    String timestamp = TimeManager.getSimpleTimeStamp();


    @Test
    public void registerNewAccount(){
        String email = testData.getJsonData("email") + timestamp + "@gmail.com";
        new UserManagementAPI().createRegisterAccount(
                testData.getJsonData("name"), email,
                testData.getJsonData("password"),
                testData.getJsonData("titleMale"),
                testData.getJsonData("day"),
                testData.getJsonData("month"),
                testData.getJsonData("year"),
                testData.getJsonData("firstName"),
                testData.getJsonData("lastName"),
                testData.getJsonData("companyName"),
                testData.getJsonData("address1"),
                testData.getJsonData("address2"),
                testData.getJsonData("country"),
                testData.getJsonData("zipcode"),
                testData.getJsonData("state"),
                testData.getJsonData("city"),
                testData.getJsonData("mobileNumber")).verifyUserCreatedSuccessfully();
    }


    @Test(dependsOnMethods = "registerNewAccount" )
    public void loginToAccount(){
        new SignupLoginPage(driver).navigate().
                enterLoginEmail(testData.getJsonData("email") + timestamp + "@gmail.com").
                enterLoginPassword(testData.getJsonData("password")).
                clickLoginButton()
                .navigationBarComponent
                .verifyUserLabel(testData.getJsonData("name"));
    }


    @Test(dependsOnMethods = {"loginToAccount","registerNewAccount"})
    public void addProductToCart(){
        new ProductsPage(driver).navigate().clickAddToCart(testData.getJsonData("product.name"))
                .validateItemAddedLabel(testData.getJsonData("messages.cartAdded"))
                .clickOnViewCart()
                .verifyProductDetailsOnCart(testData.getJsonData("product.name"),
                        testData.getJsonData("product.price"),
                        testData.getJsonData("product.quantity"),
                        testData.getJsonData("product.total"));


}


    @Test(dependsOnMethods = {"addProductToCart","loginToAccount","registerNewAccount"})
    public void checkout(){
        new CartPage(driver).clickOnProceedToCheckout()
                .verifyDeliveryAddress(
                        testData.getJsonData("titleMale"),
                        testData.getJsonData("firstName"),
                        testData.getJsonData("lastName"),
                        testData.getJsonData("companyName"),
                        testData.getJsonData("address1"),
                        testData.getJsonData("address2"),
                        testData.getJsonData("city"),
                        testData.getJsonData("state"),
                        testData.getJsonData("zipcode"),
                        testData.getJsonData("country"),
                        testData.getJsonData("mobileNumber")
                        )
                .verifyBillingAddress(
                        testData.getJsonData("titleMale"),
                        testData.getJsonData("firstName"),
                        testData.getJsonData("lastName"),
                        testData.getJsonData("companyName"),
                        testData.getJsonData("address1"),
                        testData.getJsonData("address2"),
                        testData.getJsonData("city"),
                        testData.getJsonData("state"),
                        testData.getJsonData("zipcode"),
                        testData.getJsonData("country"),
                        testData.getJsonData("mobileNumber")
                );

    }

    @Test(dependsOnMethods = {"checkout","loginToAccount","registerNewAccount"} )
    public void deleteAccountAsPostCondition(){
        new UserManagementAPI()
                .deleteUserAccount(testData.getJsonData("email") + timestamp + "@gmail.com",
                        testData.getJsonData("password"))
                .verifyUserDeletedSuccessfully();
    }



    //Configuration
    @BeforeClass
    protected void setUp() {
        testData = new JsonReader("checkout-data"); // Load test data from JSON file before running the tests
        driver = new GUIDriver();
        new NavigationBarComponent(driver).navigate();

    }


}
