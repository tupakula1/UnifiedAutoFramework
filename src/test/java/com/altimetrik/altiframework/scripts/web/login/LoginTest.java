package com.altimetrik.altiframework.scripts.web.login;

import com.altimetrik.altiframework.pages.altiverse.AltiversePageFunctions;
import com.altimetrik.altiframework.pages.walkthrough.WalkthroughPopUpPageFunctions;
import com.altimetrik.altiframework.utilities.web.BaseWebPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseWebPage {

    @Test(groups = {"Smoke", "DEX001"}, priority = 1, description = "Login Test")
    public void test_validateLogin() {
        try {
            System.out.println("*** User has login successfully ***");
        } catch (Exception | AssertionError e) {
            Assert.fail(e.getLocalizedMessage());
        }
    }
    @Test(groups = {"Smoke", "DEX001"}, priority = 1, description = "Login Test")
    public void test_validateLoginSkip() {
        try {
            System.out.println("*** User has login successfully ***");
            WalkthroughPopUpPageFunctions walkthroughPopUpPageFunctions = new WalkthroughPopUpPageFunctions(getWebDriver());
            walkthroughPopUpPageFunctions.verifyWalkthroughSkipPopUps();
            AltiversePageFunctions altiversePageFunctions = new AltiversePageFunctions(getWebDriver());
            altiversePageFunctions.verifyAltiverseLandingPage();
        } catch (Exception | AssertionError e) {
            Assert.fail(e.getLocalizedMessage());
        }
    }
}
