package com.altimetrik.altiframework.pages.altiverse;

import com.altimetrik.altiframework.utilities.web.WebDriverUtils;
import com.altimetrik.altiframework.utilities.web.WebPage;
import org.openqa.selenium.WebDriver;

public class AltiversePageFunctions {
    public WebDriver webDriver;
    public WebPage altiversePageFunctions;
    public WebDriverUtils webDriverUtils = new WebDriverUtils();

    public AltiversePageFunctions(WebDriver driver) {
        this.altiversePageFunctions = new WebPage(driver, "src/test/resources/locators/altiverse/altiversePage.json");
        this.webDriver = driver;
    }

    public void verifyAltiverseLandingPage(){
        WebDriverUtils.verifyElementIsDisplayed(altiversePageFunctions,"altiverseTab","Altiverse Tab");
    }

}
