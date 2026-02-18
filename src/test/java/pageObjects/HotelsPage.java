package pageObjects;

import org.openqa.selenium.By;

public final class HotelsPage {
    private HotelsPage(){}

    public static final By CITY_LABEL = By.xpath("//label[@for='city']");
    public static final By CITY_INPUT = By.xpath("//input[@placeholder='Where do you want to stay?']");
    public static final By FIRST_SUGGESTION = By.xpath(
        "//*[@id='react-autowhatever-1']//li[contains(@class,'react-autosuggest__suggestion') and not(contains(@class,'cl_disabled'))][1]"
    );

    public static final By DATEPICKER = By.cssSelector(".datePickerContainer .DayPicker");
    public static final By CHECKIN_LABEL = By.xpath("//label[@for='checkin']");

    public static final By LEFT_CAPTION = By.xpath("(//div[@class='DayPicker-Caption']/div)[1]");
    public static final By RIGHT_CAPTION = By.xpath("(//div[@class='DayPicker-Caption']/div)[2]");
    public static final By PREV_BTN = By.cssSelector(".DayPicker-NavButton--prev");
    public static final By NEXT_BTN = By.cssSelector(".DayPicker-NavButton--next");

    public static final String DATE_CELL = "//div[@aria-label='%s' and @aria-disabled='false']";
    public static final By GUEST_BTN = By.xpath("//div[@class='hsw_inner']/div[4]");
    
    public static final By ADULT_COUNTER_VALUE = By.xpath(
        "//div[@aria-label='Adults counter']//span[contains(@class,'counter__value')]"
    );
    public static final By APPLY_BTN = By.xpath("//button[text()='APPLY']");
    
    public static final By SEARCH_BTN = By.id("hsw_search_button");
}