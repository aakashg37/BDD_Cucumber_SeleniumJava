package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(

		features = "src\\test\\resources\\applicationtest\\checkout.feature",
		
		glue = "Step_Definition",
		
		plugin = {"pretty"}
		
)
public class checkout_Runner extends AbstractTestNGCucumberTests 
{

}
