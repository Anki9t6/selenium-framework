package pages;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import driver.DriverManager;

public class LoginPage {

    WebDriver driver;

    public LoginPage() {
        this.driver = DriverManager.getDriver();
    }

    By username = By.id("user-name");
    By password = By.id("password");
    By loginBtn = By.id("login-button");

    public void enterUsername(String user) {
        driver.findElement(username).sendKeys(user);
    }

    public void enterPassword(String pass) {
        driver.findElement(password).sendKeys(pass);
    }

    public void clickLogin() {
        driver.findElement(loginBtn).click();
    }

    public void login(String user, String pass) throws IOException {
        enterUsername(user);
        enterPassword(pass);
        clickLogin();
   
}}