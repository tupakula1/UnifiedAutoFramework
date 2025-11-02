package com.altimetrik.altiframework.utils;

import com.altimetrik.altiframework.config.Config;
import com.altimetrik.altiframework.config.YamlReader;
import com.altimetrik.altiframework.config.PropertiesConfigReader;
import com.altimetrik.altiframework.driver.DriverFactory;
import com.altimetrik.altiframework.driver.DriverFactory1;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class BaseCloudWebPage {

    private static final ThreadLocal<WebDriver> WEB_DRIVER = new ThreadLocal<>();
    public static PropertiesConfigReader propertiesConfigReader = PropertiesConfigReader.getInstance();
    public static Config config = new Config();

    protected WebDriver getDriver() {
        return WEB_DRIVER.get();
    }
    @Parameters({"browser"})
    @BeforeMethod(alwaysRun = true)// platform=web/android/ios, subType=chrome/Pixel_8_Pro etc
    public void setUp(@Optional("chrome") String browser) throws Exception {
        WEB_DRIVER.set(DriverFactory1.initilizeDriver(browser));
        WebDriver driver = getDriver();
        driver.get(propertiesConfigReader.getProperty("BASE_URL"));
    }
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (WEB_DRIVER.get() != null) {
            WEB_DRIVER.get().quit();
            WEB_DRIVER.remove();
        }
    }
}
