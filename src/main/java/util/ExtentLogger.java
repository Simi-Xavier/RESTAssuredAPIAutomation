package util;

import com.aventstack.extentreports.*;
import org.testng.ITestResult;

public class ExtentLogger {

    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    public static void createTest(String testName) {
        ExtentTest extentTest =
                ExtentManager.getInstance().createTest(testName);
        test.set(extentTest);
    }

    public static ExtentTest getTest() {
        return test.get();
    }

    public static void info(String message) {
        getTest().info(message);
    }

    public static void pass(String message) {
        getTest().pass(message);
    }

    public static void fail(String message) {
        getTest().fail(message);
    }

    public static void logRequest(String method, String url, String body) {

        String requestLog =
                "<b>Request Method:</b> " + method + "<br>" +
                "<b>URL:</b> " + url + "<br>" +
                "<b>Body:</b><pre>" + body + "</pre>";

        getTest().info(requestLog);
    }

    public static void logResponse(int statusCode, String responseBody) {

        String responseLog =
                "<b>Status Code:</b> " + statusCode + "<br>" +
                "<b>Response:</b><pre>" + responseBody + "</pre>";

        getTest().info(responseLog);
    }

    public static void logResult(ITestResult result) {

        if (result.getStatus() == ITestResult.FAILURE) {
            getTest().fail(result.getThrowable());
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            getTest().pass("Test Passed");
        } else {
            getTest().skip("Test Skipped");
        }
    }

    public static void flushReport() {
        ExtentManager.getInstance().flush();
    }
}
