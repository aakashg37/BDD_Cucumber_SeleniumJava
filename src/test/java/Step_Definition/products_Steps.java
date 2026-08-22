package Step_Definition;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class products_Steps 
{

	WebDriver driver;
	
	@Given("user is logged into SauceDemo Application")
	public void user_is_logged_into_sauce_demo_application() {
		driver=new ChromeDriver();
	    driver.get("https://www.saucedemo.com/");
	    driver.manage().window().maximize();
	    
	    driver.findElement(By.cssSelector("#user-name")).sendKeys("standard_user");
		driver.findElement(By.cssSelector("#password")).sendKeys("secret_sauce");
		driver.findElement(By.cssSelector("#login-button")).click();
	}

	@Given("user is on the Products page")
	public void user_is_on_the_products_page() {
		String ActualResult=driver.findElement(By.cssSelector(".title")).getText();
		Assert.assertEquals(ActualResult, "Products");	
		System.out.println("User is on the "+ActualResult+" Page");		
	}

	@When("user adds {string} to the cart")
	public void user_adds_to_the_cart(String itemName) throws InterruptedException {
		 Thread.sleep(2000);
		 
	//get all the items
	   List<WebElement> items=driver.findElements(By.xpath("//div[@class='inventory_item']"));
		//System.out.println("size :"+items.size());
		
	   for(WebElement item : items)
	   {
		   Thread.sleep(2000);
		   //get the item/product name
		   String itemToAdd = item.findElement(By.cssSelector(".inventory_item_name ")).getText();
		 		   
		   if(itemToAdd.equals(itemName)) {
			   WebElement  btn=item.findElement(By.tagName("button"));
			   btn.click();
			   break;
		   }
		  
	   }
	  
	   System.out.println("Item Added into cart: "+itemName);
	}

	@Then("cart should contain {string} item")
	public void cart_should_contain_item(String ExpectedQuantity) {
	    String ActualQuantity = driver.findElement(By.cssSelector(".shopping_cart_badge")).getText();
		
	    Assert.assertEquals(ActualQuantity,ExpectedQuantity);
	    
		System.out.println("Item is in the cart : "+ExpectedQuantity);
	}
	
	
}
