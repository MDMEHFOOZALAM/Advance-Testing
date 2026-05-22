package com.ecommerce.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.ecommerce.base.BaseTest;
import com.ecommerce.utils.ExtentReportManager;
import com.ecommerce.utils.ScreenshotUtils;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * TestListener listens to test events (start, success, failure) and updates
 * the Extent Report accordingly. It also captures a screenshot when a UI test fails.
 */
public class TestListener implements ITestListener {

    private ExtentReports extent = ExtentReportManager.initReport();
    private static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        // Create a new test entry in the report when a test starts
        ExtentTest test = extent.createTest(result.getMethod().getMethodName());
        extentTest.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        // Log a pass message in the report
        extentTest.get().log(Status.PASS, "Test Passed: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        // Log the failure reason in the report
        extentTest.get().log(Status.FAIL, "Test Failed: " + result.getMethod().getMethodName());
        extentTest.get().log(Status.FAIL, result.getThrowable());

        // We only want to take a screenshot for UI tests.
        // We get the current test class instance to check if it has a WebDriver.
        Object testClass = result.getInstance();

        if (testClass instanceof BaseTest) {
            WebDriver driver = ((BaseTest) testClass).getDriver();
            if (driver != null) {
                // Take the screenshot and get its path
                String screenshotPath = ScreenshotUtils.takeScreenshot(driver, result.getMethod().getMethodName());
                // Attach the screenshot to the HTML report
                extentTest.get().addScreenCaptureFromPath(screenshotPath);
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        // Log the skip status in the report
        extentTest.get().log(Status.SKIP, "Test Skipped: " + result.getMethod().getMethodName());
    }

    @Override
    public void onFinish(ITestContext context) {
        // Important: flush() finalizes and writes the report to the HTML file
        if (extent != null) {
            extent.flush();
        }
    }
}
