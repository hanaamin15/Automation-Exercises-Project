package com.AutomationExercises.utils;

import com.AutomationExercises.utils.DataReader.PropertyReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.FluentWait;

public class WaitManager {

    private WebDriver driver;


    // Constructor to initialize the WebDriver
    public WaitManager(WebDriver driver) {
        this.driver = driver;
    }

    

    public FluentWait<WebDriver> fluentWait() {
        return new FluentWait<>(driver)
                .withTimeout(java.time.Duration.ofSeconds(Long.parseLong(PropertyReader.getProperty("DEFAULT_WAIT"))))
                .pollingEvery(java.time.Duration.ofMillis(500))
                .ignoring(org.openqa.selenium.NoSuchElementException.class);
    }
}
