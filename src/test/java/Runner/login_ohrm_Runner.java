package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
		features="src\\test\\resources\\applicationtest\\OHRMlogin.feature",
		
		glue="Step_Definition",
		
		plugin = {"pretty"}
		
)
public class login_ohrm_Runner extends AbstractTestNGCucumberTests
{

}
