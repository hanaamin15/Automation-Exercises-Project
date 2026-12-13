package com.AutomationExercises.tests;

import com.AutomationExercises.drivers.GUIDriver;
import com.AutomationExercises.drivers.WebDriverProvider;
import com.AutomationExercises.listeners.TestNGListeners;
import com.AutomationExercises.utils.DataReader.JsonReader;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;

@Listeners(TestNGListeners.class)
public class BaseTest implements WebDriverProvider {
    protected GUIDriver driver;
    protected JsonReader testData;

    @BeforeClass
    protected void preCondition() {
        testData = new JsonReader("register-data");

    }


    @Override
    public WebDriver getWebDriver() {
        return driver.get();
    }
}
