package com.altimetrik.altiframework.utils;

import com.altimetrik.altiframework.config.Config;
import com.altimetrik.altiframework.config.YamlReader;
import com.altimetrik.altiframework.config.PropertiesConfigReader;
import com.altimetrik.altiframework.driver.DriverFactory;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class BaseCloudMobileScreen {
    private static final ThreadLocal<WebDriver> WEB_DRIVER = new ThreadLocal<>();
    private static final ThreadLocal<AppiumDriver> MOBILE_DRIVER = new ThreadLocal<>();
    public static Config config = YamlReader.get().getConfig();
    public static PropertiesConfigReader propertiesConfigReader = PropertiesConfigReader.getInstance();

    protected AppiumDriver getRemoteMobileDriver() {
        return MOBILE_DRIVER.get();
    }

    protected WebDriver getRemoteWebDriver() {
        return WEB_DRIVER.get();
    }

    @Parameters({"platform", "subType"})// platform=web/android/ios, subType=chrome/Pixel_8_Pro etc
    public void initRemoteDriverSetUp(@Optional("web") String platform, @Optional("chrome") String subType) throws Exception {
        if ("web".equalsIgnoreCase(platform)) {
            WEB_DRIVER.set(DriverFactory.createWebDriver(subType));
        } else {
            MOBILE_DRIVER.set(DriverFactory.createMobileDriver(platform, subType));
        }
    }

    @BeforeMethod
    public void init() throws Exception {
        if (WEB_DRIVER.get() == null) {
            initRemoteDriverSetUp("web", "MicrosoftEdge");
            WebDriver driver = getRemoteWebDriver();
            driver.get(propertiesConfigReader.getProperty("BASE_URL"));
            driver.manage().window().maximize();
        }
    }

    @AfterMethod
    public void tearDown() {
        if (WEB_DRIVER.get() != null) {
            WEB_DRIVER.get().quit();
            WEB_DRIVER.remove();
        }
        if (MOBILE_DRIVER.get() != null) {
            MOBILE_DRIVER.get().quit();
            MOBILE_DRIVER.remove();
        }
    }
}


