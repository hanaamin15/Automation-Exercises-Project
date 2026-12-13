package com.AutomationExercises.pages.components;

import com.AutomationExercises.drivers.GUIDriver;
import com.AutomationExercises.utils.DataReader.PropertyReader;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    private GUIDriver driver;
    public CartPage(GUIDriver driver) {
        this.driver = driver;
    }


    //variables
    private String cartEndPoint = "/view_cart";


    //Locators
    private final By proceedToCheckoutButton = By.cssSelector("a.btn.btn-default.check_out");

    //Dynamic Locators
    private By productName(String productName){
        return By.xpath(String.format("//a[normalize-space()='%s']", productName));
    }

    private By productPrice(String productName){
        return By.xpath(String.format("//p[normalize-space()='%s']", productName));
    }

    private By productQuantity(String productName){
        return By.xpath(String.format("//button[normalize-space()='%s']", productName));
    }

    private By productTotal(String productName){
        return By.xpath(String.format("//p[@class='cart_total_price' and normalize-space()='%s']", productName));
    }

    private By removeProductDl(String productName){
        return By.xpath(String.format("//a[@data-product-id='%s']", productName));
    }




    //Actions
    @Step("navigate to cart page")
    public CartPage navigate(){
        driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb")+cartEndPoint);
        return this;
    }

    @Step("click on proceed to checkout")
    public CheckoutPage clickOnProceedToCheckout(){
        driver.element().click(proceedToCheckoutButton);
        return new CheckoutPage(driver);
    }

    @Step("remove product from cart")
    public CartPage removeProduct(String productName){
        driver.element().click(removeProductDl(productName));
        return this;
    }





    //Validation
    @Step("verify product details on cart")
    public CartPage verifyProductDetailsOnCart(String productName,String productPrice,String productQuantity,String productTotal){
        String actualProductName = driver.element().getText(productName(productName));
        String actualProductPrice = driver.element().getText(productPrice(productPrice));
        String actualProductQuantity = driver.element().getText(productQuantity(productQuantity));
        String actualProductTotal = driver.element().getText(productTotal(productTotal));
        driver.validation().Equals(actualProductName,productName,"product name isn't matched");
        driver.validation().Equals(actualProductPrice,productPrice,"product price isn't matched");
        driver.validation().Equals(actualProductQuantity,productQuantity,"product quantity isn't matched");
        driver.validation().Equals(actualProductTotal,productTotal,"product total isn't matched");
        return this;

    }
}
