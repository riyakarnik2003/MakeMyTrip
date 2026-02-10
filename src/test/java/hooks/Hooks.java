package hooks;

import factory.WebDriverFactory;
import utils.ConfigReader;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;

public class Hooks {

    @Before
    public void setUp() {
        WebDriverFactory.initDriver();
        WebDriver driver = WebDriverFactory.getDriver();
        driver.get(ConfigReader.get("baseUrl"));
    }

    @After
    public void tearDown() {
        WebDriverFactory.quitDriver();
    }
}