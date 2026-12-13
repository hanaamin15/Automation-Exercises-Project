
package com.AutomationExercises.drivers;

import com.AutomationExercises.Validations.Validation;
import com.AutomationExercises.Validations.Verification;
import com.AutomationExercises.utils.Actions.AlertActions;
import com.AutomationExercises.utils.Actions.BrowserActions;
import com.AutomationExercises.utils.Actions.ElementActions;
import com.AutomationExercises.utils.Actions.FrameActions;
import com.AutomationExercises.utils.DataReader.PropertyReader;
import com.AutomationExercises.utils.Logs.LogsManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ThreadGuard;

public class GUIDriver {

    private final String browser = PropertyReader.getProperty("browserType");
    ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    public GUIDriver() {
        LogsManager.info("Initializing GUIDriver with browser : " + browser);
        Browser browserType = Browser.valueOf(browser.toUpperCase());
        LogsManager.info("Browser type: " + browserType);
        AbstractDriver abstractDriver = browserType.getDriverFactory();
        WebDriver driver = ThreadGuard.protect(abstractDriver.createDriver());
        driverThreadLocal.set(driver);
    }

    public ElementActions element(){
        return new ElementActions(get());
    }

    public BrowserActions browser(){
        return new BrowserActions(get());
    }

    public FrameActions frame(){
        return new FrameActions(get());
    }

    public AlertActions alert(){
        return new AlertActions(get());
    }

    //soft assertion
    public Validation validation(){
        return new Validation(get());
    }

    //hard assertion
    public Verification verification(){
        return new Verification(get());
    }

    public WebDriver get() {
        return driverThreadLocal.get();
    }
}
