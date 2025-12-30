package testRunner;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.FeatureWrapper;
import io.cucumber.testng.PickleWrapper;
import io.cucumber.testng.TestNGCucumberRunner;

@CucumberOptions(
		features = "src/test/resources/features/snapdeallaunch.feature",    //features file path hai to poora feature folder chalega agar /features/login.feature likhenge to sirf login feature chalega
		glue = {"stepdefinition","hooks"},                   //login features ka glue code stepdefinition folder me hai
		plugin = {"pretty","html:target/cucumber-reports.html"},  //report generate karne ke liye hai ye pretty se console me achha format(garbage character remove karta h report se) me aayega prety converts test report to humen readable form aur html se html report banegi target folder me project me left pannel me target folder me jake cucumber-reports.html open karenge to report dikhegi  .html ki jagah .json kar do to json me print hogi
		monochrome = true                         //console me output achhe format me aayega garbage character nahi aayega                (garbage character remove karta h console se)
		//tags = "@FirefoxBrowser"            //jo bhi tag hum feature file taggroupinguse.feature (teeno feature file me bhi laga sakte hain tag) me denge usi tag wale scenario run honge
		)
public class runner extends AbstractTestNGCucumberTests{
	
	private TestNGCucumberRunner testNGCucumberRunner;


    @BeforeClass( alwaysRun = true )
    public void setUpClass()  {
        testNGCucumberRunner = new TestNGCucumberRunner( this.getClass() );
    }

    @Test( groups = "cucumber", description = "Runs Cucumber Feature", dataProvider = "features" )
    public void feature( PickleWrapper pickleWrapper, FeatureWrapper cucumberFeature ) {
        testNGCucumberRunner.runScenario( pickleWrapper.getPickle());
    }

    @DataProvider
    public Object[][] features() {
        return testNGCucumberRunner.provideScenarios();
    }

    @AfterClass( alwaysRun = true )
    public void tearDownClass()  {
        testNGCucumberRunner.finish();
    }
}
