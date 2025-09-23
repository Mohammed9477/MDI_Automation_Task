package utilities.commonHelper;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class AssertionHelper {
    private final static SoftAssert softAssert = new SoftAssert();
    public static void assertUrl(WebDriver driver, String expectedUrl) {
        String actualUrl = ElementHelper.getCurrentUrl(driver);
        Assert.assertEquals(actualUrl, expectedUrl,
                "❌ Expected URL: " + expectedUrl + " but found: " + actualUrl);
    }

    // Assert a condition is true
    public static void assertTrue(boolean condition, String message) {
        Assert.assertTrue(condition, "❌ " + message);
    }
    // Assert equality for strings with better messages
    public static void assertEqual(String actual, String expected) {
        Assert.assertEquals(actual, expected,
                "❌ Expected: [" + expected + "] but found: [" + actual + "]");
    }
    // Assert equality for numbers
    public static void assertEqual(Number actual, Number expected) {
        Assert.assertEquals(actual, expected,
                "❌ Expected: [" + expected + "] but found: [" + actual + "]");
    }
    // Soft Assertions
    public static void assertEqualSoft(String actual, String expected) {
        softAssert.assertEquals(actual, expected,
                "❌ Expected: [" + expected + "] but found: [" + actual + "]");
    }

    public static void assertAll() {
        softAssert.assertAll();
    }

}
