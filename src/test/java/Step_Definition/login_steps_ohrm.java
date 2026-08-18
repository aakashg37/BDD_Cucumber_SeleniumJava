package Step_Definition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class login_steps_ohrm {
	
	WebDriver driver;
	
	@Given("user is on login page of orangeHrm")
	public void user_is_on_login_page_of_orange_hrm() {
	   driver = new ChromeDriver();
	   driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index");
	   driver.manage().window().maximize();
	   System.out.println("Opened Browser and enter url");
	}

	@When("user enter valid username {string}")
	public void user_enter_valid_username(String UN) throws InterruptedException {
		Thread.sleep(2000);
	    driver.findElement(By.xpath("//input[@name='username']")).sendKeys(UN);
	    System.out.println("Username entered: "+UN);
	}

	@When("user enter valid password {string}")
	public void user_enter_valid_password(String PSW) {
	    driver.findElement(By.xpath("//input[@name='password']")).sendKeys(PSW);
	    System.out.println("Password entered: "+PSW);
	}
	
	@When("User clicks on login Button")
	public void user_clicks_on_login_button() {
	   driver.findElement(By.xpath("//button[contains(@class,'oxd-button')]")).click();
	   System.out.println("Login button clicked");
	}

	@Then("User Should be navigated to Dashboard Page")
	public void user_should_be_navigated_to_dashboard_page() {
	   String ActualResult=driver.getCurrentUrl();
	Assert.assertEquals(ActualResult, "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index");
	System.out.println("User is navigated to Dashboard Page");
	}

}
