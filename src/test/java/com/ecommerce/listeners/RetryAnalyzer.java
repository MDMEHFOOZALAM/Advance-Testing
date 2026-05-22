package com.ecommerce.listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

/**
 * RetryAnalyzer handles retrying test cases that fail.
 * Sometimes tests fail due to temporary network issues or slow loading times (flaky tests).
 * This class automatically runs them again up to a specified limit.
 */
public class RetryAnalyzer implements IRetryAnalyzer {

    // Number of times we have tried
    private int count = 0;

    // Maximum number of times to retry a failed test
    private static final int MAX_RETRY_COUNT = 2;

    /**
     * This method is called by TestNG whenever a test fails.
     * If it returns true, the test is retried. If false, the test is marked as failed.
     *
     * @param result Contains the status and details of the executed test
     * @return boolean indicating whether to retry the test
     */
    @Override
    public boolean retry(ITestResult result) {
        if (count < MAX_RETRY_COUNT) {
            count++;
            return true; // Retry the test
        }
        return false; // Stop retrying
    }
}
