package pageObjects;

import org.openqa.selenium.By;

public final class HomePage {
    private HomePage(){}

    public static final By CROSS_BTN = By.xpath("//span[@class='commonModal__close']");
    public static final By MINIMIZE = By.xpath("//img[@alt='minimize']");
    public static final By CAB_BTN = By.xpath("//*[@id='header-container']//li[7]/span/a");
    public static final By HOTELS_TAB = By.xpath("//div[@class='chHeaderContainer']/nav/ul/li[2]");
}
