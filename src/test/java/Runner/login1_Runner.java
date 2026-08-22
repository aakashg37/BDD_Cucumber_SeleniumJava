package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "src\\test\\resources\\applicationtest\\login1.feature",
		
		glue="Step_Definition",
		
		plugin = { "pretty" }
		
)

public class login1_Runner extends AbstractTestNGCucumberTests
{

}
