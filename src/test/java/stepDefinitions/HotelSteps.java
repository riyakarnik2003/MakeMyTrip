package stepDefinitions;

import factory.WebDriverFactory;
import pageObjects.HomePage;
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
    private final List<Integer> adultList = new ArrayList<>();

    @When("I search Hotels in {string} with check-in {string} and check-out {string}")
    public void hotels_search(String city, String checkIn, String checkOut) throws Exception {
        driver.navigate().to("https://www.makemytrip.com/");
        driver.findElement(HomePage.HOTELS_TAB).click();

        Thread.sleep(4000);
        driver.findElement(HotelsPage.CITY_LABEL).click();
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(HotelsPage.CITY_INPUT));
        input.sendKeys(city);

        Thread.sleep(3000);
        wait.until(ExpectedConditions.elementToBeClickable(HotelsPage.FIRST_SUGGESTION)).click();

        try {
            driver.findElement(HotelsPage.DATEPICKER).isDisplayed();
        } catch (Exception e) {
            WebElement checkInOpen = wait.until(ExpectedConditions.visibilityOfElementLocated(HotelsPage.CHECKIN_LABEL));
            js.executeScript("arguments[0].scrollIntoView({block:'center'});", checkInOpen);
            try { wait.until(ExpectedConditions.elementToBeClickable(checkInOpen)).click(); }
            catch (Exception ex) { js.executeScript("arguments[0].click();", checkInOpen); }
            wait.until(ExpectedConditions.visibilityOfElementLocated(HotelsPage.DATEPICKER));
        }

        int maxNext = 24;
        for (int i = 0; i < maxNext; i++) {
            String l = driver.findElement(HotelsPage.LEFT_CAPTION).getText().replace("\n"," ").trim()
                    .replaceAll("(\\D)(\\d{4})$", "$1 $2");
            String r = driver.findElement(HotelsPage.RIGHT_CAPTION).getText().replace("\n"," ").trim()
                    .replaceAll("(\\D)(\\d{4})$", "$1 $2");
            if ((l.contains("July") && l.contains("2026")) || (r.contains("July") && r.contains("2026"))) break;

            if (l.contains("2027") || r.contains("2027")) {
                try {
                    WebElement prev = driver.findElement(HotelsPage.PREV_BTN);
                    if (prev.isDisplayed() && !prev.getAttribute("class").contains("DayPicker-NavButton--interactionDisabled")) {
                        js.executeScript("arguments[0].click();", prev);
                        Thread.sleep(250);
                        continue;
                    }
                } catch (Exception ignore) {}
            }
            WebElement next = wait.until(ExpectedConditions.presenceOfElementLocated(HotelsPage.NEXT_BTN));
            js.executeScript("arguments[0].click();", next);
            Thread.sleep(250);
        }

        WebElement in = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath(String.format(HotelsPage.DATE_CELL, checkIn))));
        js.executeScript("arguments[0].click();", in);

        WebElement out = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath(String.format(HotelsPage.DATE_CELL, checkOut))));
        js.executeScript("arguments[0].click();", out);
    }

//    @And("I capture adult count and apply")
//    public void capture_adult_and_apply() throws Exception {
//        WebElement adultValueEl = wait.until(ExpectedConditions.visibilityOfElementLocated(
//                HotelsPage.ADULT_COUNTER_VALUE));
//        int adultCount = Integer.parseInt(adultValueEl.getText().trim());
//        java.util.List<Integer> adultList = new java.util.ArrayList<>();
//        adultList.add(adultCount);
//        System.out.println("Adults count list: " + adultList);
//
//        Thread.sleep(800);
//
//        WebElement APPLYBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(HotelsPage.APPLY_BTN));
//        js.executeScript("arguments[0].scrollIntoView({block:'center'});", APPLYBtn);
//
//        try {
//            // Try normal click first
//            wait.until(ExpectedConditions.elementToBeClickable(APPLYBtn)).click();
//        } catch (Exception e) {
//            // If something overlays the button, dismiss and JS click
//            try {
//                new org.openqa.selenium.interactions.Actions(driver).sendKeys(org.openqa.selenium.Keys.ESCAPE).perform();
//            } catch (Exception ignore) {}
//            try {
//                // If your project has this locator, reuse it; otherwise skip safely
//                driver.findElement(org.openqa.selenium.By.xpath("//img[@alt='minimize']")).click();
//            } catch (Exception ignore) {}
//            js.executeScript("arguments[0].click();", APPLYBtn);
//        }
//
//    }
    
//    @And("I capture adult count and apply")
//    public void capture_adult_and_apply() throws Exception {
//        // 1) Read adult count (ok to locate once here)
//        WebElement adultValueEl = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(HotelsPage.ADULT_COUNTER_VALUE));
//        int adultCount = Integer.parseInt(adultValueEl.getText().trim());
//        java.util.List<Integer> adultList = new java.util.ArrayList<>();
//        adultList.add(adultCount);
//        System.out.println("Adults count list: " + adultList);
//
//        // 2) Small settle (UI animation)
//        Thread.sleep(3000);
//
//        // 3) Never cache APPLY element. Always re-find it before clicking.
//        final By APPLY = HotelsPage.APPLY_BTN;
//
//        // 4) Try up to 3 times if we hit staleness/interception due to re-render/overlay
//        for (int attempt = 1; attempt <= 3; attempt++) {
//            try {
//                // Ensure we are in default content (some widgets use portals)
//                driver.switchTo().defaultContent();
//
//                // (Re)locate fresh element
//                WebElement applyBtn = wait.until(
//                        ExpectedConditions.refreshed(
//                                ExpectedConditions.visibilityOfElementLocated(APPLY)));
//
//                // Scroll to it
//                ((JavascriptExecutor)driver)
//                        .executeScript("arguments[0].scrollIntoView({block:'center'});", applyBtn);
//
//                // Prefer native click
//                try {
//                    wait.until(ExpectedConditions.elementToBeClickable(APPLY));
//                    applyBtn.click();
//                } catch (org.openqa.selenium.ElementClickInterceptedException e) {
//                    // If an overlay covers it, close/dismiss and JS-click
//                    try { new org.openqa.selenium.interactions.Actions(driver)
//                            .sendKeys(org.openqa.selenium.Keys.ESCAPE).perform(); } catch (Exception ignore) {}
//                    try { driver.findElement(org.openqa.selenium.By.xpath("//img[@alt='minimize']")).click(); }
//                    catch (Exception ignore) {}
//
//                    // Re-acquire fresh element after potential DOM change
//                    applyBtn = wait.until(
//                            ExpectedConditions.refreshed(
//                                    ExpectedConditions.visibilityOfElementLocated(APPLY)));
//                    ((JavascriptExecutor)driver).executeScript("arguments[0].click();", applyBtn);
//                }
//
//                // 5) Verify the panel closed or the button is no longer interactable
//                try {
//                    new WebDriverWait(driver, java.time.Duration.ofSeconds(3))
//                            .until(ExpectedConditions.invisibilityOfElementLocated(APPLY));
//                } catch (Exception ignore) {
//                    // Not all UIs remove it; a small pause is acceptable
//                    Thread.sleep(500);
//                }
//                // Success
//                break;
//
//            } catch (org.openqa.selenium.StaleElementReferenceException stale) {
//                if (attempt == 3) throw stale; // rethrow after final try
//                Thread.sleep(300);              // tiny back-off then retry
//            }
//        }
//    }
    
    @And("I capture adult count and apply")
    public void capture_adult_count_and_apply() throws Exception {
        // 1) Read adult count (safe)
        WebElement adultValueEl = wait.until(
                ExpectedConditions.visibilityOfElementLocated(HotelsPage.ADULT_COUNTER_VALUE));
        int adultCount = Integer.parseInt(adultValueEl.getText().trim());
        java.util.List<Integer> adultList = new java.util.ArrayList<>();
        adultList.add(adultCount);
        System.out.println("Adults count list: " + adultList);

        // 2) Make sure the Guests/Rooms panel is OPEN (APPLY lives inside it)
        //    Try common triggers that open/expand the travellers/guests panel
        By guestOpeners = By.xpath(
                "//label[@for='guest' or @for='guests' or contains(.,'Guests') or contains(.,'Rooms')]"
                + "|//div[contains(@data-cy,'guests') or contains(@data-cy,'traveller') or contains(@data-cy,'room')]"
        );

        // If APPLY not present yet, click guest openers to reveal
        By robustApply = By.xpath(
                "//button[normalize-space()='APPLY' or normalize-space()='Apply' or normalize-space()='Apply Filters']"
        );

        try {
            // If APPLY not already visible, open the panel
            new WebDriverWait(driver, java.time.Duration.ofSeconds(2))
                    .until(ExpectedConditions.visibilityOfElementLocated(robustApply));
        } catch (TimeoutException notVisible) {
            // Open the guests panel
            try {
                WebElement opener = wait.until(ExpectedConditions.elementToBeClickable(guestOpeners));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", opener);
                opener.click();
                Thread.sleep(300);
            } catch (Exception ignore) {
                // If label not clickable, try pressing TAB/ENTER to focus the panel via keyboard
                try {
                    new org.openqa.selenium.interactions.Actions(driver).sendKeys(org.openqa.selenium.Keys.TAB).perform();
                    new org.openqa.selenium.interactions.Actions(driver).sendKeys(org.openqa.selenium.Keys.ENTER).perform();
                } catch (Exception ignored) {}
            }
        }

        // 3) Retry click with re-location and overlay handling
        for (int attempt = 1; attempt <= 3; attempt++) {
            try {
                driver.switchTo().defaultContent();

                // Re-acquire a fresh APPLY every attempt to avoid staleness
                WebElement applyBtn = new WebDriverWait(driver, java.time.Duration.ofSeconds(10))
                        .until(ExpectedConditions.refreshed(
                                ExpectedConditions.visibilityOfElementLocated(robustApply)));

                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", applyBtn);

                try {
                    new WebDriverWait(driver, java.time.Duration.ofSeconds(5))
                            .until(ExpectedConditions.elementToBeClickable(applyBtn)).click();
                } catch (org.openqa.selenium.ElementClickInterceptedException e) {
                    // Dismiss transient overlays
                    try { new org.openqa.selenium.interactions.Actions(driver).sendKeys(org.openqa.selenium.Keys.ESCAPE).perform(); }
                    catch (Exception ignore) {}
                    try { driver.findElement(By.xpath("//img[@alt='minimize']")).click(); } catch (Exception ignore) {}
                    // Re-acquire after potential DOM change and JS click
                    applyBtn = new WebDriverWait(driver, java.time.Duration.ofSeconds(5))
                            .until(ExpectedConditions.refreshed(
                                    ExpectedConditions.visibilityOfElementLocated(robustApply)));
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", applyBtn);
                }

                // 4) Confirm panel closed OR small wait
                try {
                    new WebDriverWait(driver, java.time.Duration.ofSeconds(3))
                            .until(ExpectedConditions.invisibilityOfElementLocated(robustApply));
                } catch (Exception ignore) {
                    Thread.sleep(500);
                }
                // success
                break;

            } catch (org.openqa.selenium.StaleElementReferenceException stale) {
                if (attempt == 3) throw stale;
                Thread.sleep(250);
            } catch (org.openqa.selenium.TimeoutException toe) {
                if (attempt == 3) throw toe;
                // If not visible even after open attempt, try opening panel again
                try {
                    WebElement opener = wait.until(ExpectedConditions.elementToBeClickable(guestOpeners));
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", opener);
                    opener.click();
                    Thread.sleep(250);
                } catch (Exception ignore) {}
            }
        }
    }


    @Then("the hotels flow completes")
    public void hotels_done() {
        // Placeholder for assertions
    }
}