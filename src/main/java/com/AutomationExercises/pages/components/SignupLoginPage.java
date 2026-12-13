package com.AutomationExercises.pages.components;

import com.AutomationExercises.drivers.GUIDriver;
import com.AutomationExercises.utils.DataReader.PropertyReader;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class SignupLoginPage {
    public NavigationBarComponent navigationBarComponent;
    private GUIDriver driver;
    private final String signupLoginEndpoint = "/login";
    public SignupLoginPage(GUIDriver driver) {
        this.driver = driver;
        this.navigationBarComponent = new NavigationBarComponent(driver);
    }

    //Locators
    private final By loginEmail = By.cssSelector("input[data-qa='login-email']");
    private final By loginPassword = By.cssSelector("input[data-qa='login-password']");
    private final By loginButton = By.xpath("//button[@data-qa='login-button']");
    private final By signupName = By.cssSelector("input[data-qa='signup-name']");
    private final By signupEmail = By.cssSelector("input[data-qa='signup-email']");
    private final By signupButton = By.xpath("//button[@data-qa='signup-button']");
    private final By signupLabel = By.xpath("//h2[text()='New User Signup!']");
    private final By loginErrorMessage = By.xpath("//p[text()='Your email or password is incorrect!']");
    private final By registerError = By.cssSelector("p[style='color: red;']");


    //Actions
    @Step("Navigate to Signup/Login page")
    public SignupLoginPage navigate() {
        driver.get().navigate().to(PropertyReader.getProperty("baseUrlWeb") + signupLoginEndpoint);
        return this;
    }
    @Step("Enter login email: {email}")
    public SignupLoginPage enterLoginEmail(String email) {
        driver.get().findElement(loginEmail).sendKeys(email);
        return this;
    }
    @Step("Enter login password: {password}")
    public SignupLoginPage enterLoginPassword(String password) {
        driver.get().findElement(loginPassword).sendKeys(password);
        return this;
    }
    @Step("Click on login button")
    public SignupLoginPage clickLoginButton() {
        driver.get().findElement(loginButton).click();
        return this;
    }
    @Step("Enter signup name: {name}")
    public SignupLoginPage enterSignupName(String name) {
        driver.get().findElement(signupName).sendKeys(name);
        return this;
    }
    @Step("Enter signup email: {email}")
    public SignupLoginPage enterSignupEmail(String email) {
        driver.get().findElement(signupEmail).sendKeys(email);
        return this;
    }
    @Step("Click on signup button")
    public SignupLoginPage clickSignupButton() {
        driver.get().findElement(signupButton).click();
        return new SignupLoginPage(driver);
    }

    //Validations
    @Step("Verify signup label is displayed")
    public SignupLoginPage verifyNewUserSignupLabelIsVisible() {
        driver.verification().isElementVisible(signupLabel);
        return this;
    }

    @Step("Verify login error message {errorExpected} is displayed")
    public SignupLoginPage verifyLoginErrorMessage(String errorExpected) {
        String errorActual = driver.element().getText(loginErrorMessage);
        driver.verification().Equals(errorActual,errorExpected, "Login error message does not match expected value");
        return this;
    }

    @Step("Verify register error message {errorExpected} is displayed")
    public SignupLoginPage verifyRegisterErrorMessage(String errorExpected) {
        String errorActual = driver.element().getText(registerError);
        driver.verification().Equals(errorActual,errorExpected, "Register error message does not match expected value");
        return this;
    }

}
