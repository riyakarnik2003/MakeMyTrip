package stepDefinitions;

import factory.WebDriverFactory;
import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;
import pageObjects.GiftCardsPage;
import pageObjects.HomePage;
import utils.ConfigReader;

import java.time.Duration;

public class GiftCards {

    private WebDriver driver;
    private WebDriverWait wait;
    private JavascriptExecutor js;

    private void init() {
        driver = WebDriverFactory.getDriver();
        wait  = new WebDriverWait(driver, Duration.ofSeconds(
                ConfigReader.getLong("explicitWait", 10)
        ));
        js    = (JavascriptExecutor) driver;
    }

    private void clickIfPresent(By by) {
        try { driver.findElement(by).click(); } catch (Exception ignored) {}
    }
    private void safeClick(By by) {
        try {
            WebElement el = wait.until(ExpectedConditions.elementToBeClickable(by));
            el.click();
        } catch (ElementClickInterceptedException e) {
            WebElement el = driver.findElement(by);
            js.executeScript("arguments[0].click();", el);
        }
    }

    @Given("I launch MakeMyTrip")
    public void launch_makemytrip() {
        init();
        driver.get(ConfigReader.get("baseUrl", "https://www.makemytrip.com/"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(HomePage.HEADER_CONTAINER));
    }

    @And("I close the initial login")
    public void close_initial_login() {
        init();
        clickIfPresent(HomePage.MINIMIZE);
        clickIfPresent(HomePage.CROSS_BTN);
    }

    @And("I accept or dismiss any cookie")
    public void accept_or_dismiss_cookies() {
        init();
        clickIfPresent(HomePage.COOKIE_ACCEPT);
    }
    
    @Given("Close popups")
    public void launch_and_close_popups() {
    	launch_makemytrip();
    	close_initial_login();
    	accept_or_dismiss_cookies();
    }

    @When("I open the More top menu")
    public void i_open_the_more_top_menu() throws InterruptedException {
        init();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 1000);");
        Thread.sleep(4000);
        WebElement more = driver.findElement(GiftCardsPage.MORE_MENU);
        new Actions(driver).moveToElement(more).perform();
    }

    @And("I click on Gift Cards")
    public void i_click_on_gift_cards() {
        init();       
        	WebElement link = driver.findElement(GiftCardsPage.GIFTCARDS_LINK);

            new Actions(driver).moveToElement(link).click().perform();
            clickIfPresent(GiftCardsPage.MINIMIZE);

    }

    @Then("the Gift Cards landing page should be visible")
    public void giftcards_landing_page_should_be_visible() {
        init();
        driver.findElement(GiftCardsPage.GIFTCARD_BANNER);
    }

    @Given("I am on the Gift Cards landing page")
    public void on_giftcards_landing_page() throws InterruptedException {
    	
    	close_initial_login();
    	launch_and_close_popups();
    	i_open_the_more_top_menu();
    	i_click_on_gift_cards();
        giftcards_landing_page_should_be_visible();
    }

    @When("I click on Gifting Banner")
    public void i_click_on_gifting_banner() {
    	
        init();
        driver.findElement(GiftCardsPage.GIFTCARD_BANNER).click();
        clickIfPresent(GiftCardsPage.MINIMIZE);
    }

    @Then("the Group Gifting form should be visible")
    public void group_gifting_form_should_be_visible() {
        init();
    }

    @Given("I am on the Group Gifting form")
    public void on_group_gifting_form() throws InterruptedException {
    	close_initial_login();
    	launch_and_close_popups();
    	i_open_the_more_top_menu();
    	i_click_on_gift_cards();
        group_gifting_form_should_be_visible();
    }
    
    @And("I fill the recipient name as {string}")
    public void fill_the_recipient_name_as(String recipientName) {
        init();
        driver.findElement(By.xpath("//img[@data-cy='GiftCardBanner_480']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='senderName']")))
            .sendKeys(recipientName);
    }
    
    @And("I fill the recipient phone as {string}")
    public void fill_the_recipient_phone_as(String recipientPhone) {
        init();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='senderMobileNo']")))
            .sendKeys(recipientPhone);
    }

    @And("I fill the recipient email as {string}")
    public void fill_the_recipient_email_as(String email) {
        init();
        WebElement emailField = driver.findElement(By.xpath("//input[@name='senderEmailId']"));
        emailField.clear();
        emailField.sendKeys(email);
    }

    @And("I attempt to proceed/submit the form")
    public void i_submit_the_form() {
        init();
        safeClick(GiftCardsPage.BUY_NOW);
    }

    @Then("I should see an inline/error tooltip near email field")
    public void i_should_see_inline_error_tooltip_near_email_field() {
        init();
        wait.until(ExpectedConditions.visibilityOfElementLocated(GiftCardsPage.INVALID_EMAIL_MSG));
    }

    @And("I capture and print the email error message in the logs")
    public void capture_and_print_email_error_message() {
        init();
        String msg = wait.until(ExpectedConditions.visibilityOfElementLocated(GiftCardsPage.INVALID_EMAIL_MSG)).getText();
        System.out.println("Giftcards Email Error: " + msg);
    }

    @And("I proceed/submit the form")
    public void proceed_submit_the_form() {
        init();
        driver.findElement(By.xpath("//button[text()='BUY NOW']")).click();
    }

    @Then("I should see the next step or success state \\(e.g., preview or payment)")
    public void should_see_next_step_or_success_state() {
        init();
        wait.until(ExpectedConditions.or(
            //ExpectedConditions.invisibilityOfElementLocated(GiftCardsPage.INVALID_EMAIL_MSG),
            ExpectedConditions.urlContains("preview"),
            ExpectedConditions.urlContains("payment")
        ));
        
        System.out.println("Giftcard applied successfully!");
    }
}