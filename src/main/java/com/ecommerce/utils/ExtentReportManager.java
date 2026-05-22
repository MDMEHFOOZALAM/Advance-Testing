package com.ecommerce.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * ExtentReportManager initializes and configures the HTML report generation.
 * Extent Reports are visually appealing HTML reports that show test results (Pass/Fail/Skip).
 */
public class ExtentReportManager {

    private static ExtentReports extentReports;

    /**
     * Initializes the ExtentReports instance. It creates an HTML file in the "reports" folder.
     * We add a timestamp to the file name so previous reports are not overwritten.
     *
     * @return Initialized ExtentReports instance
     */
    public static ExtentReports initReport() {
        if (extentReports == null) {
            // Create a timestamp for the report name
            String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
            String reportName = "Test-Report-" + timeStamp + ".html";
            String reportPath = System.getProperty("user.dir") + "/reports/" + reportName;

            // SparkReporter is the HTML generator for Extent Reports
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);

            // Configure the report's look and feel
            sparkReporter.config().setDocumentTitle("E-Commerce Automation Report");
            sparkReporter.config().setReportName("Functional UI & API Test Automation");
            sparkReporter.config().setTheme(Theme.DARK); // Use Dark theme for professional look

            // Attach the reporter to the main ExtentReports object
            extentReports = new ExtentReports();
            extentReports.attachReporter(sparkReporter);

            // Add some system information to the report for context
            extentReports.setSystemInfo("Application", "E-Commerce Web & API");
            extentReports.setSystemInfo("Operating System", System.getProperty("os.name"));
            extentReports.setSystemInfo("Java Version", System.getProperty("java.version"));
            extentReports.setSystemInfo("Environment", "QA");
            extentReports.setSystemInfo("Tester", "Senior SDET Architect");
        }
        return extentReports;
    }
}
