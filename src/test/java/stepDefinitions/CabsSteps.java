package stepDefinitions;

import factory.WebDriverFactory;
import pageObjects.CabsPage;
import pageObjects.HomePage;
import utils.ConfigReader;
import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;

public class CabsSteps {

    private WebDriver driver;
    private WebDriverWait wait;
    private JavascriptExecutor js;
    private int lowestPrice = Integer.MAX_VALUE;

    @Given("I launch MakeMyTrip")
    public void i_launch_makemytrip() {
        driver = WebDriverFactory.getDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(
                ConfigReader.getLong("explicitWait", 10)));
        js = (JavascriptExecutor) driver;
    }

    @And("I close the initial popups")
    public void close_popups() {
        driver.findElement(HomePage.CROSS_BTN).click();
        driver.findElement(HomePage.MINIMIZE).click();
    }

    @When("I open Cabs and search from {string} to {string} for {string} at {string}")
    public void cabs_search(String from, String to, String dateLabel, String timeLabel) throws Exception {
        driver.findElement(HomePage.CAB_BTN).click();

        wait.until(ExpectedConditions.elementToBeClickable(CabsPage.FROM_CITY_BOX)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(CabsPage.FROM_INPUT)).sendKeys(from);
        Thread.sleep(4000);
        driver.findElement(CabsPage.FIRST_SUGGESTION).click();

        WebElement toInput = wait.until(ExpectedConditions.elementToBeClickable(CabsPage.TO_INPUT));
        toInput.click(); toInput.clear(); Thread.sleep(500);
        toInput.sendKeys(to);
        Thread.sleep(4000);
        driver.findElement(CabsPage.FIRST_SUGGESTION).click();

        wait.until(ExpectedConditions.elementToBeClickable(CabsPage.DEPARTURE_LABEL)).click();

        String monthTxt = dateLabel.replaceAll("(\\w{3})\\s(\\d{2})\\s(\\d{4})", "July 2026"); // your loop checks captions only
        boolean monthFound = false; int maxClicks = 12; int clicks = 0;
        while (!monthFound && clicks < maxClicks) {
            List<WebElement> captions = driver.findElements(By.xpath("//div[@class='DayPicker-Caption']/div"));
            for (WebElement m : captions) {
                if (m.getText().equalsIgnoreCase(monthTxt)) { monthFound = true; break; }
            }
            if (!monthFound) { driver.findElement(CabsPage.NEXT_MONTH_BTN).click(); clicks++; Thread.sleep(800); }
        }

        WebElement dateEl = driver.findElement(By.xpath(String.format(CabsPage.DATE_CELL, dateLabel)));
        js.executeScript("arguments[0].click();", dateEl);

        driver.findElement(CabsPage.PICKUP_TIME_LABEL).click();
        wait.until(ExpectedConditions.elementToBeClickable(CabsPage.HOUR_06)).click();
        wait.until(ExpectedConditions.elementToBeClickable(CabsPage.MIN_30)).click();
        wait.until(ExpectedConditions.elementToBeClickable(CabsPage.AM)).click();
        driver.findElement(CabsPage.APPLY_TIME).click();

        driver.findElement(CabsPage.SEARCH_BTN).click();
        driver.navigate().refresh();
        driver.navigate().refresh();
    }

    @And("I apply SUV filter and compute the lowest cab price")
    public void compute_lowest_price() throws Exception {
        driver.findElement(CabsPage.SUV_FILTER).click();

        List<WebElement> priceEls = driver.findElements(CabsPage.CAB_PRICE_SPANS);
        lowestPrice = Integer.MAX_VALUE;
        for (WebElement price : priceEls) {
            String n = price.getText().replaceAll("[^0-9]", "");
            if (!n.isEmpty()) {
                int p = Integer.parseInt(n);
                if (p < lowestPrice) lowestPrice = p;
            }
        }
        System.out.println("The lowest cab price is: ₹" + lowestPrice);
        Thread.sleep(3000);
    }

    @Then("the cab search flow completes")
    public void cab_flow_done() {
        // Placeholder for future assertions
    }
}
