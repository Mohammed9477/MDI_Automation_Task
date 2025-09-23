import Pages.FilterPage;
import Pages.HomePage;
import Pages.LoginPage;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utilities.datareaders.DataProviderUtils;
import utilities.driverManger.DriverManger;
import utilities.extentReport.ExtentReportListener;

@Listeners(ExtentReportListener.class)

public class LoginTest extends BaseTest {
    LoginPage loginPage;
    HomePage homePage;

    @BeforeTest
    public void setup() {
        loginPage = new LoginPage();
        homePage = new HomePage();

    }
    @Test(dataProvider = "LoginData", dataProviderClass = DataProviderUtils.class)
    public void LoginWithValidCredentials(String userName,String password) throws InterruptedException {
        // Navigate to the login page
        homePage.clickOnSignInBtn();
        loginPage.enterUserName(userName);
        loginPage.clickContinue();
        loginPage.enterPassword(password);
        loginPage.clickSignIn();
    }

}
