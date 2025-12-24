package runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        monochrome = true,
        features = "src/test/resources/features",
        glue = {"steps"},
        plugin = {"json:target/reports/CucumberReports.json",
				  "html:target/cucumber-reports.html", "pretty",
//				  "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
		},
        snippets = CucumberOptions.SnippetType.CAMELCASE,
        dryRun = false,
		tags = "@allTests"
		//tags = "@test1 or @test02 or @test03"
		)
public class RunCucumberTests {
}
