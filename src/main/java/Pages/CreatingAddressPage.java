package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utilities.commonHelper.ElementHelper;
import utilities.driverManger.DriverManger;

public class CreatingAddressPage {
    WebDriver  driver;
    private final By yourAddressLink = By.xpath("//a[@id='nav_prefetch_youraddresses']");
    private final By addAddressLink = By.xpath("//div[@class='a-column a-span4 a-spacing-none a-spacing-top-mini address-column']//a");
    private final By fullNameField = By.xpath("//input[@id='address-ui-widgets-enterAddressFullName']");
    private final By phoneNumberField = By.xpath("//input[@id='address-ui-widgets-enterAddressPhoneNumber']");
    private final By streetAddressField = By.xpath("//input[@id='address-ui-widgets-enterAddressLine1']");
    private final By buildingNoField = By.xpath("//input[@id='address-ui-widgets-enter-building-name-or-number']");
    private final By cityField = By.xpath("//input[@id='address-ui-widgets-enterAddressCity']");
    private final By districtField = By.xpath("//input[@id='address-ui-widgets-enterAddressDistrictOrCounty']");
    private final By nearestLandmarkField = By.xpath("//input[@id='address-ui-widgets-landmark']");
    private final By addressTypeHomeRadioBtn = By.xpath("//input[@id='address-ui-widgets-addr-details-res-radio-input']");
    private final By addressTypeWorkRadioBtn = By.xpath("//input[@id='address-ui-widgets-use-as-my-default']");
    private final By useThisAddressBtn = By.xpath("//input[@aria-labelledby='checkout-primary-continue-button-id-announce']");
    // constructor
    public CreatingAddressPage() {
        this.driver = DriverManger.getDriver();
    }
    // Methods for interacting with elements
    public void clickOnYourAddressLink() {
        ElementHelper.click(driver,yourAddressLink);
    }
    public void clickOnAddAddressLink() {
        ElementHelper.click(driver,addAddressLink);
    }
    public void enterFullName(String fullName) {

        ElementHelper.sendText(fullName, driver, fullNameField);
    }
    public void enterPhoneNumber(String phoneNumber) {
        ElementHelper.sendText(phoneNumber, driver, phoneNumberField);
    }
    public void enterStreetAddress(String streetAddress) {
        ElementHelper.sendText(streetAddress, driver, streetAddressField);
    }
    public void enterBuildingNo(String buildingNo) {
        ElementHelper.sendText(buildingNo, driver, buildingNoField);
    }
    public void enterCity(String city) {
        ElementHelper.selectAutoComplete(driver,cityField,city);
    }

    public void enterDistrict(String district) {
        ElementHelper.selectAutoComplete(driver,districtField,district);
    }
    public void enterNearestLandmark(String nearestLandmark) {
        ElementHelper.sendText(nearestLandmark, driver, nearestLandmarkField);
    }
    public void clickOnAddressTypeHomeRadioBtn() {
        ElementHelper.click(driver, addressTypeHomeRadioBtn);
    }
    public void clickOnAddressTypeWorkRadioBtn() {
        ElementHelper.click(driver, addressTypeWorkRadioBtn);
    }
    public void clickOnUseThisAddressBtn() {
        ElementHelper.click(driver, useThisAddressBtn);
    }

}
