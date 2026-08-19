package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		
		features="src\\test\\resources\\applicationtest\\products.feature",
		
		glue = "Step_Definition",
		
		plugin= {"pretty"}
)
public class products_Runner extends AbstractTestNGCucumberTests 
{

}
