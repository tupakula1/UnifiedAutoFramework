package com.altimetrik.altiframework.driver;

import com.altimetrik.altiframework.config.Config;
import com.altimetrik.altiframework.config.PropertiesConfigReader;
import com.altimetrik.altiframework.config.WebConfig;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.util.HashMap;
import java.util.Map;

public class WebCapabilityStrategy implements CapabilityStrategy {
    public MutableCapabilities createCapabilities(Config config, PropertiesConfigReader propertiesConfigReader, String browserKey, String provider) throws Exception {
        Map<String, WebConfig.BrowserConfig> browsers = config.getWeb().getBrowsers();
        String chromeBrowser = browsers.get("chrome").getBrowserName();
        boolean isChromeHeadless = browsers.get("chrome").isHeadless();
        if (browserKey.equalsIgnoreCase(chromeBrowser)) {
            ChromeOptions options = new ChromeOptions();
            if (isChromeHeadless) options.addArguments("--headless=new");
            if (provider != null) decorateForCloud(options, propertiesConfigReader, provider, "browser", chromeBrowser);
            return options;
        }
        String firefoxBrowser = browsers.get("firefox").getBrowserName();
        boolean isFirefoxHeadless = browsers.get("firefox").isHeadless();
        if (browserKey.equalsIgnoreCase(firefoxBrowser)) {
            FirefoxOptions options = new FirefoxOptions();
            if (isFirefoxHeadless) options.addArguments("--headless=new");
            if (provider != null) decorateForCloud(options, propertiesConfigReader, provider, "browser", firefoxBrowser);
            return options;
        }
        String microsoftEdgeBrowser = browsers.get("edge").getBrowserName();
        boolean isEdgeHeadless = browsers.get("edge").isHeadless();
        if (browserKey.equalsIgnoreCase(microsoftEdgeBrowser)) {
            EdgeOptions options = new EdgeOptions();
            if(isEdgeHeadless) options.addArguments("--headless=new");
            if (provider != null)
                decorateForCloud(options, propertiesConfigReader, provider, "browser", microsoftEdgeBrowser);
            return options;
        }
        throw new IllegalArgumentException("Unsupported Browser :" + browserKey);
    }

    private void decorateForCloud(MutableCapabilities capabilities, PropertiesConfigReader propertiesConfigReader, String provider, String type, String name) {
        switch (provider.toLowerCase()) {
            case "browserstack" -> {
                Map<String, Object> bstack = new HashMap<>();
                bstack.put("os", "Windows");
                bstack.put("osVersion", "11");
                bstack.put("projectName", "Hybrid-Automation");
                bstack.put("buildName", propertiesConfigReader.getProperty("BS_BUILD"));
                bstack.put("sessionName", propertiesConfigReader.getProperty("SESSION_NAME") + "-" + name);
                bstack.put("seleniumVersion", "4.21.0");
                capabilities.setCapability("bstack:options", bstack);
                break;
            }
            case "saucelabs" -> {
                Map<String, Object> sauce = new HashMap<>();
                sauce.put("build", propertiesConfigReader.getProperty("SL_BUILD"));
                sauce.put("name", propertiesConfigReader.getProperty("SESSION_NAME") + "-" + name);
                sauce.put("platformName", "Windows 11");
                sauce.put("browserVersion", "latest");
                capabilities.setCapability("sauce:options", sauce);
                break;
            }
            case "lambdatest" -> {
                Map<String, Object> lt = new HashMap<>();
                lt.put("build", propertiesConfigReader.getProperty("LT_BUILD"));
                lt.put("name", propertiesConfigReader.getProperty("SESSION_NAME") + "-" + name);
                lt.put("platform", "Windows 11");
                lt.put("browserVersion", "latest");
                capabilities.setCapability("LT:Options", lt);
                break;
            }
        }
    }

}
