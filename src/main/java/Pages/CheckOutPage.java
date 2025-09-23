package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utilities.commonHelper.AssertionHelper;
import utilities.commonHelper.ElementHelper;
import utilities.driverManger.DriverManger;

import java.util.List;

public class CheckOutPage {
    WebDriver driver;
    private final By proceedToBuyBtn = By.xpath("//input[@name='proceedToRetailCheckout']");
    private final By addAddressBtn = By.xpath("//a[@class='a-button-text' and contains(text(),'delivery')]");
    private final By totalAmountTextFromCartPage = By.xpath("//span[@id='sc-subtotal-amount-buybox']");
    private final By cashOnDeliveryRadioBtn = By.xpath("//input[@name='ppw-instrumentRowSelection' and contains(@value,'COD')]");
    private final By useThisPaymentMethodBtn = By.xpath("//input[@aria-labelledby='checkout-primary-continue-button-id-announce']");
    private final By cashOnDeliveryFeesText = By.xpath("//div[@class='order-summary-line-term']//span[contains(text(),'Cash on Delivery Fee')]/ancestor::div[@class='order-summary-grid']//div[@class='order-summary-line-definition']//span");
    private final By totalOrderAmountFromCheckoutPage = By.xpath("//*[normalize-space(text())='Order total']/following::div[@class='order-summary-line-definition'][1]");
    private final By productContainerInCartPage = By.xpath("//div[@class='sc-item-content-group']");
    private final By productPriceInCartPage = By.xpath(".//div[@class='sc-item-price-block']//span[contains(@class,'a-offscreen')]");
    private final By productTitleFromCartPage = By.xpath(".//h4//span | .//a//h4");
    private final By totalAmountInCartPage = By.xpath("//h3[@class='a-spacing-none a-text-normal']//span[@class='a-size-medium a-color-base sc-price sc-white-space-nowrap']");
    private final By emptyCartText = By.xpath("//div[@id='sc-active-cart']//h3");
    private int totalProductAmountInCartPage=0;

    // Constructor
    public CheckOutPage() {
        this.driver = DriverManger.getDriver();
    }

    public String getEmptyCartText(){
        return ElementHelper.isElementDisplayed(driver, emptyCartText) ?
                ElementHelper.getText(driver, emptyCartText) : "";
    }
    // Method of buttons
    public void clickOnProceedToBuyBtn() {
            ElementHelper.click(driver,proceedToBuyBtn);
    }
    public void clickOnAddAddressBtn() {
        ElementHelper.click(driver,addAddressBtn);
    }
    public int getTotalAmountFromCartPage() {
        return Integer.parseInt(normalizeTitle(ElementHelper.getText(driver, totalAmountTextFromCartPage)));
    }
    // get all products containers
    public List<WebElement> getAllProductsContainers() {
        return ElementHelper.findElements(driver, productContainerInCartPage);
    }
    public void clickOnCashOnDeliveryRadioBtn() {
        ElementHelper.click(driver,cashOnDeliveryRadioBtn);
    }
    public void clickOnUseThisPaymentMethodBtn() {
        ElementHelper.click(driver,useThisPaymentMethodBtn);
    }
    public int getCashOnDeliveryFeesText() {
        return Integer.parseInt(normalizeTitle(ElementHelper.getText(driver, cashOnDeliveryFeesText)));
    }
    public int getTotalOrderAmountFromCheckoutPage() {
        return Integer.parseInt(normalizeTitle(ElementHelper.getText(driver, totalOrderAmountFromCheckoutPage)));
    }
    public void assertTotalAmountAfterDeliveryFees() {
        System.out.println(" total amount from cart page "+ totalProductAmountInCartPage);
        System.out.println(" cash on delivery fees "+ getCashOnDeliveryFeesText());
        System.out.println(" total order amount from checkout page "+ getTotalOrderAmountFromCheckoutPage());

        int ExpectedTotalAmount = totalProductAmountInCartPage+getCashOnDeliveryFeesText();
        System.out.println(" total order amount from checkout page "+ ExpectedTotalAmount);
        AssertionHelper.assertEqual(getTotalOrderAmountFromCheckoutPage(),ExpectedTotalAmount);
    }
    public String getAddedProductTitleInCart(WebElement product) {
        return ElementHelper.getText(product, productTitleFromCartPage).trim();
    }
    // Normalize text to avoid mismatch issues
    private String normalizeTitle(String title) {
        return title.replaceAll(" ", "").
                replaceAll("\\u00A0", "").
                replaceAll("\\s+", "").
                replaceAll("EGP", "").
                replaceAll(",", "").
                replaceAll("\\.00", "").trim();
    }

    public void assertProductTitleInCartPage(WebElement product) {
        String actualTitle = getAddedProductTitleInCart(product).trim();
        AssertionHelper.assertTrue(
                SaveAddedProducts.getExpectedProducts().containsKey(actualTitle),
                "Product not found in expected list: " + actualTitle
        );
    }
    // assert size of products in cart page
    public void assertSizeOfProductsInCartPage(int expectedSize) {
        int actualSize = getAllProductsContainers().size();
        AssertionHelper.assertEqual(actualSize, expectedSize);
    }

    public void assertProductPriceInCartPage(WebElement product, int expectedTotal) {
        int actualTotal = Integer.parseInt(getPriceAdded(product));
        AssertionHelper.assertEqual(
                actualTotal,
                expectedTotal);
    }

    public String getPriceAdded(WebElement product) {
        String priceText = ElementHelper.getAttribute(product,productPriceInCartPage,"textContent").trim();
        if (!priceText.isEmpty()) {
            System.out.println(" price from container " + priceText);
            return normalizeTitle(priceText);
        }
        return "";
    }

    public void validateProductsInCart() {
        System.out.println(" cart text "+ getEmptyCartText().trim());
        System.out.println(" cart text "+ getEmptyCartText());
        String cartText = getEmptyCartText().trim();
        if (cartText.trim().equals("Your Amazon cart is empty")) {
            AssertionHelper.assertEqual(cartText.trim(),
            "Your Amazon cart is empty");
        }
        else {
        List<WebElement> productsInCart = getAllProductsContainers();
        assertSizeOfProductsInCartPage(SaveAddedProducts.getExpectedProducts().size());
        // Validate each product against expected map
        for (WebElement product : productsInCart) {
            String productTitle = getAddedProductTitleInCart(product);
            System.out.println(" title from container " + productTitle);
            int productPrice = Integer.parseInt(getPriceAdded(product));;
            System.out.println(productPrice);
            // Check product exists in expected map
            assertProductTitleInCartPage(product);
            // Validate price
            int expectedPrice = SaveAddedProducts.getExpectedProducts().get(productTitle);
            assertProductPriceInCartPage(product,expectedPrice);
        }
        totalProductAmountInCartPage =getTotalAmountFromCartPage();
        }
}

}
