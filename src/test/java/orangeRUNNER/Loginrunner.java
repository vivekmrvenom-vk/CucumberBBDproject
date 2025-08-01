package orangeRUNNER;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = {"C:\\Users\\vivek\\Desktop\\Eclips\\CucumberBBDproject\\feature\\login.feature","C:\\Users\\vivek\\Desktop\\Eclips\\CucumberBBDproject\\feature\\support.feature"},
glue = {"orangeSD"},
plugin = {"pretty", "html:target/cucumber-reports"},
monochrome = true,
dryRun=false,  // true this will check the mapping
publish = true)
public class Loginrunner extends AbstractTestNGCucumberTests {

}
