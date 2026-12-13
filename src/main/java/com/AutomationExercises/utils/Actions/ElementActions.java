package com.AutomationExercises.utils.Actions;

import com.AutomationExercises.utils.Logs.LogsManager;
import com.AutomationExercises.utils.WaitManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import java.io.File;

public class ElementActions {
   private final WebDriver driver;
   private WaitManager waitManager;

    public ElementActions(WebDriver driver) {
        this.driver = driver;
        this.waitManager = new WaitManager(driver);
    }


    // Method to perform click action on an element
    public void click(By locator) {
        waitManager.fluentWait().until(d->
        {
            try {
                WebElement element = d.findElement(locator);
                scrollToElementJS(locator);
                // wait until the element is stable
                element.click();
                LogsManager.info("Element clicked : " + locator);
                return true;

            } catch (Exception e) {
                return false;
            }
        }
        );

    }


    // Method to perform sendKeys action on an element
    public void type (By locator, String text) {
        waitManager.fluentWait().until(d->
        {
            try {
                WebElement element = d.findElement(locator);
                scrollToElementJS(locator);
                element.clear();
                element.sendKeys(text);
                LogsManager.info("Element type : " +text + "into element" + locator);
                return true;
            } catch (Exception e) {
                return false;
            }
        }
        );
    }

    //Hovering over an element
    public ElementActions hover(By locator) {
        waitManager.fluentWait().until(d->
        {
            try {
                WebElement element = d.findElement(locator);
                scrollToElementJS(locator);
                new Actions(d).moveToElement(element).perform();
                LogsManager.info("Hovering over element: " + locator);
                return true;
            } catch (Exception e) {
                return false;
            }
        }
        );
        return this;
    }





    //Getting text
    public String getText(By locator) {
        return waitManager.fluentWait().until(d ->
        {
            try {
                WebElement element = d.findElement(locator);
                scrollToElementJS(locator);
                String msg = element.getText();
                LogsManager.info("text from element: " + locator+  "Text: " + msg);
                return !msg.isEmpty() ? msg : null;

            } catch (Exception e) {
                return null;
            }
        }
        );
    }


    //uploading file
    public void uploadFile(By locator, String filePath) {
        String fileAbsolute = System.getProperty("user.dir") + File.separator+ filePath;
        waitManager.fluentWait().until(d->
                {
                    try {
                        WebElement element = d.findElement(locator);
                        scrollToElementJS(locator);
                        element.sendKeys(fileAbsolute);
                        LogsManager.info("File uploaded : " + fileAbsolute + "to element:" + locator);
                        return true;
                    } catch (Exception e) {
                        return false;
                    }
                }
        );
    }


    //find an element
    public WebElement findElement(By locator) {
        return driver.findElement(locator);
    }

    // function to scroll to an element using js
    public void scrollToElementJS(By locator) {
        WebElement element = driver.findElement(locator);
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("""
                        arguments[0].scrollIntoView({behavior:"auto",block:"center",inline:"center"});""", findElement(locator));

    }

    // Select from dropdown
    public void selectFromDropdown(By locator, String value) {
        waitManager.fluentWait().until(d->
                {
                    try {
                        WebElement element = d.findElement(locator);
                        scrollToElementJS(locator);
                       Select select = new Select(element);
                       select.selectByVisibleText(value);
                        LogsManager.info("Selected value: " + value + " from dropdown: " + locator);
                        return true;
                    } catch (Exception e) {
                        return false;
                    }
                }
        );
    }


    public void checkElementCount(By locator) {
        System.out.println(
                "Locator: " + locator
                        + " | Count: " + driver.findElements(locator).size()
        );
    }



}
