package com.altimetrik.altiframework.pages.login;

import com.altimetrik.altiframework.utils.WebDriverUtils;
import com.altimetrik.altiframework.utils.WebPage;
import org.openqa.selenium.WebDriver;

public class GooglePageFunctions {

    public WebDriver webDriver;
    public WebPage googlePageFunctions;
    public WebDriverUtils webDriverUtils = new WebDriverUtils();


    public GooglePageFunctions(WebDriver driver) {
        this.googlePageFunctions = new WebPage(driver, "src/test/resources/locators/googlePage.json");
        this.webDriver = driver;
    }

    public void typeText(String text) {
        googlePageFunctions.findElement("googleSearchInput").sendKeys(text);
        System.out.println("*** Text Typed Successfully ***");
    }

    public void clickGoogleSearchText() {
        googlePageFunctions.findElement("googleBsSearch").click();
        System.out.println("*** Searched & clicked Successfully ***");
    }

    public void verifyGoogleSearchText() {
        WebDriverUtils.verifyElementIsDisplayed(googlePageFunctions,"googleHeader","Google");
        typeText("browserstack");
        clickGoogleSearchText();
    }
}
