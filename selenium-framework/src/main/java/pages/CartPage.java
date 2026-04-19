package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import driver.DriverManager;

public class CartPage {


    WebDriver driver;

    public CartPage() {
        this.driver = DriverManager.getDriver();
    }

    By cartIcon = By.className("shopping_cart_link");
    By cartItems = By.className("cart_item");
    By checkoutBtn = By.id("checkout");
    By removeBtns = By.xpath("//button[text()='Remove']");

    

    public void openCart() {
        driver.findElement(cartIcon).click();
    }

    public int getCartItemCount() {
        return driver.findElements(cartItems).size();
    }

    public void checkout() {
        driver.findElement(checkoutBtn).click();
    }

    public void removeAll() {
        List<WebElement> removeList = driver.findElements(removeBtns);

        for (WebElement btn : removeList) {
            btn.click();
        }
    }

    }
