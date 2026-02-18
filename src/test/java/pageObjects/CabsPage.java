package pageObjects;

import org.openqa.selenium.By;

public final class CabsPage {
    private CabsPage(){}

    // Clickable shells (open the autosuggest overlay)
    public static final By FROM_CITY_BOX = By.id("fromCity");
    public static final By FROM_CITY_INPUT = By.xpath("//input[@placeholder='From']");
    
    public static final By TO_CITY_BOX   = By.xpath("//input[@title='To']");

    // The actual inputs where you type
    public static final By FROM_OVERLAY_INPUT = By.cssSelector("input.react-autosuggest__input[placeholder='From']");
    public static final By TO_OVERLAY_INPUT   = By.cssSelector("input.react-autosuggest__input[placeholder='To']");

    // Suggestions
    public static final By FIRST_SUGGESTION = By.xpath("//li[@data-suggestion-index='0']");

    // Date picker
    public static final By DEPARTURE_LABEL = By.xpath("//div[@class='DayPicker-Caption']/div");
    public static final By NEXT_MONTH_BTN  = By.xpath("//span[@aria-label='Next Month']");

    // Time picker
    public static final By PICKUP_TIME_LABEL = By.xpath("//label[@for='pickupTime']");
    public static final By HOUR = By.xpath("//ul[@class='newTimeSlotHrUl']//span[contains(text(), '06')]"); 
    public static final By MINUTE = By.xpath("//ul[@class='newTimeSlotMinUl']//span[contains(text(), '30')]");
    public static final By AM = By.xpath("//ul[@class='newTimeSlotMerUl']//span[text()='AM']");
    public static final By APPLY_TIME = By.xpath("//div[contains(@class,'applyBtn')]");

    // Search
    public static final By SEARCH_BTN = By.xpath("//a[normalize-space()='Search']");

    // Results / filters / prices
    public static final By RESULTS_CONTAINER = By.xpath("//section[contains(@class,'cabListing') or contains(@class,'cabListingSection')]");
    public static final By SUV_FILTER       = By.xpath("//div[contains(@class,'checkbox_container')]//span[normalize-space()='SUV']");
    public static final By CAB_PRICE_SPANS  = By.xpath("//span[contains(@class,'cabDetailsCard_price')]");
}