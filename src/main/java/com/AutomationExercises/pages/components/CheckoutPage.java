package com.AutomationExercises.pages.components;

import com.AutomationExercises.drivers.GUIDriver;
import com.AutomationExercises.utils.DataReader.PropertyReader;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class CheckoutPage {
    private final GUIDriver driver;
    private String checkoutEndpoint = "/checkout";

    public CheckoutPage(GUIDriver driver) {
        this.driver = driver;
    }

    //Variables


    //Locators
    private final By placeOrderButton = By.xpath("//a[@href='/payment' and contains(@class,'check_out')]");
    //Delivery Address Locators
    private final By deliveryName = By.xpath("//ul[@id='address_delivery']//li[@class='address_firstname address_lastname']");
    private final By deliveryCompany = By.xpath("//ul[@id='address_delivery']//li[@class='address_address1 address_address2'][1]");
    private final By deliveryAddress1 = By.xpath("//ul[@id='address_delivery']//li[@class='address_address1 address_address2'][2]");
    private final By deliveryAddress2 = By.xpath("//ul[@id='address_delivery']//li[@class='address_address1 address_address2'][3]");
    private final By deliveryCityStateZip = By.xpath("//li[@class='address_city address_state_name address_postcode']");
    private final By deliveryCountry = By.xpath("//li[@class='address_country_name']");
    private final By deliveryPhone = By.xpath("//li[@class='address_phone']");

    //Billing Address Locators
    private final By billingName = By.xpath("//ul[@id='address_invoice']//li[@class='address_firstname address_lastname']");
    private final By billingCompany = By.xpath("//ul[@id='address_invoice']//li[@class='address_address1 address_address2'][1]");
    private final By billingAddress1 = By.xpath("//ul[@id='address_invoice']//li[@class='address_address1 address_address2'][2]");
    private final By billingAddress2 = By.xpath("//ul[@id='address_invoice']//li[@class='address_address1 address_address2'][3]");
    private final By billingCityStatePostcode = By.xpath("//ul[@id='address_invoice']//li[@class='address_city address_state_name address_postcode']");
    private final By billingCountry = By.xpath("//ul[@id='address_invoice']//li[@class='address_country_name']");
    private final By billingPhone = By.xpath("//ul[@id='address_invoice']//li[@class='address_phone']");


    //Actions
    @Step("Navigate to checkout page")
    public CheckoutPage navigate() {

        driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb") + checkoutEndpoint);
        return this;
    }

    @Step("click on place order button")
    public PaymentPage clickOnPlaceOrder() {
        driver.element().click(placeOrderButton);
        return new PaymentPage(driver);
    }


    //Validation
    @Step("Verify delivery address")
    public CheckoutPage verifyDeliveryAddress(String title, String firstName, String lastName, String company, String address1, String address2, String city, String state, String zip, String country, String phone) {
        driver.validation().Equals(driver.element().getText(deliveryName), (title + ". " + firstName + " " + lastName), "delivery name is not matched");
        driver.validation().Equals(driver.element().getText(deliveryCompany), company, "delivery company is not matched");
        driver.validation().Equals(driver.element().getText(deliveryAddress1), address1, "delivery address address is not matched");
        driver.validation().Equals(driver.element().getText(deliveryAddress2), address2, "delivery address address is not matched");
        driver.validation().Equals(driver.element().getText(deliveryCityStateZip), (city + " " + state + " " + zip ), "delivery city state zip is not matched");
        driver.validation().Equals(driver.element().getText(deliveryCountry), country, "delivery country is not matched");
        driver.validation().Equals(driver.element().getText(deliveryPhone), phone, "delivery phone is not matched");
        return this;


    }

    @Step("Verify billing address")
    public CheckoutPage verifyBillingAddress(String title, String firstName, String lastName, String company, String address1, String address2, String city, String state, String zip, String country, String phone) {
        driver.validation().Equals(driver.element().getText(deliveryName), (title + ". " + firstName + " " + lastName), "billing name is not matched");
        driver.validation().Equals(driver.element().getText(billingCompany), company, "billing company is not matched");
        driver.validation().Equals(driver.element().getText(deliveryAddress1), address1, "billing address address is not matched");
        driver.validation().Equals(driver.element().getText(billingAddress2), address2, "billing address address is not matched");
        driver.validation().Equals(driver.element().getText(billingCityStatePostcode), (city + " " + state + " " + zip), "billing city state zip is not matched");
        driver.validation().Equals(driver.element().getText(billingCountry), country, "billing country is not matched");
        driver.validation().Equals(driver.element().getText(billingPhone), phone, "billing phone is not matched");
        return this;


    }
}
