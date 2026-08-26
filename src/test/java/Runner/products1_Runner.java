package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;



@CucumberOptions(
		
		features="src\\test\\resources\\applicationtest\\products1.feature",
		
		glue="Step_Definition",
		
		plugin= {"pretty"}
		
)
public class products1_Runner extends AbstractTestNGCucumberTests
{
	
}
