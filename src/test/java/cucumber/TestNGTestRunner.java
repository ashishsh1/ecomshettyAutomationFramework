package cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

//cucumber can not run on its own, it requires a runner like TestNg or JUnit to run cucumber.
@CucumberOptions(features="src/test/java/cucumber", glue="rahulshettyacademy.stepDefinitions", monochrome=true, tags="@Regression", plugin= {"html:target/cucumber.html"} ) //path of file, step def file
public class TestNGTestRunner extends AbstractTestNGCucumberTests{
	
}
