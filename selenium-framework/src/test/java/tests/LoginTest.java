package tests;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import driver.DriverManager;
import pages.LoginPage;
import utils.TestDataProvider;

public class LoginTest extends BaseTest {

  /*@Test
    public void loginTest() {

        LoginPage login = new LoginPage();
        login.login("standard_user", "secret_sauce");

        // Assertion
        Assert.assertTrue(DriverManager.getDriver().getCurrentUrl().contains("inventory"));
        
    }*/
  @Test(dataProvider = "loginData", dataProviderClass = TestDataProvider.class)
  public void loginTest(String tcid, String testCase, String username, String password) throws IOException {

      // 🔥 Console + Report logging
      System.out.println("Running TC: " + tcid + " | " + testCase);

     

      LoginPage login = new LoginPage();
      login.login(username, password);
   
      // Assertion (valid login)
      Assert.assertTrue(DriverManager.getDriver()
              .getCurrentUrl().contains("inventory"));
      
  }
}
