package runners;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = "stepDefinition",
        plugin = {"pretty", "html:target/cucumber-report.html","json:target/cucumber-report2.json"}

)

public class TestRunner extends AbstractTestNGCucumberTests {
}
