package hooks;

import factory.WebDriverFactory;
import utils.ConfigReader;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks {

    @Before
    public void setUp() {
        WebDriverFactory.getDriver().get(ConfigReader.get("baseUrl"));
    }

    
    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            File srcFile = ((TakesScreenshot) WebDriverFactory.getDriver()).getScreenshotAs(OutputType.FILE);
            
            try {
                File reportFolder = new File("screenshots");
                reportFolder.mkdir(); 
                
                File destFile = new File(reportFolder, scenario.getName() + ".png");
                srcFile.renameTo(destFile);
            } catch (Exception e) {
                System.out.println("Could not save screenshot: " + e.getMessage());
            }
        }
        
        WebDriverFactory.quitDriver();
    }
}