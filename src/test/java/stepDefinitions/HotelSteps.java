package stepDefinitions;

import factory.WebDriverFactory;
import pageObjects.HotelsPage;
import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class HotelSteps {
    private final WebDriver driver = WebDriverFactory.getDriver();
    private final WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    private final JavascriptExecutor js = (JavascriptExecutor) driver;
    private List<Integer> capturedAdultCounts = new ArrayList<>();

    @Given("I launch MMT in browser")
    public void launch_browser() {
        driver.get("https://www.makemytrip.com/");
    }

    @And("I close the initial login if visible")
    public void close_login() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@class='commonModal__close']"))).click();
        } catch (Exception ignored) {
            try { driver.findElement(By.xpath("//img[@alt='minimize']")).click(); } catch (Exception ignore) {}
        }
    }

    @When("I click on the Hotels tab")
    public void click_tab() throws Exception {
    	close_login();
        Thread.sleep(4000);
        WebElement hotelsTab = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Hotels']")));
        hotelsTab.click();
    }

    @Then("the Hotels search form should be visible")
    public void form_visible() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@data-cy='hotelSW']")));
    }

    @When("I enter the city as {string}")
    public void enter_city(String city) throws Exception {
    	close_login();
    	Thread.sleep(4000);
    	click_tab();
        driver.findElement(HotelsPage.CITY_LABEL).click();
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(HotelsPage.CITY_INPUT));
        input.sendKeys(city);
        Thread.sleep(3000);
        wait.until(ExpectedConditions.elementToBeClickable(HotelsPage.FIRST_SUGGESTION)).click();
    }

    @And("I open the check-in calendar and select {string}")
    public void select_calendar_date(String dateStr) throws Exception {
        // Simple loop to find the date by aria-label
        boolean found = false;
        for (int i = 0; i < 12; i++) {
            try {
                WebElement dateCell = driver.findElement(By.xpath("//div[contains(@aria-label,'" + dateStr + "')]"));
                js.executeScript("arguments[0].click();", dateCell);
                found = true;
                break;
            } catch (NoSuchElementException e) {
                driver.findElement(By.xpath("//span[@aria-label='Next Month']")).click();
                Thread.sleep(500);
            }
        }
        if (!found) throw new RuntimeException("Date not found: " + dateStr);
    }

    @When("I open the Guests & Rooms selector")
    public void open_guest_panel() throws Exception {
    	close_login();
    	Thread.sleep(4000);
    	click_tab();
    	Thread.sleep(4000);
        WebElement guestBtn = wait.until(ExpectedConditions.elementToBeClickable(HotelsPage.GUEST_BTN));
        guestBtn.click();
        Thread.sleep(3000); 
    }

    @When("I extract all visible Adult count options from the dropdown\\/stepper")
    public void extract_adults() throws Exception {
    	
    	close_login();
    	Thread.sleep(5000);
    	click_tab();
    	Thread.sleep(5000);
    	 WebElement guestBtn = wait.until(ExpectedConditions.elementToBeClickable(HotelsPage.GUEST_BTN));
         guestBtn.click();
    	 WebElement adultValueEl = driver.findElement(HotelsPage.ADULT_COUNTER_VALUE);
        int adultCount = Integer.parseInt(adultValueEl.getText().trim());
        capturedAdultCounts.add(adultCount);
    }

    @Then("I display the Adult counts list in the test logs")
    public void log_adults() {
        System.out.println("Captured Adult Options: " + capturedAdultCounts);
    }

    @When("I select a valid number of Adults \\(e.g., {int})")
    public void select_adult_val(int count) throws Exception {
    	close_login();
    	Thread.sleep(4000);
    	extract_adults();
    }

    @And("I apply the selection")
    public void apply_guests() throws Exception {

    	WebElement applyBtn = driver.findElement(HotelsPage.APPLY_BTN);

    	JavascriptExecutor js = (JavascriptExecutor) driver;
    	js.executeScript("arguments[0].scrollIntoView({block: 'center'});", applyBtn);
    	Thread.sleep(3000);
    	applyBtn.click();
    }

    @And("I click the Search button")
    public void click_search() {
        driver.findElement(HotelsPage.SEARCH_BTN).click();
    }

    @Then("the Hotels results page should load successfully")
    public void results_load() {
        wait.until(ExpectedConditions.urlContains("hotel-listing"));
        System.out.println("Search successful!");
    }
}