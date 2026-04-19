package utils;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;



import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.events.WebDriverListener;

public class SeleniumListener implements WebDriverListener {
    @Override
    public void beforeClick(WebElement element) {
        ReportLogger.info("Clicking on element: " + element);
    }

    @Override
    public void afterClick(WebElement element) {
        ReportLogger.pass("Clicked successfully");
    }

    @Override
    public void afterSendKeys(WebElement element, CharSequence... keysToSend) {
        ReportLogger.info("Entered value: " + String.join("", keysToSend));
    }

    @Override
    public void afterClear(WebElement element) {
        ReportLogger.info("Cleared field");
    }

   

    @Override
    public void afterGetText(WebElement element, String result) {
        ReportLogger.info("Text fetched: " + result);
    }

   
    @Override
    public void onError(Object target, Method method, Object[] args, InvocationTargetException e) {
        ReportLogger.fail("Exception: " + e.getCause());
    }
}