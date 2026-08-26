package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		
	features = "src\\test\\resources\\applicationtest\\SauceDemo.feature",	
		
	glue= { "Step_Definition", "Hooks" },
	
	plugin = {"pretty"}
		
)

public class SauceDemo_Runner extends AbstractTestNGCucumberTests
{

}
