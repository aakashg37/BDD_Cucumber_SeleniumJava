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
	   List<WebElement> items=driver.findElements(By.xpath("//div[@class='inventory_item']//button"));
		System.out.println("size :"+items.size());
	   for(WebElement item : items)
	   {
		   Thread.sleep(2000);
		   String itemToAdd = item.getAttribute("id");
		   if(itemToAdd.equals(itemName)) {
			   System.out.print(itemName);
			   item.click();
			   break;
		   }
		   System.out.println();
	   }
	  
	   System.out.println("Item Added into cart");
	}

	@Then("cart should contain {int} item")
	public void cart_should_contain_item(Integer int1) {
	    
		System.out.println("Item is in the cart :"+int1);
	}
	
	
}
