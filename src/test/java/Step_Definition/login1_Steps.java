package Step_Definition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class login1_Steps {
	
	WebDriver driver;		
	
	@Given("user is on SauceDemo login page")
	public void user_is_on_sauce_demo_login_page() {
			driver=new ChromeDriver();
		    driver.get("https://www.saucedemo.com/");
		    driver.manage().window().maximize();
		    System.out.println("Opened Browser and Entered URL");
	}

	@When("user enters username {string} in the username field")
	public void user_enters_username_in_the_username_field(String username) {
		 	driver.findElement(By.cssSelector("#user-name")).sendKeys(username);
		    System.out.println("Username entered : "+username);
	}

	@When("user enters password {string} in the password field")
	public void user_enters_password_in_the_password_field(String password) {
			driver.findElement(By.cssSelector("#password")).sendKeys(password);
			System.out.println("Password entered :"+password);
	}

	@When("user clicks on login button of SauceDemo App")
	public void user_clicks_on_login_button_of_sauce_demo_app() {
			driver.findElement(By.cssSelector("#login-button")).click();
		   System.out.println("Clicked on Login Button ");
	}

	@Then("user should see {string}")
	public void user_should_see(String ExpectedResult) {
		String ActualResult=driver.findElement(By.cssSelector(".title")).getText();
		Assert.assertEquals(ActualResult, ExpectedResult);	
		System.out.println("User is navigated to "+ActualResult+" Page");
	}
	
	
}
