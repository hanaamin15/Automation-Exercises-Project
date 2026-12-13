package com.AutomationExercises.pages.components;

import com.AutomationExercises.drivers.GUIDriver;
import com.AutomationExercises.utils.DataReader.PropertyReader;
import com.AutomationExercises.utils.Logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailsPage {
    private final GUIDriver driver;
    public ProductDetailsPage(GUIDriver driver) {
        this.driver = driver;

    }

    private String productDetailsEndpoint = "/product-details/2";


    //Locators
    private final By productName =
            By.cssSelector(".product-information h2");
    private final By productPrice =
            By.cssSelector(".product-information span span");
    private final By name = By.id("name");
    private final By email = By.id("email");
    private final By reviewTextArea = By.id("review");
    private final By reviewButton = By.id("button-review");
    private final By reviewMsg = By.xpath("//span[normalize-space()='Thank you for your review.']");




    //Actions

    public ProductDetailsPage navigate(){
        driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb")+productDetailsEndpoint);
        return this;
    }

    @Step("write review on product")
    public ProductDetailsPage addReview(String name, String email, String reviewText){
        driver.element().type(this.name, name);
        driver.element().type(this.email, email);
        driver.element().type(this.reviewTextArea, reviewText);
        driver.element().click(this.reviewButton);
        return this;
    }



    //Validation

    @Step("verify product details")
    public ProductDetailsPage verifyProductDetails(String pName, String pPrice) {
        String actualProductName = driver.element().getText(productName);
        String actualProductPrice = driver.element().getText(productPrice);
        LogsManager.info("actual product name:" +actualProductName + "actual product price:" +actualProductPrice);
        driver.validation().Equals(actualProductName,pName,"product name verification failed");
        driver.validation().Equals(actualProductPrice,pPrice,"product price verification failed");
        return this;
    }


    @Step("verify review message")
    public ProductDetailsPage verifyReviewMsg(String msg) {
        String actualMsg = driver.element().getText(reviewMsg);
        LogsManager.info("actualMsg:" +actualMsg);
        driver.verification().Equals(actualMsg,msg,"review message verification failed");
        return this;
    }
}
