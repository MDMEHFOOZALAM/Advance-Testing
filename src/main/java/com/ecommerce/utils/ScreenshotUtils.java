package com.ecommerce.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * ScreenshotUtils provides a method to capture and save a screenshot
 * of the browser whenever a test fails.
 */
public class ScreenshotUtils {

    /**
     * Captures a screenshot and saves it to the "screenshots" folder.
     *
     * @param driver   WebDriver instance
     * @param testName The name of the test that failed (used for file naming)
     * @return The absolute path of the saved screenshot file, so we can attach it to reports
     */
    public static String takeScreenshot(WebDriver driver, String testName) {
        // Generate a timestamp so screenshots don't overwrite each other
        String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());

        // Convert the driver to TakesScreenshot interface
        TakesScreenshot takesScreenshot = (TakesScreenshot) driver;

        // Capture screenshot as a temporary File object
        File source = takesScreenshot.getScreenshotAs(OutputType.FILE);

        // Define where we want to save the screenshot
        String destinationPath = System.getProperty("user.dir") + "/screenshots/" + testName + "_" + timeStamp + ".png";
        File finalDestination = new File(destinationPath);

        try {
            // Copy the temporary file to the final destination
            FileUtils.copyFile(source, finalDestination);
        } catch (IOException e) {
            System.err.println("Failed to save screenshot: " + e.getMessage());
        }

        return destinationPath;
    }
}
