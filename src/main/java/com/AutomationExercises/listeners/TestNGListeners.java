package com.AutomationExercises.listeners;

import com.AutomationExercises.FileUtils;
import com.AutomationExercises.Media.ScreenRecordManager;
import com.AutomationExercises.Media.ScreenshotManager;
import com.AutomationExercises.Validations.Validation;
import com.AutomationExercises.drivers.UITest;
import com.AutomationExercises.drivers.WebDriverProvider;
import com.AutomationExercises.utils.DataReader.PropertyReader;
import com.AutomationExercises.utils.Logs.LogsManager;
import com.AutomationExercises.utils.Report.AllureAttachmentManager;
import com.AutomationExercises.utils.Report.AllureConstants;
import com.AutomationExercises.utils.Report.AllureEnvironmentManager;
import com.AutomationExercises.utils.Report.AllureReportGenerator;
import org.openqa.selenium.WebDriver;
import org.testng.*;

import java.io.File;

public class TestNGListeners implements IExecutionListener, IInvokedMethodListener, ITestListener {
    public void onExecutionStart(){
        LogsManager.info("Test Execution started");
        cleanTestOutputDirectories();
        LogsManager.info("Directories cleaned");
        createTestOutputDirectories();
        LogsManager.info("Directories created");
        PropertyReader.loadProperties();
        LogsManager.info("Properties file loaded");
        AllureEnvironmentManager.setEnvironmentVariables();
        LogsManager.info("Allure Environment variables set");


    }

    public void onExecutionFinish(){
        AllureReportGenerator.generateReports(false);
        AllureReportGenerator.copyHistory();
        AllureReportGenerator.generateReports(true);
        AllureReportGenerator.openReport(AllureReportGenerator.renameReport());
        LogsManager.info("Test Execution finished");

    }

    public void beforeInvocation(IInvokedMethod method, ITestResult testResult){
        if(method.isTestMethod()){
            if(testResult.getInstance()instanceof UITest)
            {
                ScreenRecordManager.startRecording();
            }

            LogsManager.info("Test Case" +testResult.getName() + "started");
        }

    }

    public void afterInvocation(IInvokedMethod method, ITestResult testResult){
        WebDriver driver = null;
        if(method.isTestMethod()){
            if(testResult.getInstance().getClass().isAnnotationPresent(UITest.class))
            {
                ScreenRecordManager.stopRecording(testResult.getName());
                if(testResult.getInstance() instanceof WebDriverProvider provider){
                    driver = provider.getWebDriver();
                }
                switch (testResult.getStatus()){
                    case ITestResult.SUCCESS -> ScreenshotManager.takeFullPageScreenshot(driver,"passed-" +testResult.getName());
                    case ITestResult.FAILURE -> ScreenshotManager.takeFullPageScreenshot(driver, "failed-" +testResult.getName());
                    case ITestResult.SKIP -> ScreenshotManager.takeFullPageScreenshot(driver, "skipped-" +testResult.getName());
            }
                AllureAttachmentManager.attachRecords(testResult.getName());
            }

            Validation.assertAll(testResult);
            AllureAttachmentManager.attachLogs();


        }


    }



    public void onTestSuccess(ITestResult result){
        LogsManager.info("Test Case" +result.getName() + " Passed");

    }

    public void onTestFailure(ITestResult result){
        LogsManager.info("Test Case" +result.getName() + " Failed");

    }

    public void onTestSkipped(ITestResult result){
        LogsManager.info("Test Case" +result.getName() + " Skipped");
    }


    // cleaning and creating dirs  clean: (Logs . screenshots , recordings , allure-results)

    private void cleanTestOutputDirectories(){
        FileUtils.cleanDirectory(AllureConstants.RESULTS_FOLDER.toFile());
        FileUtils.cleanDirectory(new File(ScreenshotManager.SCREENSHOTS_PATH));
        FileUtils.cleanDirectory(new File(ScreenRecordManager.RECORDINGS_PATH));
        FileUtils.cleanDirectory(new File("src/test/resources/downloads/"));
        FileUtils.forceDeleteFile(new File(LogsManager.LOGS_PATH+ File.separator + "test.log"));


    }

    private void createTestOutputDirectories(){
        FileUtils.createDirectory(ScreenshotManager.SCREENSHOTS_PATH);
        FileUtils.cleanDirectory(new File(ScreenRecordManager.RECORDINGS_PATH));
        FileUtils.createDirectory("src/test/resources/downloads/");

    }



}
