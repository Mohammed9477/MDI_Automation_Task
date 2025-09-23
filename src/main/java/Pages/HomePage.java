package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utilities.commonHelper.ElementHelper;
import utilities.driverManger.DriverManger;

public class HomePage {

    WebDriver driver;

    // Locators and methods for HomePage would go here
    private final By AllBtn = By.id("nav-hamburger-menu");
    private final By SeeAllBtn = By.xpath("//a[@aria-label='See All Categories']");
    private final By VideoGamesBtn =By.xpath("//a[@class='hmenu-item']//div[contains(text(),'Video Games')]");
    private final By AllVideoGamesBtn =By.xpath("//*[@id=\"hmenu-content\"]/div[32]/section/ul/li[1]/a");
    private final By SignInBtn = By.xpath("//a[@class='nav-a nav-a-2   nav-progressive-attribute']");
    private final By SignInBtn1 = By.xpath("//a[@class='nav-a nav-a-2 nav-truncate   nav-progressive-attribute']");
    private final By cartBtn = By.xpath("//a[@id='nav-cart']");
    private final By continueShopping = By.xpath("//button[@class='a-button-text']");
    private final By amazonLogo = By.id("nav-bb-logo");

    // Constructor
    public HomePage() {
        this.driver = DriverManger.getDriver();
    }

    // Method of buttons
    public void clickOnAllBtn() {
        ElementHelper.click(driver, AllBtn);
    }
    public void clickOnSeeAllBtn() {
        ElementHelper.click(driver,SeeAllBtn);
    }
    public void clickOnVideoGamesBtn() {
        ElementHelper.click(driver,VideoGamesBtn);
    }
    public void clickOnAllVideoGamesBtn() {
        ElementHelper.click(driver,AllVideoGamesBtn);
    }

    public void clickOnSignInBtn() {
                // Handle case if "Continue Shopping" button appears
        if (ElementHelper.isElementDisplayed(driver, continueShopping)) {
            ElementHelper.click(driver, continueShopping);
        }
        // Handle case if "Amazon Logo" appears
        if (ElementHelper.isElementDisplayed(driver, amazonLogo)) {
            ElementHelper.click(driver, amazonLogo);
        }

        ElementHelper.click(driver,SignInBtn);
    }
    public void clickOnCartBtn() {
        ElementHelper.click(driver, cartBtn);
    }
    // hover over sign in button
    public void hoverOverSignInBtn() {
        ElementHelper.hoverOver(driver, SignInBtn1);
    }

}
