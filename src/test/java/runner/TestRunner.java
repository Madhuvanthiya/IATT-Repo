package runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features = "src/test/resources/feature/automationExercise.feature",
		glue = "stepdef",
		dryRun = false,
		//tags = "@sanity",
		plugin = {
				"html:target/Report/cucumber.html",
				"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
		}
		
		
		)


public class TestRunner {

}
