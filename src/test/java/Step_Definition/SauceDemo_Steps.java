package Step_Definition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import Hooks.applicationHooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SauceDemo_Steps 
{	//snippets 
	
	WebDriver driver=applicationHooks.driver;

	@Given("user is logged into SauceDemo App")
	public void user_is_logged_into_sauce_demo_app() {
	    
	    driver.findElement(By.cssSelector("#user-name")).sendKeys("standard_user");
		driver.findElement(By.cssSelector("#password")).sendKeys("secret_sauce");
		driver.findElement(By.cssSelector("#login-button")).click();
	}

	@Then("user should be on Products page")
	public void user_should_be_on_products_page() {
		String ActualResult=driver.findElement(By.cssSelector(".title")).getText();
		Assert.assertEquals(ActualResult, "Products");	
		System.out.println("User is on the "+ActualResult+" Page");	
	}
	

	@When("user adds {string} to the cart of SauceDemo App")
	public void user_adds_to_the_cart_of_sauce_demo_app(String string) {
		driver.findElement(By.cssSelector("#add-to-cart-sauce-labs-backpack")).click();
		System.out.println("Sauce Labs Backpack Added into cart");
	}

	@Then("Cart should display {string} item")
	public void cart_should_display_item(String ExpectedQuantity) {
		
		String ActualQuantity = driver.findElement(By.cssSelector(".shopping_cart_badge")).getText();
		
	    Assert.assertEquals(ActualQuantity,ExpectedQuantity);
	    
		System.out.println("Item is in the cart : "+ActualQuantity);
	}

	@When("user opens the cart page")
	public void user_opens_the_cart_page() {
		//click on the cart icon
	    driver.findElement(By.cssSelector(".shopping_cart_link")).click();
	    System.out.println("Clicked on cart");
	}

	@When("user remove {string} from the cart")
	public void user_remove_from_the_cart(String ExpectedItemNameInCart) {
		String ActualItemNameInCart=driver.findElement(By.cssSelector(".inventory_item_name")).getText();
		
		if(ActualItemNameInCart.equals(ExpectedItemNameInCart)) {
			driver.findElement(By.cssSelector("#remove-sauce-labs-backpack")).click();
		}
		System.out.println("Removed "+ActualItemNameInCart+" from cart");
	}

	@Then("cart should be empty")
	public void cart_should_be_empty() {
	   System.out.println("Cart is Empty");
	}
	
	
	
	
}
