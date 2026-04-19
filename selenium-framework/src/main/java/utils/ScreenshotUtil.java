package utils;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import driver.DriverManager;

public class ScreenshotUtil {

    public static String capture(String testName) {

        try {
            File src = ((TakesScreenshot) DriverManager.getDriver())
                    .getScreenshotAs(OutputType.FILE);

            String path = "reports/screenshots/" + testName + "_" + System.currentTimeMillis() + ".png";

            Files.createDirectories(Paths.get("reports/screenshots"));
            Files.copy(src.toPath(), Paths.get(path));

            return path;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}