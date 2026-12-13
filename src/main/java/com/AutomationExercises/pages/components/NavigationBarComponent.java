package com.AutomationExercises.pages.components;

import com.AutomationExercises.drivers.GUIDriver;
import com.AutomationExercises.utils.DataReader.PropertyReader;
import com.AutomationExercises.utils.Logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class NavigationBarComponent {
    private GUIDriver driver;

    public NavigationBarComponent(GUIDriver driver) {
        this.driver = driver;
    }

        //Locators for the navigation bar elements can be defined here
            private final By homeButton = By.cssSelector("a[href='/']");
            private final By productsButton = By.cssSelector("a[href='/products']");
            private final By cartButton = By.xpath("//a[contains(.,'Cart')]");
            private final By logoutButton = By.cssSelector("a[href='/logout']");
            private final By signupLoginButton = By.xpath("//a[contains(.,'Signup / Login')]");
            private final By tesCasesButton = By.cssSelector("a[href='/test_cases']");
            private final By deleteAccountButton = By.xpath("//a[contains(.,'Delete Account')]");
            private final By apiButton = By.cssSelector("a[href='/api_list']");
            private final By videoTutorialsButton = By.cssSelector("a[href='/video_tutorials']");
            private final By contactUsButton = By.cssSelector("a[href='/contact_us']");
            private final By homePageLabel = By.cssSelector("h1 > span");   //Automation Exercise label on the home page
    private final By userLabel = By.xpath("//a[contains(.,'Logged in as')]/b"); //User label on the navigation bar when logged in




        //Actions to be done on this element locators
    @Step("Navigate to the home page")
    public NavigationBarComponent navigate() {
        driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb"));
        return this;
    }

    @Step("Click on Home button")
    public NavigationBarComponent clickHomeButton() {
        driver.element().click(homeButton);
        return this;
    }

    @Step("Click on Products button")
    public ProductsPage clickProductsButton() {
        driver.element().click(productsButton);
        return new ProductsPage(driver);
    }

    @Step("Click on Cart button")
    public CartPage clickCartButton() {
        driver.element().click(cartButton);
        return new CartPage(driver);
    }

    @Step("Click on Logout button")
    public LogoutPage clickLogoutButton() {
        driver.element().click(logoutButton);
        return new LogoutPage(driver);
    }

    @Step("Click on Signup/Login button")
    public SignupLoginPage clickSignupLoginButton() {
        driver.element().click(signupLoginButton);
        return new SignupLoginPage(driver);
    }

    @Step("Click on Test Cases button")
    public TestCasesPage clickTestCasesButton() {
        driver.element().click(tesCasesButton);
        return new TestCasesPage(driver);
    }
    @Step("Click on Delete Account button")
    public DeleteAccountPage clickDeleteAccountButton() {
        driver.element().click(deleteAccountButton);
        return new DeleteAccountPage(driver);
    }
    @Step("Click contact us button")
    public ContactUsPage clickContactUsButton() {
        driver.element().click(contactUsButton);
        return new ContactUsPage(driver);
    }

        //Validations to be done on this element locators
    @Step("Verify that the home page is displayed")
    public NavigationBarComponent verifyHomePageIsDisplayed() {
        driver.verification().isElementVisible(homePageLabel);
        return this;
    }

    @Step("Verify user label")
    public NavigationBarComponent verifyUserLabel(String expectedName) {
        String actualName = driver.element().getText(userLabel);
        LogsManager.info("Verifying user label. Expected: " + expectedName
                + ", Actual: " + actualName);
        driver.verification().Equals(actualName, expectedName, "User label does not match expected value." + " Expected: " + expectedName + ", Actual: " + actualName);
        return this;
    }

}
