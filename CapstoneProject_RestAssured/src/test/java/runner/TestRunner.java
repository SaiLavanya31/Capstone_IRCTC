//Name:-C.Sai lavanya
//Date:-02-09-2024
//Description:- Test runner for Api testing
package runner;
import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features= ".\\Feature",
		glue="stepdefinition",
		plugin = {"pretty", "html:target/HTMLReports.html",
				  "json:target/JSONReports/json_report.json",
				  "junit:target/JUnitReports/junit_report.xml",
		         }
		)
public class TestRunner {
	

}
