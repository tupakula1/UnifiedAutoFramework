package com.altimetrik.altiframework.utils;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class WebDriverUtils {
    private WebDriver webDriver;

    public static void verifyElementIsDisplayed(WebPage webPage, String fieldName, String elementName) {
        Assert.assertTrue(webPage.findElement(fieldName).isDisplayed(), "The Element is not displayed");
        System.out.println("--- " + elementName + "---");
    }

}
