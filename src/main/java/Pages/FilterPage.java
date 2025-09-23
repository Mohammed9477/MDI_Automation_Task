package Pages;

import org.openqa.selenium.*;
import utilities.commonHelper.ElementHelper;
import utilities.driverManger.DriverManger;

public class FilterPage {

    WebDriver driver;

    By freeShippingfilterChekBox = By.xpath("//span[@class='a-size-base a-color-base' and text()='Free Shipping']");
    By filterBtn = By.xpath("//button[@id='s-all-filters-announce']");
    By newCheckBoxBtn = By.xpath("//span[@class='a-size-base a-color-base' and contains(text(),'New')]");
    By sortingDropDown = By.xpath("//span[@class='a-button-text a-declarative']");
    By highToLowOption = By.xpath("//a[contains(@class,'a-dropdown-link') and contains(text(),'Price: High to Low')]");

    public FilterPage() {
        this.driver = DriverManger.getDriver();
    }
    // methods
    public void clickOnFreeShippingfilterChekBox() {
        ElementHelper.click(driver, freeShippingfilterChekBox);
    }

    public void clickOnFilterBtn() {
        ElementHelper.click(driver, filterBtn);
    }

    public void clickOnNewCheckBoxBtn() {
        ElementHelper.click(driver, newCheckBoxBtn);
    }

    public void clickOnSortingDropDown() {
        ElementHelper.click(driver, sortingDropDown);
    }

    public void clickOnHighToLowOption() {
        ElementHelper.click(driver, highToLowOption);
    }


}