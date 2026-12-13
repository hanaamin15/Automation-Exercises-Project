package com.AutomationExercises.utils.Actions;

import com.AutomationExercises.utils.Logs.LogsManager;
import com.AutomationExercises.utils.WaitManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FrameActions {
    private final WebDriver driver;
    private final WaitManager waitManager;
    public FrameActions(WebDriver drive) {
        this.driver = drive;
        this.waitManager = new WaitManager(drive);
    }

    //Switch to frame by index
    public void switchToFrameByIndex(int index) {
        waitManager.fluentWait().until(d->{
            try {
                d.switchTo().frame(index);
                LogsManager.info("Switch to the frame by index: " + index);
                return true;
            } catch (Exception e){
                return false;
            }
        });
    }

    // Switch to frame by name or ID
    public void switchToFrameByNameOrId(String nameOrId) {
        waitManager.fluentWait().until(d->{
            try {
                d.switchTo().frame(nameOrId);
                LogsManager.info("Switch to the frame by name or id: " + nameOrId);
                return true;
            } catch (Exception e){
                return false;
            }
        });
    }

    // Switch to a frame by WebElement
    public void switchToFrameByElement(By frameLocator) {
        waitManager.fluentWait().until(d->{
            try {
                d.switchTo().frame(d.findElement(frameLocator));
                LogsManager.info("Switch to the frame by element: " + frameLocator);
                return true;
            } catch (Exception e){
                return false;
            }
        });
    }

    // Switch to default content
    public void switchToDefaultContent(){
        waitManager.fluentWait().until(d->{
            try {
                d.switchTo().defaultContent();
                LogsManager.info("Switch to the default content");
                return true;
            } catch (Exception e){
                return false;
            }
        });
    }
    }









