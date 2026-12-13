package com.AutomationExercises.Validations;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;

// Hard Assertions
public class Verification extends BaseAssertion{
    public Verification() {
        super();
    }

    public Verification(WebDriver driver) {
        super(driver);
    }

    @Override
    protected void assertTrue(boolean condition, String message) {
        Assert.assertTrue(message, condition);
    }

    @Override
    protected void assertFalse(boolean condition, String message) {
        Assert.assertFalse(message, condition);

    }

    @Override
    protected void assertEquals(String actual, String expected, String message) {
        Assert.assertEquals(message, expected, actual);
    }


}
