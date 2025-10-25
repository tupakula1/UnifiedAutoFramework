package com.altimetrik.altiframework.utilities.web;

import com.altimetrik.altiframework.models.LocatorsInfo;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WebPage {

    public WebDriver webDriver;
    public LocatorReader locatorReader;

    public WebPage(WebDriver driver, String locatorFilepath) {
        this.webDriver = driver;
        this.locatorReader = new LocatorReader(locatorFilepath);
    }

    public WebElement findElement(String key) {
        LocatorsInfo locatorsInfo = locatorReader.getLocator(key);
        int waitTime = locatorReader.getDefaultWait();

        By by = getBy(locatorsInfo.getType(), locatorsInfo.getValue());
        WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(waitTime));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    private By getBy(String type, String value) {
        switch (type.toLowerCase()) {
            case "id" -> {
                return By.id(value);
            }
            case "name" -> {
                return By.name(value);
            }
            case "xpath" -> {
                return By.xpath(value);
            }
            case "css" -> {
                return By.cssSelector(value);
            }
            case "classname" -> {
                return By.className(value);
            }
            case "linktext" -> {
                return By.linkText(value);
            }
            default -> throw new IllegalArgumentException("Invalid locator type : " + type);
        }
    }
}
