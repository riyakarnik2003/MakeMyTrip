package stepDefinitions;

import factory.WebDriverFactory;
import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import pageObjects.HomePage;
import pageObjects.GiftCardsPage; // only used to wait for More menu in gift flow "ready"
import utils.ConfigReader;

import java.time.Duration;

public class CommonSteps {

    private WebDriver driver;
    private WebDriverWait wait;

    // ---------- helpers ----------
    private void init() {
        driver = WebDriverFactory.getDriver();
        long secs = ConfigReader.getLong("explicitWait", 10);
        wait = new WebDriverWait(driver, Duration.ofSeconds(secs));
    }

    private void clickIfPresent(By by) {
        try { driver.findElement(by).click(); } catch (Exception ignored) {}
    }

    private String baseUrl() {
        return ConfigReader.get("baseUrl", "https://www.makemytrip.com/");
    }

    // ====================================================================
    // CABS — common wording used in your Cabs feature
    // ====================================================================

    @Given("I launch MakeMyTrip in a desktop browser")
    public void launch_mmt() {
        init();
        // Navigate to the base URL (idempotent if already there)
        driver.get(baseUrl());
        wait.until(ExpectedConditions.visibilityOfElementLocated(HomePage.HEADER_CONTAINER));
    }

    @And("I wait for the home page to load completely")
    public void wait_home_loaded() {
        init();
        wait.until(ExpectedConditions.visibilityOfElementLocated(HomePage.MMT_LOGO));
    }

    @And("I close the initial login or minimize popups if visible")
    public void close_initial_popups() {
        init();
        clickIfPresent(HomePage.CROSS_BTN);
        clickIfPresent(HomePage.MINIMIZE);
        clickIfPresent(HomePage.COOKIE_ACCEPT);
    }

    @And("I accept or dismiss any cookie/notification alerts if they appear")
    public void accept_or_dismiss_alerts() {
        init();
        clickIfPresent(HomePage.COOKIE_ACCEPT);
    }

    @Given("I launch MakeMyTrip in a desktop browser and close popups")
    public void launch_and_close_popups() {
        launch_mmt();
        wait_home_loaded();
        close_initial_popups();
        accept_or_dismiss_alerts();
    }

    // ====================================================================
    // GIFTCARDS — synonyms used in your Giftcards feature
    // ====================================================================

    @Given("I launch the MakeMyTrip application for giftcard flow")
    public void launch_mmt_for_gift_flow() {
        launch_mmt(); // same behavior
    }

    @And("I dismiss the giftcard specific login modals")
    public void dismiss_giftcard_modals() {
        close_initial_popups(); // reuse same popup logic
    }

    @And("I wait for the giftcard navigation to be ready")
    public void wait_gift_nav_ready() {
        init();
        // A light readiness check (More menu present)
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(GiftCardsPage.MORE_MENU));
        } catch (Exception ignored) {
            // fallback to logo if More menu is not immediately available
            wait.until(ExpectedConditions.visibilityOfElementLocated(HomePage.MMT_LOGO));
        }
    }

    @Given("I launch the MakeMyTrip application for giftcard flow and clear popups")
    public void launch_and_clear_gift_flow() {
        launch_mmt_for_gift_flow();
        dismiss_giftcard_modals();
        wait_gift_nav_ready();
    }

    // ====================================================================
    // Common navigation to Home (used by both suites)
    // ====================================================================

    @When("I use the top navigation to go Home")
    public void go_home_via_logo() {
        init();
        wait.until(ExpectedConditions.elementToBeClickable(HomePage.MMT_LOGO)).click();
    }

    @Then("I should land on the MakeMyTrip homepage")
    public void verify_homepage_generic() {
        init();
        wait.until(ExpectedConditions.visibilityOfElementLocated(HomePage.HEADER_CONTAINER));
        wait.until(ExpectedConditions.visibilityOfElementLocated(HomePage.MMT_LOGO));
    }

    // Giftcards’ alternate wording for the same navigation:
    @When("I click on the MakeMyTrip logo to go back")
    public void click_logo_to_go_back() {
        go_home_via_logo();
    }

    @Then("I should land on the main travel search homepage")
    public void verify_main_homepage() {
        verify_homepage_generic();
    }
}