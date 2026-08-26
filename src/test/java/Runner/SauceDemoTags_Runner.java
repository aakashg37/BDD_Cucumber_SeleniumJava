package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		
	features = "src\\test\\resources\\applicationtest\\SauceDemoTag.feature",
	
	glue = {"Step_Definition"},
	
	plugin = { "pretty" },
	
	//tags = "@Smoke"
	//tags = "@Regression"	
	//tags = "@Regression or @Smoke"	
	//tags = "@Smoke and @login"
	//tags = "not @Checkout"
	//tags = "@Smoke and not @Checkout"
	tags = "@Akash"
)
public class SauceDemoTags_Runner extends AbstractTestNGCucumberTests
{

}
