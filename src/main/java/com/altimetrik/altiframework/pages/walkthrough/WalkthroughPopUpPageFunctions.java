package com.altimetrik.altiframework.pages.walkthrough;

import com.altimetrik.altiframework.utilities.web.WebDriverUtils;
import com.altimetrik.altiframework.utilities.web.WebPage;
import org.openqa.selenium.WebDriver;

public class WalkthroughPopUpPageFunctions {
    public WebDriver webDriver;
    public WebPage walkthroughPopUpPageFunctions;
    public WebDriverUtils webDriverUtils = new WebDriverUtils();

    public WalkthroughPopUpPageFunctions(WebDriver driver) {
        this.walkthroughPopUpPageFunctions = new WebPage(driver, "src/test/resources/locators/walkthroughPopUpPage.json");
        this.webDriver = driver;
    }

    public void clickButton(String fieldName) {
        walkthroughPopUpPageFunctions.findElement(fieldName).click();
        System.out.println("*** Button clicked successfully *** " + fieldName);
    }

    public void verifyWalkthroughSkipPopUps() {
        clickButton("everythingAltiSkipBtn");
        clickButton("letsGetStartedBtn");
        clickButton("skipNowBtn");
    }
}
