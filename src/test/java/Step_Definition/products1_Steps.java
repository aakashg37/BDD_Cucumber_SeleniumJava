package Step_Definition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class products1_Steps 
{

	WebDriver driver;
	
	@Given("user is logged into SauceDemo app")
	public void user_is_logged_into_sauce_demo_app() {
		driver=new ChromeDriver();
	    driver.get("https://www.saucedemo.com/");
	    driver.manage().window().maximize();
	    
	    driver.findElement(By.cssSelector("#user-name")).sendKeys("standard_user");
		driver.findElement(By.cssSelector("#password")).sendKeys("secret_sauce");
		driver.findElement(By.cssSelector("#login-button")).click();
	}

	@Given("user is on product page")
	public void user_is_on_product_page() {
		String ActualResult=driver.findElement(By.cssSelector(".title")).getText();
		Assert.assertEquals(ActualResult, "Products");	
		System.out.println("User is on the "+ActualResult+" Page");				
	}

	@When("user adds {string} into the cart of SauceDemo App")
	public void user_adds_into_the_cart_of_sauce_demo_app(String Item) {
	    
		if(Item.equals("Sauce Labs Backpack")) {
			driver.findElement(By.cssSelector("#add-to-cart-sauce-labs-backpack")).click();
			System.out.println("Sauce Labs Backpack Added into cart");
		}
		else if(Item.equals("Sauce Labs Bike Light")) {
			driver.findElement(By.cssSelector("#add-to-cart-sauce-labs-bike-light")).click();
			System.out.println("Sauce Labs Bike Light Added into cart");
		}
		else if(Item.equals("Sauce Labs Bolt T-Shirt")) {
			driver.findElement(By.cssSelector("#add-to-cart-sauce-labs-bolt-t-shirt")).click();
			System.out.println("Sauce Labs Bolt T-Shirt Added into cart");
		}
		
	}

	@Then("cart should display {string}")
	public void cart_should_display(String ItemInCart) {
	    
		//clcik on the art icon
		driver.findElement(By.cssSelector(".shopping_cart_link")).click();
		
		String ActualResult =driver.findElement(By.cssSelector(".inventory_item_name")).getText();
		
		Assert.assertEquals(ActualResult, ItemInCart);
		System.out.println("Product in cart : "+ItemInCart );
	}
	
	
}
