package Step_Definition;

import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class checkout_Steps {
	
	WebDriver driver;
	
	
	@Given("user is logged in SauceDemo application")
	public void user_is_logged_in_sauce_demo_application() {
		driver=new EdgeDriver();
	    driver.get("https://www.saucedemo.com/");
	    driver.manage().window().maximize();
	    
	    driver.findElement(By.cssSelector("#user-name")).sendKeys("standard_user");
		driver.findElement(By.cssSelector("#password")).sendKeys("secret_sauce");
		driver.findElement(By.cssSelector("#login-button")).click();
		System.out.println("Clicked on Login Button");
	}

	@When("user adds {string} into cart")
	public void user_adds_into_cart(String Item) {
	   if(Item.equals("Sauce Labs Backpack")) {
		   driver.findElement(By.cssSelector("#add-to-cart-sauce-labs-backpack")).click();
	   }
	
	   System.out.println("Item added into cart");
	}

	@When("user proceeds to the checkout")
	public void user_proceeds_to_the_checkout() throws InterruptedException {
		//Click on the cart button
	    driver.findElement(By.cssSelector(".shopping_cart_link")).click();
	    	System.out.println("Clicked on Cart Button");	
	    
	    	
	   //click on the checkout button
	    driver.findElement(By.xpath("//button[@id='checkout']")).click();
	    System.out.println("Clicked on Checkout Button");
	}

	@When("user enters customer information")
	public void user_enters_customer_information(DataTable dataTable) {
		Map<String,String>	data=dataTable.asMaps().get(0);
		
		String firstName=data.get("FirstName");
		String lastName=data.get("LastName");
		String postalCode =data.get("PostalCode");
		
		driver.findElement(By.cssSelector("#first-name")).sendKeys(firstName);
		driver.findElement(By.cssSelector("#last-name")).sendKeys(lastName);
		driver.findElement(By.cssSelector("#postal-code")).sendKeys(postalCode);
	}

	@When("clicks on the continue Button")
	public void clicks_on_the_continue_button() {

		//click on the continue buton
		driver.findElement(By.cssSelector("#continue")).click();
		
	}

	@Then("user should navigate to Checkout overview page")
	public void user_should_navigate_to_checkout_overview_page() {
	    	String ActualResult = driver.findElement(By.cssSelector(".title")).getText();
		
	    	Assert.assertEquals(ActualResult,"Checkout: Overview");
	    	System.out.println("User is on Checkout Overview page");
	}


}
