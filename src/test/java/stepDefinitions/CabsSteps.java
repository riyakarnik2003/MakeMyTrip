package stepDefinitions;

import factory.WebDriverFactory;
import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import pageObjects.CabsPage;
import pageObjects.HomePage;
import utils.ConfigReader;

import java.time.Duration;
import java.util.List;

public class CabsSteps {

    private WebDriver driver;
    private WebDriverWait wait;
    private int lowestPrice = Integer.MAX_VALUE;

    private void setup() {
        driver = WebDriverFactory.getDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getLong("explicitWait", 10)));
    }

    @When("I open the Cabs tab")
    public void open_cabs_tab() {
        setup();
        wait.until(ExpectedConditions.elementToBeClickable(HomePage.CABS_TAB)).click();
    }

    @Then("the Cabs form should be visible")
    public void cabs_form_visible() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(CabsPage.FROM_CITY_BOX));
    }

    @When("I enter pickup city {string}")
    public void enter_pickup_city(String from) throws InterruptedException {

    	WebElement fromCityBox = wait.until(ExpectedConditions.elementToBeClickable(CabsPage.FROM_CITY_BOX));
    	fromCityBox.click();
		WebElement fromInput = wait.until(ExpectedConditions.visibilityOfElementLocated(CabsPage.FROM_CITY_INPUT));

		 fromInput.sendKeys("Delhi");
		 
		 Thread.sleep(4000);
		 driver.findElement(CabsPage.FIRST_SUGGESTION).click();
    }

    @And("I enter drop city {string}")
    public void enter_drop_city(String to) throws InterruptedException {
	   	 	WebElement toCityBox = wait.until(ExpectedConditions.elementToBeClickable(CabsPage.TO_CITY_BOX));
	   	 	toCityBox.click();
		    Thread.sleep(500); 
		    toCityBox.sendKeys("Manali");
			Thread.sleep(4000);
			driver.findElement(CabsPage.FIRST_SUGGESTION).click(); 
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[@for='departure']"))).click();
		 
    }

    @When("I select pickup date with caption {string} and aria {string}")
    public void select_pickup_date(String monthCaption, String ariaLabel) throws InterruptedException {
    	
    	 String targetMonth = "July 2026";
		 String targetDateLabel = "Jul 23 2026";
		 boolean monthFound = false;
		 int maxClicks = 12; 
		 int clicks = 0;

		 while (!monthFound && clicks < maxClicks) {
		     List<WebElement> captions = driver.findElements(CabsPage.DEPARTURE_LABEL);

		     for (WebElement month : captions) {
		         if (month.getText().equalsIgnoreCase(targetMonth)) {
		             monthFound = true;
		             break;
		         }
		     }

		     if (!monthFound) {
		         WebElement nextButton = driver.findElement(CabsPage.NEXT_MONTH_BTN);

		         nextButton.click();
		         clicks++;
		         Thread.sleep(800); 
		     }
		 }

		 String dateXpath = "//div[contains(@aria-label, '" + targetDateLabel + "') and @aria-disabled='false']";
		 WebElement dateElement = driver.findElement(By.xpath(dateXpath));

		 JavascriptExecutor js = (JavascriptExecutor) driver;
		 js.executeScript("arguments[0].click();", dateElement);
    }
    
    @And("I select pickup time {string}")
    public void select_pickup_time(String time) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        WebElement timeLabel = wait.until(ExpectedConditions.elementToBeClickable(CabsPage.PICKUP_TIME_LABEL));
        try {
            timeLabel.click();
        } catch (Exception e) {
            js.executeScript("arguments[0].click();", timeLabel);
        }

        WebElement hour = wait.until(ExpectedConditions.presenceOfElementLocated(CabsPage.HOUR));
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", hour);
        js.executeScript("arguments[0].click();", hour);

        WebElement minute = wait.until(ExpectedConditions.presenceOfElementLocated(CabsPage.MINUTE));
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", minute);
        js.executeScript("arguments[0].click();", minute);

        WebElement am = wait.until(ExpectedConditions.presenceOfElementLocated(CabsPage.AM));
        js.executeScript("arguments[0].click();", am);

        WebElement applyBtn = wait.until(ExpectedConditions.presenceOfElementLocated(CabsPage.APPLY_TIME));
        js.executeScript("arguments[0].click();", applyBtn);
    }

    @When("I click Search on cabs")
    public void click_search() {
        wait.until(ExpectedConditions.elementToBeClickable(CabsPage.SEARCH_BTN)).click();
    }

    @Then("cab results should load")
    public void cab_results_load() {
        wait.until(ExpectedConditions.or(
            ExpectedConditions.presenceOfElementLocated(CabsPage.RESULTS_CONTAINER),
            ExpectedConditions.presenceOfAllElementsLocatedBy(CabsPage.CAB_PRICE_SPANS)
        ));
    }

    @When("I apply SUV filter on cabs")
    public void apply_suv_filter() {
        wait.until(ExpectedConditions.elementToBeClickable(CabsPage.SUV_FILTER)).click();
    }

    @When("I compute the lowest cab price")
    public void compute_lowest_cab_price() {
        lowestPrice = Integer.MAX_VALUE;
        for (WebElement el : driver.findElements(CabsPage.CAB_PRICE_SPANS)) {
            String digits = el.getText().replaceAll("[^0-9]", "");
            if (!digits.isEmpty()) {
                int price = Integer.parseInt(digits);
                if (price < lowestPrice) lowestPrice = price;
            }
        }
    }

    @Then("print the lowest cab price")
    public void print_lowest_price() {
        System.out.println("Lowest cab price: ₹" + lowestPrice);
    }
}
