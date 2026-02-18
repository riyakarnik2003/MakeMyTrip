package factory;

import utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import java.time.Duration;

public final class WebDriverFactory {
    // Simple static variable instead of ThreadLocal
    private static WebDriver driver;

    private WebDriverFactory() {}

    public static WebDriver getDriver() {
        if (driver == null) {
            String browser = ConfigReader.get("browser", "chrome").toLowerCase();
            if (browser.equals("edge")) {
                driver = new EdgeDriver();
            } else {
                driver = new ChromeDriver();
            }

            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        }
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
