package com.altimetrik.altiframework.scripts.web.google;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;
import org.openqa.selenium.MutableCapabilities;

import java.net.MalformedURLException;
import java.net.URL;

public class GoogleTest {

    @Test
    public void test() throws MalformedURLException {

        String username = "srinivasulut_F5OW42";
        String accessKey = "qWjuj1Jq61sHomqk8rFv";

        MutableCapabilities caps = new MutableCapabilities();
        caps.setCapability("browserName", "chrome");
        caps.setCapability("browserVersion", "latest");

        MutableCapabilities bstackOptions = new MutableCapabilities();
        bstackOptions.setCapability("os", "Windows");
        bstackOptions.setCapability("osVersion", "11");
        bstackOptions.setCapability("projectName", "Connectivity Test");
        bstackOptions.setCapability("buildName", "Test Build");
        bstackOptions.setCapability("sessionName", "Single Check");
        caps.setCapability("bstack:options", bstackOptions);

        WebDriver driver = new RemoteWebDriver(
                new URL("https://" + username + ":" + accessKey + "@hub-cloud.browserstack.com/wd/hub"),
                caps);

        driver.get("https://www.google.com");
        System.out.println("Title: " + driver.getTitle());
        driver.quit();
    }


}
