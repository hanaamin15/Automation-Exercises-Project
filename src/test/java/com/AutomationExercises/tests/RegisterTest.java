package com.AutomationExercises.tests;

import com.AutomationExercises.apis.UserManagementAPI;
import com.AutomationExercises.drivers.GUIDriver;
import com.AutomationExercises.drivers.UITest;
import com.AutomationExercises.pages.components.NavigationBarComponent;
import com.AutomationExercises.pages.components.SignupLoginPage;
import com.AutomationExercises.pages.components.SignupPage;
import com.AutomationExercises.utils.DataReader.JsonReader;
import com.AutomationExercises.utils.DataReader.PropertyReader;
import com.AutomationExercises.utils.TimeManager;
import io.qameta.allure.*;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("Automation Exercises")
@Feature("UI User Management Tests")
@Story("User Registration")
@Severity(SeverityLevel.CRITICAL)
@Owner("Hana Amin")
@UITest
public class RegisterTest extends BaseTest{
    String timestamp = TimeManager.getSimpleTimeStamp();

    //Tests
    @Description("Verify that a user can successfully register an account with valid data")
    @Test
    public void validSignUpTC(){
        new SignupLoginPage(driver).navigate().
                enterSignupName(testData.getJsonData("name")).
                enterSignupEmail(testData.getJsonData("email")+ timestamp + "@gmail.com").
                clickSignupButton();
                new SignupPage(driver).
                fillRegistrationForm(testData.getJsonData("titleMale"),
                        testData.getJsonData("password"),
                        testData.getJsonData("day"),
                        testData.getJsonData("month"),
                        testData.getJsonData("year"),
                        testData.getJsonData("firstName"),
                        testData.getJsonData("lastName"),
                        testData.getJsonData("companyName"),
                        testData.getJsonData("address1"),
                        testData.getJsonData("address2"),
                        testData.getJsonData("country"),
                        testData.getJsonData("state"),
                        testData.getJsonData("city"),
                        testData.getJsonData("zipcode"),
                        testData.getJsonData("mobileNumber")).
                clickCreateAccount().
                verifyAccountCreatedLabel();

        new UserManagementAPI().deleteUserAccount
                        (testData.getJsonData("email") + timestamp + "@gmail.com",
                                testData.getJsonData("password"))
                .verifyUserDeletedSuccessfully();





    }

    @Description("Verify that a user cannot register an account with an already registered email")
    @Test
    public void verifyErrorMessageWhenAccountCreatedBefore(){
        String email = testData.getJsonData("email") + timestamp + "@gmail.com";
        //precondition: create an account first
        new UserManagementAPI().createRegisterAccount(
                testData.getJsonData("name"),
                email,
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

        new SignupLoginPage(driver).navigate()
                .enterSignupName(testData.getJsonData("name"))
                .enterSignupEmail(email)
                .clickSignupButton()
                .verifyRegisterErrorMessage(
                        testData.getJsonData("messages.errorMessage")
                );


        new UserManagementAPI().deleteUserAccount
                        (testData.getJsonData("email") + timestamp + "@gmail.com",
                                testData.getJsonData("password"))
                .verifyUserDeletedSuccessfully();

    }



    //Configuration
    @BeforeClass
    protected void preCondition() {
        testData = new JsonReader("register-data");   // Load test data from JSON file before running the tests

    }


    @BeforeMethod
    public void setUp() {
        PropertyReader.loadProperties();
        driver = new GUIDriver();
        new NavigationBarComponent(driver).navigate();
    }




}
