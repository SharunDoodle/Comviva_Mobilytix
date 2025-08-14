package steps;

import common.BaseUtil;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import utils.ConfigReader;

public class Hooks extends BaseUtil {
	
    @Before
    public void setup() {
        ConfigReader.initProperties();
        String url = ConfigReader.get("base.url");
        System.out.println("Test running on: " + url);
    }
    @Before
    public void LaunchBrowser() {
        launchBrowser("chrome",ConfigReader.get("URL"));
    }

    @After
    public void ScreenshotOfFailure(Scenario scenario) {
        System.out.println("running after the scenario");
        if (scenario.isFailed()) {
            TakesScreenshot ts = (TakesScreenshot) driver;
            byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "Screenshot attached");

        }

        quitBrowser();
    }
}
