package com.AutomationExercises.pages.components;

import com.AutomationExercises.drivers.GUIDriver;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class PaymentPage {
    private GUIDriver driver;
    public PaymentPage(GUIDriver driver) {
        this.driver = driver;
    }

    //Variables
    private String paymentEndPoint = "/payment";



    //Locators

    private final By nameOnCard =By.name("name_on_card");
    private final By cardNumber = By.name("card_number");
    private final By cardCvc = By.name("cvc");
    private final By cardMonthExpiration = By.name("expiry_month");
    private final By cardYearExpiration = By.name("expiry_year");
    private final By payButton = By.id("submit");
    private final By paymentSuccessMessage = By.xpath("//b[normalize-space()='Order Placed!']");
    private final By downloadInvoiceButton = By.xpath("//a[contains(@href,'/download_invoice/') and normalize-space()='Download Invoice']");



    //Actions

    @Step("Fill card info")
    public PaymentPage fillCardInfo(String nameOnCard, String cardNumber, String cardCVC, String cardMonthExpiration, String cardYearExpiration) {
        driver.element().type(this.nameOnCard, nameOnCard);
        driver.element().type(this.cardNumber, cardNumber);
        driver.element().type(this.cardCvc, cardCVC);
        driver.element().type(this.cardMonthExpiration, cardMonthExpiration);
        driver.element().type(this.cardYearExpiration, cardYearExpiration);
        driver.element().click(payButton);
        return this;
    }


    @Step("click on download invoice button")
    public PaymentPage clickDownloadInvoiceButton() {
        driver.element().click(downloadInvoiceButton);
        return this;
    }




    //Validations
    @Step("verify payment success message")
    public PaymentPage verifyPaymentSuccessMessage(String expectedMessage) {
        driver.verification().Equals(driver.element().getText(paymentSuccessMessage),expectedMessage,"payment success message doesn't match");
        return this;
    }

    public PaymentPage verifyDownloadedFile(String invoiceName) {
        driver.verification().assertFileExists(invoiceName , "file is not existed");
        return this;
    }
}
