package com.altimetrik.altiframework.utils;

import com.altimetrik.altiframework.driver.DriverFactory;
import com.altimetrik.altiframework.enums.TestAccounts;
import com.altimetrik.altiframework.pages.login.LoginLandingPageFunctions;
import com.altimetrik.altiframework.config.ConfigFile;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.*;

import java.lang.reflect.Method;


public class BaseWebPage {

    private WebDriver webDriver;
    private static final ThreadLocal<WebDriver> webDriverThreadLocal = new ThreadLocal<>();
    private static final ThreadLocal<WebDriver> WEB_DRIVER = new ThreadLocal<>();
    private static final ThreadLocal<AppiumDriver> MOBILE_DRIVER = new ThreadLocal<>();

    public WebDriver getWebDriver() {
        return webDriverThreadLocal.get();
    }

    public void init(Method method) {
        if (webDriverThreadLocal.get() == null) {
            ChromeOptions options = new ChromeOptions();
            WebDriver chromeDriver = new ChromeDriver(options);
            webDriverThreadLocal.set(chromeDriver);
            System.out.println("Created Chrome Driver intances");
            chromeDriver.get(ConfigFile.getInstance().getBase_url());
            chromeDriver.manage().window().maximize();
            Test test = method.getAnnotation(Test.class);
            String[] groups = test.groups();
            login(chromeDriver, TestAccounts.valueOf(groups[1]));

        }
    }

    public void login(WebDriver driver, TestAccounts accountName) {
        LoginLandingPageFunctions loginLandingPageFunctions = new LoginLandingPageFunctions(driver);
        loginLandingPageFunctions.typeEmailAddress(accountName.getEmail());
        loginLandingPageFunctions.typePassword(ConfigFile.getInstance().getPassword());
        loginLandingPageFunctions.verifyLoginLandingPage();
        loginLandingPageFunctions.clickLetsGoButton();
    }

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
