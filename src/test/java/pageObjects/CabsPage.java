package pageObjects;

import org.openqa.selenium.By;

public final class CabsPage {
    private CabsPage(){}

    public static final By FROM_CITY_BOX = By.id("fromCity");
    public static final By FROM_INPUT = By.xpath("//input[@placeholder='From']");
    public static final By FIRST_SUGGESTION = By.xpath("//li[@data-suggestion-index='0']");
    public static final By TO_INPUT = By.xpath("//input[@title='To']");
    public static final By DEPARTURE_LABEL = By.xpath("//label[@for='departure']");

    public static final By NEXT_MONTH_BTN = By.xpath("//span[@aria-label='Next Month']");
    public static final String DATE_CELL = "//div[contains(@aria-label, '%s') and @aria-disabled='false']";

    public static final By PICKUP_TIME_LABEL = By.xpath("//label[@for='pickupTime']");
    public static final By HOUR_06 = By.xpath("//ul[@class='newTimeSlotHrUl']//span[contains(text(), '06')]");
    public static final By MIN_30 = By.xpath("//ul[@class='newTimeSlotMinUl']//span[contains(text(), '30')]");
    public static final By AM = By.xpath("//ul[@class='newTimeSlotMerUl']//span[text()='AM']");
    public static final By APPLY_TIME = By.xpath("//div[contains(@class, 'applyBtn')]");

    public static final By SEARCH_BTN = By.xpath("//a[text()='Search']");

    public static final By SUV_FILTER = By.xpath("//div[contains(@class, 'checkbox_container')]//span[text()='SUV']");
    public static final By CAB_PRICE_SPANS = By.xpath("//span[contains(@class, 'cabDetailsCard_price')]");
}
