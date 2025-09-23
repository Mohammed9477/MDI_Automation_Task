package utilities.driverManger;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import utilities.config.LoadProperties;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class DriverManger {
    static WebDriver driver ;
    private static String mainWindow;
    // get it from properities file
    static String BrowserName= LoadProperties.BROWSER;
    static String URL=LoadProperties.URL;

    public  static  void initiation() {

        if (BrowserName.trim().equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--disable-notifications");
            options.addArguments("--disable-popup-blocking");
            options.addArguments("--start-maximized");
            options.addArguments("--disable-blink-features=AutomationControlled");
            options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
            // incognito mode
            //options.addArguments("--incognito");
            Map<String, Object> prefs = new HashMap<>();
            prefs.put("credentials_enable_service", false);
            prefs.put("profile.password_manager_enabled", false);
            // Disable autofill for addresses
            prefs.put("profile.default_content_setting_values.autofill", 2);
            prefs.put("profile.default_content_setting_values.form_autofill", 2);
            options.setExperimentalOption("prefs", prefs);

            driver = new ChromeDriver(options);
        } else if (BrowserName.trim().equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        } else if (BrowserName.trim().equalsIgnoreCase("edge")) {
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
        } else if (BrowserName.trim().equalsIgnoreCase("remote")) {

            //      driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"));
        }else{
            System.out.print(" browser name not correct!!");
        }
        driver.get(URL);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();

        mainWindow = driver.getWindowHandle();
    }
    public static String getMainWindow() {
        return mainWindow;
    }
    public  static WebDriver  getDriver(){
        if (driver==null){
            initiation();
        }
        return driver;
    }
    public static  void  closeDriver(){
        driver.quit();
    }

    // open new tab
    public static void openNewTab(String url) {
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get(url);
        // Switch to the new tab
        for (String window : driver.getWindowHandles()) {
            if (!window.equals(mainWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }
    }

    public static void closeCurrentTabAndBackToMain() {
        driver.close();
        driver.switchTo().window(mainWindow);
    }

}
