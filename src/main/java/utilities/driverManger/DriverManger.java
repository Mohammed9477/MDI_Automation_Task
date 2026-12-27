package utilities.driverManger;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import utilities.config.LoadProperties;

import java.util.HashMap;
import java.util.Map;

public class DriverManger {
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    private static final ThreadLocal<String> mainWindow = new ThreadLocal<>();

    public static void initiation() {
        String browser = LoadProperties.BROWSER.trim();
        WebDriver webDriver;

        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            webDriver = new ChromeDriver(buildChromeOptions());
        } else if (browser.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            webDriver = new FirefoxDriver();
        } else if (browser.equalsIgnoreCase("edge")) {
            WebDriverManager.edgedriver().setup();
            webDriver = new EdgeDriver();
        } else {
            throw new IllegalArgumentException("Unsupported browser name: " + browser);
        }

        webDriver.manage().window().maximize();
        webDriver.manage().deleteAllCookies();
        webDriver.get(LoadProperties.URL);
        driver.set(webDriver);
        mainWindow.set(webDriver.getWindowHandle());
    }

    private static ChromeOptions buildChromeOptions() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--start-maximized");
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.default_content_setting_values.autofill", 2);
        prefs.put("profile.default_content_setting_values.form_autofill", 2);
        options.setExperimentalOption("prefs", prefs);
        return options;
    }

    public static String getMainWindow() {
        return mainWindow.get();
    }

    public static WebDriver getDriver() {
        if (driver.get() == null) {
            initiation();
        }
        return driver.get();
    }

    public static void closeDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
            mainWindow.remove();
        }
    }

    public static void openNewTab(String url) {
        WebDriver webDriver = getDriver();
        webDriver.switchTo().newWindow(WindowType.TAB);
        webDriver.get(url);
        for (String window : webDriver.getWindowHandles()) {
            if (!window.equals(mainWindow.get())) {
                webDriver.switchTo().window(window);
                break;
            }
        }
    }

    public static void closeCurrentTabAndBackToMain() {
        WebDriver webDriver = getDriver();
        webDriver.close();
        webDriver.switchTo().window(mainWindow.get());
    }
}
