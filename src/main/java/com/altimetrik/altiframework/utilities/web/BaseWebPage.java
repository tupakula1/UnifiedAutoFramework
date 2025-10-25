package com.altimetrik.altiframework.utilities.web;

import com.altimetrik.altiframework.enums.TestAccounts;
import com.altimetrik.altiframework.pages.login.LoginLandingPageFunctions;
import com.altimetrik.altiframework.utilities.common.ConfigFile;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.lang.reflect.Method;


public class BaseWebPage {

    private WebDriver webDriver;
    private static final ThreadLocal<WebDriver> webDriverThreadLocal = new ThreadLocal<>();

    public WebDriver getWebDriver() {
        return webDriverThreadLocal.get();
    }

    @BeforeMethod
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
}
