package com.AutomationExercises.pages.components;

import com.AutomationExercises.drivers.GUIDriver;
import com.AutomationExercises.utils.DataReader.PropertyReader;
import com.AutomationExercises.utils.Logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class ProductsPage {
    private final GUIDriver driver;
    public NavigationBarComponent navigationBarComponent;

    public ProductsPage(GUIDriver driver) {
        this.driver = driver;
        this.navigationBarComponent = new NavigationBarComponent(driver);
    }

    //variables
    private String productPage = "/products";

    //Locators
    private final By searchField = By.id("search_product");
    private final By searchButton = By.id("submit_search");
    private final By itemAddedLabel = By.cssSelector("p.text-center");  // successfully added to your cart when adding an item to the cart
    private final By viewCartButton = By.xpath("//u[text()='View Cart']");  // view cart button after adding an item to the cart
    private final By continueShoppingButton = By.cssSelector("button.close-modal");  // continue shopping button after adding an item to the cart

    //Dynamic Locators to get any product name in the products page
    private By productName(String productName) {
        return By.xpath("//p[normalize-space()='" + productName + "']");
    }

    //Dynamic Locators to get any product price in the products page using the product name
    private By productPrice(String productName) {
        return By.xpath("//div[@class='overlay-content']/p[.='" + productName + "'] //preceding-sibling::h2");
    }

    //Dynamic locator to hover over any product in the products page using the product name
    private By hoverOverProduct(String productName) {
        return By.xpath(String.format(
                "//div[@class='product-image-wrapper'][.//p[contains(.,'%s')]]",
                productName
        ));
    }

    //Dynamic Locators to add any product to cart in the products page using the product name
    private By addToCartButton(String productName) {
        return By.xpath(String.format(
                "//div[@class='product-image-wrapper'][.//p[contains(.,'%s')]]//div[@class='product-overlay']//a[contains(@class,'add-to-cart')]",
                productName
        ));
    }

    //Dynamic Locators to view any product in the products page using the product name
    private By viewProduct(String productName) {
        return By.xpath("//p[.='" + productName + "'] //following::div[@class='choose'][1]");
    }







    //Actions
    @Step("Navigate to Products page")
    public ProductsPage navigate() {
        driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb") + productPage);
        return this;
    }

    @Step("Search for product: {productName}")
    public ProductsPage searchProduct(String productName) {
        driver.element().type(searchField, productName);
        driver.element().click(searchButton);
        return this;
    }

    @Step("Click on Add to Cart button for product: {productName}")
    public ProductsPage clickAddToCart(String productName) {
        driver.element().hover(hoverOverProduct(productName))
                .click(addToCartButton(productName));
        return this;
    }

    @Step("Click on View product button for product: {productName}")
    public ProductDetailsPage clickViewProduct(String productName) {
        driver.element().click(viewProduct(productName));
        return new ProductDetailsPage(driver);
    }

    @Step("Click on View Cart button")
    public CartPage clickOnViewCart() {
        driver.element().click(viewCartButton);
        return new CartPage(driver);
    }

    @Step("Click on Continue Shopping button")
    public ProductsPage clickOnContinueShopping() {
        driver.element().click(continueShoppingButton);
        return this;
    }

    public ProductsPage hoverOverProductAction(String productName) {
        driver.element().hover(hoverOverProduct(productName));
        return this;
    }


    //Validations
    @Step("Validate product details for product: {productName} with price: {productPrice}")
    public ProductsPage validateProductDetails(String productName , String productPrice) {
        String actualProductName = driver.element().hover(productName(productName)).getText(productName(productName));
        String actualProductPrice = driver.element().hover(productName(productName)).getText(productPrice(productName));
        LogsManager.info("Validating product details for product: " + actualProductName + " with price: " + actualProductPrice);
        driver.validation().Equals(actualProductName,productName,"Product name doesn't match");
        driver.validation().Equals(actualProductPrice,productPrice,"Product price doesn't match");
        return this;

    }


    @Step("Validate item added label contains:{expectedText}")
    public ProductsPage validateItemAddedLabel(String expectedText) {
        String actualText = driver.element().getText(itemAddedLabel);
        LogsManager.info("Validating item added label: " + actualText);
        driver.verification().Equals(actualText,expectedText,"item added label doesn't match expected text");
        return this;
    }









}

