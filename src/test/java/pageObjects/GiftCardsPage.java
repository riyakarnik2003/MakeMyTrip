package pageObjects;

import org.openqa.selenium.By;

public final class GiftCardsPage {
    private GiftCardsPage(){}

    public static final By MORE_MENU = By.xpath("//div[@class='chHeaderWrapper stickyHeader']/div/nav/ul/li[11]");
    public static final By GIFTCARDS_LINK = By.xpath("//a[text()='Giftcards']");
    public static final By MINIMIZE = By.xpath("//img[@alt='minimize']");
    public static final By GIFTCARD_BANNER = By.xpath("//img[@data-cy='GiftCardBanner_480']");
    public static final By SENDER_NAME = By.xpath("//input[@name='senderName']");
    public static final By SENDER_MOBILE = By.xpath("//input[@name='senderMobileNo']");
    public static final By SENDER_EMAIL = By.xpath("//input[@name='senderEmailId']");
    public static final By BUY_NOW = By.xpath("//button[text()='BUY NOW']");
    public static final By INVALID_EMAIL_MSG = By.xpath("//p[text()='Please enter a valid Email id.']");
}
