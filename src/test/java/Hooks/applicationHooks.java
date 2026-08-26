package Hooks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;

public class applicationHooks {
	
	public static WebDriver driver;

	@Before
	public void setUp() {
		System.out.println("===Before Hook===");
		driver=new ChromeDriver();
	    driver.get("https://www.saucedemo.com/");
	    driver.manage().window().maximize();
	}
	
	@BeforeStep
	public void beforeStepHooks() {
		System.out.println("===Before Step Hook===");
	}
	
	@AfterStep
	public void afterStepHook() {
		System.out.println("===After Step Hook===");
	}
	
	@After
	public void tearDown() {
		System.out.println("===After Hook===");
		driver.quit();
	}
	
}
