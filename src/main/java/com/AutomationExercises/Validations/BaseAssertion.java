package com.AutomationExercises.Validations;

import com.AutomationExercises.FileUtils;
import com.AutomationExercises.utils.Actions.ElementActions;
import com.AutomationExercises.utils.WaitManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public abstract class BaseAssertion {
    protected  WebDriver driver;
    protected  WaitManager waitManager;
    protected ElementActions elementActions;
    protected BaseAssertion() {

    }

    protected BaseAssertion(WebDriver driver){
        this.driver = driver;
        this.waitManager = new WaitManager(driver);
        this.elementActions = new ElementActions(driver);
    }

    protected abstract void assertTrue(boolean condition, String message);
    protected abstract void assertFalse(boolean condition, String message);
    protected abstract void assertEquals(String actual, String expected, String message);


    public void Equals(String actual, String expected, String message) {
        assertEquals(actual, expected, message);
    }

    public void isElementVisible(By locator) {
       boolean flag = waitManager.fluentWait().until(driver1->{
            try {
                driver1.findElement(locator).isDisplayed();
                return true;

            } catch (Exception e){
                return false;
            }

        });

        assertTrue(flag, "Element is not visible" + locator);
    }

    // verify page url
    public void assertPageUrl(String expectedUrl) {
        String actualUrl = driver.getCurrentUrl();
        assertEquals(expectedUrl, actualUrl, "Page URL doesn't match expected : " +expectedUrl);
    }

    //verify page title
    public void assertPageTitle(String expectedTitle) {
        String actualTitle = driver.getTitle();
        assertEquals(actualTitle, expectedTitle, "Page title doesn't match expected : " +expectedTitle);
    }

    //verify that file exists
    public void assertFileExists(String fileName , String message) {
        waitManager.fluentWait().until(
                d->FileUtils.ifFileExists(fileName)
        );
        assertTrue(FileUtils.ifFileExists(fileName), message);
    }
}
