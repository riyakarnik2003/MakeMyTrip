package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        // Runs all features under /features (cabs, giftcards, hotels)
        features = "src/test/resources/features",

        // Add all step-definition packages + hooks
        glue = {
            "stepDefinitions","hooks"
        },

        // Reporting plugins
        plugin = {
                "pretty",
                "html:target/cucumber-report/all.html",
                "json:target/cucumber-report/all.json",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },

        // Cleaner console output
        monochrome = true
)
public class TestRunner {
    // No code needed here. JUnit4 + Cucumber will discover and run scenarios.
}
