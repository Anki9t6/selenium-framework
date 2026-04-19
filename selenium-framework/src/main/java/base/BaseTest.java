package base;

import java.lang.reflect.Method;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import driver.DriverManager;
import utils.ConfigReader;
import utils.ExtentManager;
import utils.ReportLogger;
import utils.ScreenshotUtil;

public class BaseTest {
	String url = ConfigReader.get("base.url");
	String browser = ConfigReader.get("browser");
    @BeforeMethod
    public void setUp() {
        DriverManager.initDriver(browser);
        DriverManager.getDriver().get(url);
    }

 
    @BeforeSuite
    public void setupReport() {
        ExtentManager.initReport();
    }
    @AfterMethod
    public void tearDown(ITestResult result) {

        if (result.getStatus() == ITestResult.SUCCESS) {
            ReportLogger.pass("Test Passed");
           
        }

        else if (result.getStatus() == ITestResult.FAILURE) {

           // String path = ScreenshotUtil.capture(result.getName());
        	String path = ScreenshotUtil.capture(browser + "_" + result.getName());
            ReportLogger.fail("Test Failed: " + result.getThrowable())
                    .addScreenCaptureFromPath(path);
        }

        else if (result.getStatus() == ITestResult.SKIP) {
            ReportLogger.info("Test Skipped: " + result.getName());
        }

        DriverManager.quitDriver();
    }
    @BeforeMethod
    public void setup(Method method) {
        ExtentManager.createTest(method.getName()+" ddd");
    }
   
    @AfterSuite
    public void tearDownReport() {
        ExtentManager.flushReport();
    }
}