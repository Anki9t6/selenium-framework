package tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import driver.DriverManager;
import pages.CartPage;
import pages.InventoryPage;
import pages.LoginPage;

public class CartTest extends BaseTest{
	
	@Test
	public void TC_007_verifyCartNavigation() throws IOException {
		  
		LoginPage login = new LoginPage();
    	CartPage cart = new CartPage();
	     
	    login.login("standard_user", "secret_sauce");

	    cart.openCart();

	    Assert.assertTrue(
	        DriverManager.getDriver().getCurrentUrl().contains("cart"),
	        "Cart page not opened"
	    );
	}
	@Test
	public void TC_019_emptyCartCheckout() throws IOException {
  
		LoginPage login = new LoginPage();
    	CartPage cart = new CartPage();
	    login.login("standard_user", "secret_sauce");

	    cart.openCart();
	    cart.checkout();

	    Assert.assertTrue(
	        DriverManager.getDriver().getPageSource().contains("error"),
	        "Error not shown for empty cart"
	    );
	}
	@Test
	public void TC_020_removeAllItems() throws IOException, InterruptedException {
		LoginPage login = new LoginPage();
    	CartPage cart = new CartPage();
    	InventoryPage inventory = new InventoryPage();
	    login.login("standard_user", "secret_sauce");

	    inventory.addItemToCart();
	  
	   // inventory.addItemToCart();
	   
	    cart.openCart();
	 
	    cart.removeAll();
	
	    Assert.assertEquals(cart.getCartItemCount(), 0, "Cart not empty");
	}
}
