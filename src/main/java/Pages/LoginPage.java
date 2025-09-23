package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utilities.commonHelper.ElementHelper;
import utilities.driverManger.DriverManger;

import java.util.List;

public class LoginPage {
    WebDriver driver;
    private final By userNameField = By.xpath("//input[@autocomplete='username']");
    private final By continueBtn = By.xpath("//input[@class='a-button-input']");
    private final By passwordField = By.xpath("//input[@id='ap_password']");
    private final By signInBtn = By.xpath("//input[@id='signInSubmit']");

    public LoginPage() {
        this.driver = DriverManger.getDriver();
    }

    // Method to enter username
    public void enterUserName(String username) {
        ElementHelper.sendText(username, driver, userNameField);
    }

    // Method to click continue button
    public void clickContinue() {
        ElementHelper.click(driver, continueBtn);
        if (ElementHelper.isElementVisible(driver, continueBtn)) {
            ElementHelper.click(driver, continueBtn);
        }
    }

    // Method to enter password
    public void enterPassword(String password) {
        ElementHelper.sendText(password, driver, passwordField);
    }
    // Method to click sign-in button
    public void clickSignIn() {
        ElementHelper.click(driver, signInBtn);
    }

}

