package com.altimetrik.altiframework.driver;

import com.altimetrik.altiframework.config.PropertiesConfigReader;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;

public class DriverFactory1 {

    private static WebDriver driver;
    public static PropertiesConfigReader propertiesConfigReader = new PropertiesConfigReader();

    public static WebDriver initilizeDriver(String browser) {
        String runMode = propertiesConfigReader.getInstance().getProperty("runMode");
        try {
            if ("browserstack".equalsIgnoreCase(runMode)) {
                driver = createBrowserStackDriver(browser);
            } else if ("saucelabs".equalsIgnoreCase(runMode)) {
                driver = createSauceLabsDriver(browser);
            } else if ("lambdatest".equalsIgnoreCase(runMode)) {
                driver = createLamdaTestDriver(browser);
            } else {
                driver = createWebDriver(browser);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error initializing WebDriver: " + e.getMessage(), e);
        }
        System.out.println(">>> Driver initialized: " + driver.getClass().getName());
        System.out.println("Session ID: " + ((RemoteWebDriver) driver).getSessionId());
        driver.manage().window().maximize();
        return driver;
    }

    private static WebDriver createWebDriver(String browser) {
        switch (browser.toLowerCase()) {
            case "firefox" -> {
                WebDriverManager.firefoxdriver().setup();
                return new FirefoxDriver();
            }
            case "edge" -> {
                WebDriverManager.edgedriver().setup();
                return new EdgeDriver();
            }
            default -> {
                WebDriverManager.chromedriver().setup();
                return new ChromeDriver();
            }
        }
    }

    private static WebDriver createBrowserStackDriver(String browser) throws MalformedURLException {
        String username = propertiesConfigReader.getProperty("BS_USERNAME");
        String accessKey = propertiesConfigReader.getProperty("BS_ACCESS_KEY");

        MutableCapabilities caps = new MutableCapabilities();
        caps.setCapability("browserName", browser);
        caps.setCapability("browserVersion", "latest");

        MutableCapabilities bstackOptions = new MutableCapabilities();
        bstackOptions.setCapability("os", "Windows");
        bstackOptions.setCapability("osVersion", "11");
        bstackOptions.setCapability("projectName", propertiesConfigReader.getProperty("BS_PROJECT"));
        bstackOptions.setCapability("buildName", propertiesConfigReader.getProperty("BS_BUILD"));
        bstackOptions.setCapability("sessionName", propertiesConfigReader.getProperty("SESSION_NAME"));
        //  Add these essential BrowserStack options
        bstackOptions.setCapability("debug", true);          // Enables step-by-step debug logs
        bstackOptions.setCapability("networkLogs", true);    // Captures network logs
        bstackOptions.setCapability("video", true);          // Records test execution video
            bstackOptions.setCapability("consoleLogs", "info");  // Enables browser console logs

        caps.setCapability("bstack:options", bstackOptions);

        String hubUrl = "https://" + username + ":" + accessKey + "@hub-cloud.browserstack.com/wd/hub";
        return new RemoteWebDriver(new URL(hubUrl), caps);
    }

    private static WebDriver createSauceLabsDriver(String browser) throws MalformedURLException {
        String username = propertiesConfigReader.getProperty("SL_USERNAME");
        String accessKey = propertiesConfigReader.getProperty("SL_ACCESS_KEY");

        if (username == null || accessKey == null) {
            throw new IllegalArgumentException("Sauce Labs credentials are missing. Please set SL_USERNAME and SL_ACCESS_KEY.");
        }

        // Base capabilities
        MutableCapabilities caps = new MutableCapabilities();
        caps.setCapability("browserName", browser);
        caps.setCapability("browserVersion", "latest");

        // Sauce-specific options
        MutableCapabilities sauceOptions = new MutableCapabilities();
        sauceOptions.setCapability("build", propertiesConfigReader.getProperty("SL_BUILD"+ System.currentTimeMillis()));
        sauceOptions.setCapability("name", propertiesConfigReader.getProperty("SESSION_NAME"));
        sauceOptions.setCapability("platformName", "Windows 11");
        sauceOptions.setCapability("screenResolution", "1920x1080");
        sauceOptions.setCapability("seleniumVersion", "4.21.0"); // optional but recommended

        caps.setCapability("sauce:options", sauceOptions);

        // Correct hub URL
        String hubUrl = String.format("https://%s:%s@ondemand.saucelabs.com:443/wd/hub", username, accessKey);

        System.out.println("Connecting to Sauce Labs with hub URL: " + hubUrl.replace(accessKey, "*****"));
        System.out.println("Browser: " + browser);

        return new RemoteWebDriver(new URL(hubUrl), caps);
    }

    private static WebDriver createLamdaTestDriver(String browser) throws MalformedURLException {
        String username = propertiesConfigReader.getProperty("LT_USERNAME");
        String accessKey = propertiesConfigReader.getProperty("LT_ACCESS_KEY");

        MutableCapabilities caps = new MutableCapabilities();
        caps.setCapability("browserName", browser);
        caps.setCapability("browserVersion", "latest");

        MutableCapabilities ltOptions = new MutableCapabilities();
        ltOptions.setCapability("build", propertiesConfigReader.getProperty("LT_BUILD"));
        ltOptions.setCapability("name", propertiesConfigReader.getProperty("SESSION_NAME"));
        ltOptions.setCapability("platformName", "Windows 11");
        caps.setCapability("LT:options", ltOptions);

        String hubUrl = "https://" + username + ":" + accessKey + "@hub.lambdatest.com/wd/hub";
        return new RemoteWebDriver(new URL(hubUrl), caps);
    }

    public static WebDriver getDriver() {
        return driver;
    }
}
