package runner;

import org.testng.annotations.Listeners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@Listeners(listeners.TestListener.class)

@CucumberOptions(

        features = {
                "src/test/resources/FeatureFile/1_login.feature",
                "src/test/resources/FeatureFile/2_product.feature",
                "src/test/resources/FeatureFile/3_payment.feature"
        },

        glue = {"stepDefinitions","hooks"},

        plugin = {"pretty"},

        monochrome = true,

        dryRun = false
)

public class runnerClass extends AbstractTestNGCucumberTests {

}