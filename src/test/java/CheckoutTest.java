import Pages.CheckOutPage;
import Pages.CreatingAddressPage;
import Pages.HomePage;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utilities.datareaders.DataProviderUtils;
import utilities.extentReport.ExtentReportListener;

@Listeners(ExtentReportListener.class)
public class CheckoutTest extends BaseTest {
    CheckOutPage checkOutPage;
    HomePage homePage;
    CreatingAddressPage creatingAddressPage;

    @BeforeTest
    public void setup() {
        homePage = new HomePage();
        checkOutPage = new CheckOutPage();
        creatingAddressPage = new CreatingAddressPage();
    }

    @Test(dataProvider = "AddressData", dataProviderClass = DataProviderUtils.class)
    public void proceedToBuyAndAddAddress(String fullName,String phoneNumber,String streetAdd,String buildingNo,String City,
                                          String district,String nearstLandmark) throws InterruptedException {
        System.out.println("Starting proceedToBuyAndAddAddress test");
        // Navigate to the cart page
        homePage.clickOnCartBtn();
        checkOutPage.validateProductsInCart();
        checkOutPage.clickOnProceedToBuyBtn();
        checkOutPage.clickOnAddAddressBtn();
        creatingAddressPage.enterFullName(fullName);
        creatingAddressPage.enterPhoneNumber(phoneNumber);
        creatingAddressPage.enterStreetAddress(streetAdd);
        creatingAddressPage.enterBuildingNo(buildingNo);
        creatingAddressPage.enterCity(City);
        creatingAddressPage.enterDistrict(district);
        creatingAddressPage.enterNearestLandmark(nearstLandmark);
        creatingAddressPage.clickOnAddressTypeHomeRadioBtn();
        creatingAddressPage.clickOnUseThisAddressBtn();
        checkOutPage.clickOnCashOnDeliveryRadioBtn();
        checkOutPage.clickOnUseThisPaymentMethodBtn();
        checkOutPage.assertTotalAmountAfterDeliveryFees();

    }
}
