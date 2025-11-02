package com.altimetrik.altiframework.scripts.web.login;

import com.altimetrik.altiframework.utils.BaseCloudWebPage;
import com.altimetrik.altiframework.utils.BaseWebPage;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RemoteLoginTest extends BaseCloudWebPage{
    @Test(groups = {"Smoke", "TEST_ACCOUNTS_1"}, priority = 1, description = "stupakula-google test")
    public void test_validateLogin() {
        try {
            WebDriver driver = getDriver();
            driver.get("https://www.google.com");
            System.out.println("Title: " + driver.getTitle());
            System.out.println("*** Google Test Successful in Browserstack ***");
        } catch (Exception | AssertionError e) {
            Assert.fail(e.getLocalizedMessage());
        }
    }
}
