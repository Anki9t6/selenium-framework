package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import driver.DriverManager;

public class InventoryPage {
	WebDriver driver;

    By addToCartBtns = By.xpath("//button[contains(text(),'Add to cart')]");

    public InventoryPage() {
    	this.driver = DriverManager.getDriver();
    }


    public void addItemToCart() {
        driver.findElements(addToCartBtns).get(0).click();
    }

}
