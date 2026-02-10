package stepDefinitions;

import factory.WebDriverFactory;
import pageObjects.CabsPage;
import pageObjects.GiftCardsPage;
import pageObjects.HomePage;
import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;

public class GiftCards {

    private WebDriver driver;
    private WebDriverWait wait;
    private JavascriptExecutor js;

    public GiftCards() {
        this.driver = WebDriverFactory.getDriver();
        if (this.driver == null) {
            throw new IllegalStateException("WebDriver is null. Ensure Hooks @Before initializes it.");
        }
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.js = (JavascriptExecutor) driver;
    }

    private void clickIfPresent(By locator, long timeoutSeconds) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
                    .until(ExpectedConditions.elementToBeClickable(locator)).click();
        } catch (TimeoutException | NoSuchElementException ignored) {}
    }

    // ---------- PRE-REQUISITE just for Giftcards: do the cab search here ----------
    @And("I complete the cab search workflow")
    public void complete_cab_search_workflow() throws Exception {
        // Open Cabs
        wait.until(ExpectedConditions.elementToBeClickable(HomePage.CAB_BTN)).click();

        // From = Delhi
        wait.until(ExpectedConditions.elementToBeClickable(CabsPage.FROM_CITY_BOX)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(CabsPage.FROM_INPUT)).sendKeys("Delhi");
        Thread.sleep(3000);
        driver.findElement(CabsPage.FIRST_SUGGESTION).click();

        // To = Manali
        WebElement to = wait.until(ExpectedConditions.elementToBeClickable(CabsPage.TO_INPUT));
        to.click(); to.clear(); to.sendKeys("Manali");
        Thread.sleep(3000);
        driver.findElement(CabsPage.FIRST_SUGGESTION).click();

        // Open date picker
        wait.until(ExpectedConditions.elementToBeClickable(CabsPage.DEPARTURE_LABEL)).click();

        // Scroll to July 2026
        boolean found = false;
        for (int i = 0; i < 12; i++) {
            List<WebElement> caps = driver.findElements(By.xpath("//div[@class='DayPicker-Caption']/div"));
            for (WebElement c : caps) {
                if ("July 2026".equalsIgnoreCase(c.getText())) { found = true; break; }
            }
            if (found) break;
            driver.findElement(CabsPage.NEXT_MONTH_BTN).click();
            Thread.sleep(500);
        }

        // Pick Jul 23 2026
        WebElement date = driver.findElement(By.xpath(String.format(CabsPage.DATE_CELL, "Jul 23 2026")));
        js.executeScript("arguments[0].click();", date);

        // Time 06:30 AM
        wait.until(ExpectedConditions.elementToBeClickable(CabsPage.PICKUP_TIME_LABEL)).click();
        wait.until(ExpectedConditions.elementToBeClickable(CabsPage.HOUR_06)).click();
        wait.until(ExpectedConditions.elementToBeClickable(CabsPage.MIN_30)).click();
        wait.until(ExpectedConditions.elementToBeClickable(CabsPage.AM)).click();
        driver.findElement(CabsPage.APPLY_TIME).click();

        // Search
        wait.until(ExpectedConditions.elementToBeClickable(CabsPage.SEARCH_BTN)).click();
        Thread.sleep(2000);
        driver.navigate().refresh();
        Thread.sleep(1000);
    }
    // ------------------------------------------------------------------------------

    @When("I open Giftcards from More menu")
    public void open_giftcards_from_more() {
        // 1) Switch to the newest window and default content
        for (String h : driver.getWindowHandles()) {
            driver.switchTo().window(h);
        }
        driver.switchTo().defaultContent();

        // 2) Go to top & close any small popups if present
        js.executeScript("window.scrollTo(0,0);");
        clickIfPresent(GiftCardsPage.MINIMIZE, 2); // your helper already in this class

        // 3) Ensure nav is present, then hover on "More"
        By nav = By.id("header-container");
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(nav));
        } catch (TimeoutException ignore) {
            // sometimes no id, but "More" li still exists; proceed
        }

        WebElement more = wait.until(ExpectedConditions.visibilityOfElementLocated(GiftCardsPage.MORE_MENU));
        new org.openqa.selenium.interactions.Actions(driver)
                .moveToElement(more)
                .pause(java.time.Duration.ofMillis(300))
                .perform();

        // 4) Be flexible with link text casing/whitespace and click
        By giftLinkLoose = By.xpath("//a[contains(normalize-space(.),'Giftcards') or contains(normalize-space(.),'GiftCards')]");
        WebElement gift = new WebDriverWait(driver, java.time.Duration.ofSeconds(12))
                .until(ExpectedConditions.elementToBeClickable(giftLinkLoose));

        try {
            gift.click();
        } catch (ElementClickInterceptedException e) {
            js.executeScript("arguments[0].click();", gift);
        }
    }

    @And("I validate invalid email error and then submit a valid one")
    public void validate_email_error_and_submit_valid() throws Exception {
        // Close any interstitial/minimize popups if present
        clickIfPresent(GiftCardsPage.MINIMIZE, 3);

        // Open a specific gift card
        wait.until(ExpectedConditions.elementToBeClickable(GiftCardsPage.GIFTCARD_BANNER)).click();

        // Sometimes popup returns
        clickIfPresent(GiftCardsPage.MINIMIZE, 3);

        // Fill sender details
        wait.until(ExpectedConditions.visibilityOfElementLocated(GiftCardsPage.SENDER_NAME))
            .sendKeys("Riya Karnik");
        driver.findElement(GiftCardsPage.SENDER_MOBILE).sendKeys("1234567890");

        WebElement email = driver.findElement(GiftCardsPage.SENDER_EMAIL);
        WebElement buy = driver.findElement(GiftCardsPage.BUY_NOW);

        // Invalid email path
        email.sendKeys("abc@");
        buy.click();

        WebElement err = wait.until(ExpectedConditions.visibilityOfElementLocated(GiftCardsPage.INVALID_EMAIL_MSG));
        System.out.println("Invalid email error: " + err.getText());

        // Valid email path
        Thread.sleep(1500);
        email.clear();
        email.sendKeys("riya.karnik@example.com");
        buy.click();
        Thread.sleep(2000);
    }

    @Then("the giftcards flow completes")
    public void giftcards_done() {
        // Add an assertion later if there is a confirmation element to verify.
    }
}
