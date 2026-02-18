package pageObjects;

import org.openqa.selenium.By;

public final class HomePage {
    private HomePage(){}

    public static final By HEADER_CONTAINER = By.id("header-container");
    public static final By MMT_LOGO = By.cssSelector("a.mmtLogo, a[href*='makemytrip']");

    // Popups
    public static final By CROSS_BTN   = By.xpath("//span[@class='commonModal__close']");
    public static final By MINIMIZE    = By.xpath("//img[@alt='minimize']");
    public static final By COOKIE_ACCEPT = By.xpath("//button[contains(.,'Accept') or contains(.,'OK') or contains(.,'Got it')]");

    // Top navigation
    public static final By CABS_TAB = By.xpath("//*[@id='header-container']//li[7]/span/a");
}