package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utilities.commonHelper.AssertionHelper;
import utilities.commonHelper.ElementHelper;
import utilities.driverManger.DriverManger;
import java.util.ArrayList;
import java.util.List;


public class VideoGamesPage {
    WebDriver driver;
    private final By firstProductPrice = By.xpath("//div[@data-cy='price-recipe']//span[@class='a-price-whole']");
    private final By priceFromContainer = By.xpath(".//span[@class='a-price-whole']");
    private final By secondaryPriceFromContainer = By.xpath(".//span[text()='No featured offers available']/following::span[@class='a-color-base'][1]");
    private final By addToCartListing = By.xpath(".//button[@name='submit.addToCart']");
    private final By addToCartProductPageLocator = By.id("add-to-cart-button");
    // cancel warranty button
    private final By noThanksBtn = By.cssSelector("#attachSiNoCoverage input");
    // added to cart text
    private final By addToCartText = By.xpath("//h1[@class='a-size-medium-plus a-color-base sw-atc-text a-text-bold']");
    private final By nextPageBtn = By.xpath("//a[contains(@class,'s-pagination-next')]");
    private final By seeAllBuyingOptionsBtn = By.xpath("//a[@class='a-button-text' and contains(text(),'See All ')]");
    private final By addToCartOfBuyingOptionsBtn = By.xpath("//input[@name='submit.addToCart']");
    private final By productTitleFromProductsPage = By.xpath(".//h2//span | .//a//h2");
    private final By productTitleFromCartPage = By.xpath(".//h4//span | .//a//h4");
    // Link attribute
    private final By productLinkFromContainer = By.xpath(".//a[contains(@class,'a-link-normal')]");
    // new locators
    private final By productContainers = By.xpath("//div[@data-component-type='s-search-result']");

    // Constructor
    public VideoGamesPage() {
        this.driver = DriverManger.getDriver();
    }

    // get all elements price
    public List<WebElement> getAllProductsPrice() {
        return ElementHelper.findElements(driver, firstProductPrice);
    }
    // get all products containers
    public List<WebElement> getAllProductsContainers() {
        return ElementHelper.findElements(driver, productContainers);
    }
    public void clickOnNextPageBtn() {
        if (ElementHelper.isElementDisplayed(driver, nextPageBtn)){
            ElementHelper.click(driver, nextPageBtn);
        }
    }
    public void assertOnAddedToCartText() {
        AssertionHelper.assertEqualSoft(ElementHelper.getText(driver, addToCartText).trim().replaceAll("\\s+", " "),
                "Added to cart");
    }

    public String getPriceIfFeaturedOffers(WebElement product) {
        if (ElementHelper.isElementVisible(product, priceFromContainer)) {
            String priceText = ElementHelper.getText(product, priceFromContainer);
            if (!priceText.trim().isEmpty()) {
                System.out.println(" price from container " + priceText);
                return priceText.trim().replaceAll("[^0-9]", "");
            }
        }
        return "";
    }
    public String getProductPriceIfNoFeaturedOffers(WebElement product) {
        if (ElementHelper.isElementVisible(product, secondaryPriceFromContainer)) {
            String secondaryPrice = ElementHelper.getText(product, secondaryPriceFromContainer).
                    replaceAll("EGP", "").
                    replaceAll(",", "").
                    replaceAll("\\.00", "").trim();
            if (!secondaryPrice.trim().isEmpty()) {
                return secondaryPrice;
            }
        }
        return "";
    }
    private String getProductPrice(WebElement product) {
        if (!getPriceIfFeaturedOffers(product).isEmpty()) {
            return getPriceIfFeaturedOffers(product);
        }
        else if (!getProductPriceIfNoFeaturedOffers(product).isEmpty()) {
            return getProductPriceIfNoFeaturedOffers(product);
        }
        return "";
    }

    // Add Products to cart
    public void checkProductsBelow15000AndAddToCart() {
        List<WebElement> products = new ArrayList<>(getAllProductsContainers());
        int addedProducts = 0;
        boolean addedProductsFlag = false;
        for (WebElement product : products) {
            String priceText = getProductPrice(product);
            if (!priceText.isEmpty()&&Integer.parseInt(priceText) < 15000) {
                processProductUnder15000(product, Integer.parseInt(priceText));
                addedProducts++;
                addedProductsFlag = true;
            }
        }

        if (!addedProductsFlag) {
            clickOnNextPageBtn();
        }
    }
    // process product under 15000
    private void processProductUnder15000(WebElement product, int price) {
        boolean added = addProductFromProductContainer(product);
        if (!added) {
            added = addProductFromProductPageInNewTab(product);
        }
        if (added) {
            String productName = ElementHelper.getText(product, productTitleFromProductsPage).trim();
            SaveAddedProducts.addExpectedProduct(productName, price);
            System.out.println("✅ Product added to cart successfully. Name: " + productName + " | Price: " + price);
            System.out.println("✅ Product added to cart successfully. Price: " + price);
        }

    }

    // add product to cart directly from listing container
    private boolean addProductFromProductContainer(WebElement product) {
        if (ElementHelper.isElementVisible(product, addToCartListing)) {
            ElementHelper.click(product, addToCartListing);
            return true;
        }
        return false;
    }
    // add product to cart from product page in new tab
    private boolean addProductFromProductPageInNewTab(WebElement product) {
        DriverManger.openNewTab(ElementHelper.getAttribute(product, productLinkFromContainer, "href"));
        if (ElementHelper.isElementDisplayed(driver, addToCartProductPageLocator)) {
            clickOnAddToCartFromProductPageInNewTab();
            DriverManger.closeCurrentTabAndBackToMain();
            return true;
        } else if (ElementHelper.isElementDisplayed(driver, seeAllBuyingOptionsBtn)) {
            clickOnBuyingOptionsAndAddToCart();
            DriverManger.closeCurrentTabAndBackToMain();
            return true;
        }
        DriverManger.closeCurrentTabAndBackToMain();
        return false;
    }
    // function to  click on add to cart from product page in new tab
    public void clickOnAddToCartFromProductPageInNewTab() {
        ElementHelper.click(driver, addToCartProductPageLocator);
        // if there is warranty offer click on no, thanks
        if (ElementHelper.isElementDisplayed(driver, noThanksBtn)) {
            ElementHelper.click(driver, noThanksBtn);
        }
        assertOnAddedToCartText();
    }
    // Click on Buying Options and add to cart
    public void clickOnBuyingOptionsAndAddToCart() {
        ElementHelper.click(driver, seeAllBuyingOptionsBtn);
        ElementHelper.click(driver, addToCartOfBuyingOptionsBtn);
        assertOnAddedToCartText();
    }

}
