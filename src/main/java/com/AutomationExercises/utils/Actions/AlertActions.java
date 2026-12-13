package com.AutomationExercises.utils.Actions;

import com.AutomationExercises.utils.Logs.LogsManager;
import com.AutomationExercises.utils.WaitManager;
import org.openqa.selenium.WebDriver;

public class AlertActions {
    private final WebDriver driver;
    private final WaitManager waitManager;
    public AlertActions(WebDriver driver){
        this.driver = driver;
        this.waitManager = new WaitManager(driver);
    }

    // Accept the alert
    public void acceptAlert(){
        waitManager.fluentWait().until(d->
        {
            try {
                d.switchTo().alert().accept();
                return true;

            } catch (Exception e){
                LogsManager.error("Error while waiting for alert to accept");
                return false;
            }
        }
        );
    }

    //Dismiss alert
    public void dismissAlert(){
        waitManager.fluentWait().until(d->
                {
                    try {
                        d.switchTo().alert().dismiss();
                        return true;

                    } catch (Exception e){
                        LogsManager.error("Error while waiting for dismiss alert to accept");
                        return false;
                    }
                }
        );
    }

    //Get text from alert
    public void getAlertText(){
        waitManager.fluentWait().until(d->
                {
                    try {
                        String text = d.switchTo().alert().getText();
                       return ! text.isEmpty() ? text :null;

                    } catch (Exception e){
                        LogsManager.error("Error while waiting for alert get text");
                        return false;
                    }
                }
        );
    }

    // Set the text in the alert
    public void setAlertText(String text){
        waitManager.fluentWait().until(d->
                {
                    try {
                        d.switchTo().alert().sendKeys(text);
                        return true;

                    } catch (Exception e){
                        LogsManager.error("Error while waiting for alert set text");
                        return false;
                    }
                }
        );
    }
    }





