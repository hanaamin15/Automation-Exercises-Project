package com.AutomationExercises.Media;

import com.AutomationExercises.utils.Logs.LogsManager;
import com.AutomationExercises.utils.Report.AllureAttachmentManager;
import com.AutomationExercises.utils.TimeManager;
import io.qameta.allure.Allure;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;

public class ScreenshotManager {

    public static final String SCREENSHOTS_PATH = "test-output/Screenshots/";


    // take full page screenshot
    public static void takeFullPageScreenshot(WebDriver driver, String screenshotName) {
        try {
            // Capture screenshot using TakeScreenshot
            File screenshotSrc = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            //Save screenshot to file
            File screenshotFile = new File(SCREENSHOTS_PATH + screenshotName + TimeManager.getTimeStamp() + ".png");
            FileUtils.copyFile(screenshotSrc, screenshotFile);


            AllureAttachmentManager.attachScreenshot(screenshotName,screenshotFile.getAbsolutePath());

            
            LogsManager.info("Capturing screenshot succeeded");

        } catch (Exception e) {
            LogsManager.error("ScreenshotManager takeFullPageScreenshot failed" + e.getMessage());
        }

        // take screenshot of specific element

    }

    public static void takeElementScreenshot(WebDriver driver,  By elementSelector) {
        try {
            // Capture screenshot using TakeScreenshot
            String ariaName = driver.findElement(elementSelector).getAccessibleName();
            File screenshotSrc = driver.findElement(elementSelector).getScreenshotAs(OutputType.FILE);

            //Save screenshot to file
            File screenshotFile = new File("test-output/Screenshots/" + ariaName+ TimeManager.getTimeStamp() + ".png");
            FileUtils.copyFile(screenshotSrc, screenshotFile);

            //TODO : Attach the screenshot to allure

            LogsManager.info("Capturing screenshot succeeded");


        } catch (Exception e) {
            LogsManager.error("ScreenshotManager takeElementScreenshot failed" + e.getMessage());
        }

    }
}
