package utilities.commonHelper;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;
import utilities.driverManger.DriverManger;

import utilities.config.LoadProperties;

import java.time.Duration;
import java.util.List;

public class ElementHelper {
    private static final int waitingTime = LoadProperties.EXPLICIT_WAIT_SECONDS;

    public static WebElement waitForVisibility(WebDriver driver, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(waitingTime));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement waitForClickable(WebDriver driver, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(waitingTime));
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static void waitForInvisibility(WebDriver driver, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(waitingTime));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public static void waitUntilTextPresent(WebDriver driver, By locator, String expectedText) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(waitingTime));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, expectedText));
    }

    public static WebElement findElementBy(WebDriver driver, By locator) {
        return waitForVisibility(driver, locator);
    }
    public static void click(WebDriver driver, By locator) {

        waitForClickable(driver, locator).click();
    }
    public static void click(WebElement webElement) {
        webElement.click();
    }

    public static void sendText(String text, WebDriver driver, By locator) {
        WebElement element = waitForVisibility(driver, locator);
        element.click();
        element.clear();
        element.sendKeys(text);
    }
    public static String getText(WebDriver driver, By locator) {
        return waitForVisibility(driver, locator).getText();
    }

    // parent element and child locator
    public static String getText(WebElement parent, By childLocator) {
        WebElement child = parent.findElement(childLocator);
        return child.getText().replace(",", "").trim();
    }

    public static boolean isElementVisible(WebElement parent, By locator) {
        try {
            WebElement element = parent.findElement(locator);
            return element.isDisplayed() && element.isEnabled();

        } catch (Exception e) {
            return false;
        }
    }
    public static boolean isElementVisible(WebDriver driver, By locator) {
            return driver.findElement(locator).isDisplayed() && driver.findElement(locator).isEnabled();
    }

    public static void click(WebElement parent, By childLocator) {
        parent.findElement(childLocator).click();
    }
    public static String getAttribute(WebElement parent, By childLocator, String attribute) {
        WebElement child = parent.findElement(childLocator);
        return child.getAttribute(attribute);
    }
    public static  String getCurrentUrl(WebDriver driver){
        return driver.getCurrentUrl();}

    public static List<WebElement> getElements(WebDriver driver, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(waitingTime));
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
        return driver.findElements(locator);
    }

    public static boolean isElementDisplayed(WebDriver driver, By locator) {
        try {
            return waitForVisibility(driver, locator).isDisplayed();
        } catch (TimeoutException | NoSuchElementException e) {
            return false;
        }
    }
    public static void hoverOver(WebDriver driver, By locator) {
        Actions actions = new Actions(driver);
        WebElement element = findElementBy(driver, locator);
        actions.moveToElement(element).perform();
    }
    public static List<WebElement> findElements(WebDriver driver, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
        return driver.findElements(locator);
    }
    public static void selectAutoComplete(WebDriver driver, By inputLocator, String value) {
            findElementBy(driver,inputLocator).click();
            findElementBy(driver,inputLocator).clear();
            sendText(value,driver,inputLocator);
            By optionLocator = By.xpath("//li[contains(.,'" + value + "')]");;
            click(waitForVisibility(driver,optionLocator));
    }
}



