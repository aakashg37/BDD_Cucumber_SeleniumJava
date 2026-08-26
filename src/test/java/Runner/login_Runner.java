package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	//features"path of feature file"
	features="src\\test\\resources\\applicationtest\\login.feature",
	
	//glue = "package name of step definition class"
	glue="Step_Definition",
	
	plugin = {"pretty"}
)

public class login_Runner extends AbstractTestNGCucumberTests{

}
