package utils;

import com.aventstack.extentreports.ExtentTest;

public class ReportLogger {

    public static void info(String message) {
        ExtentManager.getTest().info(message);
    }

    public static void pass(String message) {
        ExtentManager.getTest().pass(message);
    }

    public static ExtentTest fail(String message) {
        return ExtentManager.getTest().fail(message);
    }

    public static void skip(String message) {
        ExtentManager.getTest().skip(message);
    }
    
}