package com.altimetrik.altiframework.pages.login;

import com.altimetrik.altiframework.utilities.web.WebDriverUtils;
import com.altimetrik.altiframework.utilities.web.WebPage;
import org.openqa.selenium.WebDriver;

public class LoginLandingPageFunctions {

    public WebDriver webDriver;
    public WebPage loginLandingPageFunctions;
    public WebDriverUtils webDriverUtils = new WebDriverUtils();

    public LoginLandingPageFunctions(WebDriver driver) {
        this.loginLandingPageFunctions = new WebPage(driver, "src/test/resources/locators/loginPage.json");
        this.webDriver = driver;
    }

    public void typeEmailAddress(String emailAddress) {
        loginLandingPageFunctions.findElement("loginEmailAddress").sendKeys(emailAddress);
        System.out.println("*** Email Address Entered Successfully ***");
    }

    public void typePassword(String password) {
        loginLandingPageFunctions.findElement("loginPassword").sendKeys(password);
        System.out.println("*** Password Entered Successfully ***");
    }

    public void clickLetsGoButton() {
        loginLandingPageFunctions.findElement("loginletsGoBtn").click();
        System.out.println("*** Login Button Clicked Successfully ***");
    }

    public void verifyLoginLandingPage() {
        WebDriverUtils.verifyElementIsDisplayed(loginLandingPageFunctions, "altimetrikLogo", "Logo Altimetrik");
        WebDriverUtils.verifyElementIsDisplayed(loginLandingPageFunctions, "loginHeaderText", "Make your move");
        WebDriverUtils.verifyElementIsDisplayed(loginLandingPageFunctions, "loginSubHeaderText", "by entering your mail address");
    }


}
