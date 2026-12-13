package com.AutomationExercises.tests;

import com.AutomationExercises.apis.UserManagementAPI;
import com.AutomationExercises.drivers.GUIDriver;
import com.AutomationExercises.drivers.UITest;
import com.AutomationExercises.pages.components.NavigationBarComponent;
import com.AutomationExercises.pages.components.SignupLoginPage;
import com.AutomationExercises.utils.DataReader.JsonReader;
import com.AutomationExercises.utils.DataReader.PropertyReader;
import com.AutomationExercises.utils.TimeManager;
import io.qameta.allure.*;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("Automation Exercises")
@Feature("UI User Management Tests")
@Story("User Login")
@Severity(SeverityLevel.CRITICAL)
@Owner("Hana Amin")
@UITest
public class LoginTest extends BaseTest {

    String timestamp = TimeManager.getSimpleTimeStamp();


    @Description("Verify that a user can successfully login with valid credentials")
    @Test
    public void validLoginTC() {
        new UserManagementAPI().createRegisterAccount2(
                testData.getJsonData("name"),
                testData.getJsonData("email") + timestamp + "@gmail.com",
                testData.getJsonData("password"),
                testData.getJsonData("firstName"),
                testData.getJsonData("lastName")).verifyUserCreatedSuccessfully();

        new SignupLoginPage(driver).navigate().
                enterLoginEmail(testData.getJsonData("email") + timestamp + "@gmail.com").
                enterLoginPassword(testData.getJsonData("password")).
                clickLoginButton()
                .navigationBarComponent.verifyUserLabel(testData.getJsonData("name"));


        new UserManagementAPI().deleteUserAccount
                (testData.getJsonData("email") + timestamp + "@gmail.com",
                        testData.getJsonData("password"))
                .verifyUserDeletedSuccessfully();
    }



    @Description("Verify that a user cannot login with invalid email")
    @Test
    public void inValidLoginUsingInvalidEmailTC() {
        new UserManagementAPI().createRegisterAccount2(
                testData.getJsonData("name"),
                testData.getJsonData("email") + timestamp + "@gmail.com",
                testData.getJsonData("password"),
                testData.getJsonData("firstName"),
                testData.getJsonData("lastName")).verifyUserCreatedSuccessfully();

        new SignupLoginPage(driver).navigate().
                enterLoginEmail(testData.getJsonData("email")  + "@gmail.com").
                enterLoginPassword(testData.getJsonData("password")).
                clickLoginButton()
                .verifyLoginErrorMessage(testData.getJsonData("messages.errorMessage"));


        new UserManagementAPI().deleteUserAccount
                        (testData.getJsonData("email") + timestamp + "@gmail.com",
                                testData.getJsonData("password"))
                .verifyUserDeletedSuccessfully();
    }



    @Description("Verify that a user cannot login with invalid password")
    @Test
    public void inValidLoginUsingInvalidPasswordTC() {
        new UserManagementAPI().createRegisterAccount2(
                testData.getJsonData("name"),
                testData.getJsonData("email") + timestamp + "@gmail.com",
                testData.getJsonData("password"),
                testData.getJsonData("firstName"),
                testData.getJsonData("lastName")).verifyUserCreatedSuccessfully();

        new SignupLoginPage(driver).navigate().
                enterLoginEmail(testData.getJsonData("email") + timestamp + "@gmail.com").
                enterLoginPassword(testData.getJsonData("password") + timestamp ).
                clickLoginButton()
                .verifyLoginErrorMessage(testData.getJsonData("messages.errorMessage"));


        new UserManagementAPI().deleteUserAccount
                        (testData.getJsonData("email") + timestamp + "@gmail.com",
                                testData.getJsonData("password"))
                .verifyUserDeletedSuccessfully();
    }








    //Configuration
    @BeforeClass
    protected void preCondition() {
        testData = new JsonReader("login-data"); // Load test data from JSON file before running the tests

    }

    @BeforeMethod
    public void setUp() {
        PropertyReader.loadProperties();
        driver = new GUIDriver();
        new NavigationBarComponent(driver).navigate();
    }
}
