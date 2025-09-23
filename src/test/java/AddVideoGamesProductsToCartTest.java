import Pages.*;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utilities.extentReport.ExtentReportListener;

@Listeners(ExtentReportListener.class)
public class AddVideoGamesProductsToCartTest {
    HomePage homePage;
    VideoGamesPage videoGamesPage;
    FilterPage filterPage;

    @BeforeTest
    public void setup() {
        homePage = new HomePage();
        videoGamesPage = new VideoGamesPage();
        filterPage = new FilterPage();

    }
    @Test
    public void addVideoGamesProductsToCart() {
        // Navigate to Video Games section and apply filters
        homePage.clickOnAllBtn();
        homePage.clickOnSeeAllBtn();
        homePage.clickOnVideoGamesBtn();
        homePage.clickOnAllVideoGamesBtn();
        filterPage.clickOnFreeShippingfilterChekBox();
        filterPage.clickOnNewCheckBoxBtn();
        filterPage.clickOnSortingDropDown();
        filterPage.clickOnHighToLowOption();
        videoGamesPage.checkProductsBelow15000AndAddToCart();
    }

}
