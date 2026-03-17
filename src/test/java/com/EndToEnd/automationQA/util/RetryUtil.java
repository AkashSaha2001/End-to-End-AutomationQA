package com.EndToEnd.automationQA.util;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryUtil implements IRetryAnalyzer {
    private int count = 0;
    private static final int MAX_RETRY = 2;

    @Override
    public boolean retry(ITestResult result) {
        if (count < MAX_RETRY) {
            LogUtil.warn("Retrying test: " + result.getName() + " | Attempt: " + (count + 1));
            count++;
            return true;
        }
        return false;
    }
}

// Usage on test: @Test(retryAnalyzer = RetryUtil.class)
