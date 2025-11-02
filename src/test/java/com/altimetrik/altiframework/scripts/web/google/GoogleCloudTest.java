package com.altimetrik.altiframework.scripts.web.google;

import com.altimetrik.altiframework.pages.login.GooglePageFunctions;
import com.altimetrik.altiframework.utils.BaseCloudWebPage;
//import com.altimetrik.altiframework.utils.BaseWebPage;
//import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class GoogleCloudTest extends BaseCloudWebPage {
    @Test(groups = {"Smoke"}, priority = 1, description = "Google Search test")
    public void test_browserstackGoogleSearch() {
        GooglePageFunctions googlePageFunctions = new GooglePageFunctions(getDriver());
        googlePageFunctions.verifyGoogleSearchText();
    }
}
