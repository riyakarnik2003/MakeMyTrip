package factory;

import utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import java.time.Duration;

public final class WebDriverFactory {
    private static final ThreadLocal<WebDriver> TL_DRIVER = new ThreadLocal<>();

    private WebDriverFactory(){}

    public static void initDriver() {
        if (TL_DRIVER.get() != null) return;

        String browser = ConfigReader.get("browser", "chrome");
        WebDriver driver;

        switch (browser.toLowerCase()) {
            case "edge":
                EdgeOptions eOpts = new EdgeOptions();
                eOpts.addArguments("--start-maximized");
                driver = new EdgeDriver(eOpts);
                break;
            default:
                ChromeOptions cOpts = new ChromeOptions();
                cOpts.addArguments("--start-maximized");
                cOpts.addArguments("--disable-notifications");
                driver = new ChromeDriver(cOpts);
        }
        TL_DRIVER.set(driver);
        getDriver().manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(ConfigReader.getLong("implicitWait", 10)));
    }

    public static WebDriver getDriver() {
        return TL_DRIVER.get();
    }

    public static void quitDriver() {
        WebDriver d = TL_DRIVER.get();
        if (d != null) {
            d.quit();
            TL_DRIVER.remove();
        }
    }
}
