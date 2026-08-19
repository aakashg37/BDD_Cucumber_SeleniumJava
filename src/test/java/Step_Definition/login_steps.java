package Step_Definition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class login_steps 
{
	WebDriver driver;

	@Given("user is on login page")
	public void user_is_on_login_page() {
	    driver=new ChromeDriver();
	    driver.get("https://www.saucedemo.com/");
	    driver.manage().window().maximize();
	    System.out.println("Opened Browser and Entered URL");
	}

	@When("user enters valid username {string}")
	public void user_enters_valid_username(String UN) {
	    driver.findElement(By.cssSelector("#user-name")).sendKeys(UN);
	    System.out.println("Username entered : "+UN);
	}

	@When("user enters valid password {string}")
	public void user_enters_valid_password(String PSW) {
	    driver.findElement(By.cssSelector("#password")).sendKeys(PSW);
	    System.out.println("Password entered :"+PSW);
	}

	@When("user clicks on login Button")
	public void user_clicks_on_login_button() {
	   driver.findElement(By.cssSelector("#login-button")).click();
	   System.out.println("Clicked on Login Button ");
		
	}

	@Then("user should be navigated to Products page")
	public void user_should_be_navigated_to_products_page() {
	    String ActualResult=driver.findElement(By.cssSelector(".title")).getText();
		Assert.assertEquals(ActualResult, "Products");	
		System.out.println("User is navigated to "+ActualResult+" Page");
	}
	
	
	@When("user enters invalid username {string}")
	public void user_enters_invalid_username(String userName) {
		driver.findElement(By.cssSelector("#user-name")).sendKeys(userName);
	    System.out.println("Entered invalid username: "+userName);
	}

	@When("user enters invalid password {string}")
	public void user_enters_invalid_password(String password) {
		driver.findElement(By.cssSelector("#password")).sendKeys(password);
	    System.out.println("Enered invalid Password :"+password);
	}

	@Then("user should see the error message")
	public void user_should_see_the_error_message() {
	   String ActualResult = driver.findElement(By.xpath("//h3[@data-test='error']")).getText();
	   String ExpectedResult="Epic sadface: Username and password do not match any user in this service";
	   
	   Assert.assertEquals(ActualResult,ExpectedResult);
	   System.out.println("Error message is shown");
	}
	
	
	
}
