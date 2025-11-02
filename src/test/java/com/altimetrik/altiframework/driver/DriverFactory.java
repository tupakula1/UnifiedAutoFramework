package com.altimetrik.altiframework.driver;

import com.altimetrik.altiframework.config.Config;
import com.altimetrik.altiframework.config.YamlReader;
import com.altimetrik.altiframework.config.PropertiesConfigReader;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import com.altimetrik.altiframework.context.TestContext;

import java.net.URL;

public class DriverFactory {
    public static Config config = YamlReader.get().getConfig();
    public static PropertiesConfigReader propertiesConfigReader = PropertiesConfigReader.getInstance();

    public static WebDriver createWebDriver(String browserKey) throws Exception {
        String mode = config.getExecution().getMode();
        String provider = config.getExecution().getProvider();
        String hubUrl = determineHubUrl(config, mode, provider, "web");
        CapabilityStrategy strategy = new WebCapabilityStrategy();
        MutableCapabilities capabilities = strategy.createCapabilities(config, propertiesConfigReader, browserKey, mode);
        RemoteWebDriver driver = new RemoteWebDriver(new URL(hubUrl), capabilities);
        TestContext.storeSession(driver.getSessionId().toString(), sessionLinkFor(provider, driver.getSessionId().toString()));
        return driver;
    }

    public static AppiumDriver createMobileDriver(String platform, String deviceName) throws Exception {
        String mode = config.getExecution().getMode();
        String provider = config.getExecution().getProvider();
        String hubUrl = determineHubUrl(config, mode, provider, "mobile");
        CapabilityStrategy strategy = platform.equalsIgnoreCase("android") ? new AndroidCapabilityStrategy() : new IOSCapabilityStrategy();
        MutableCapabilities capabilities = strategy.createCapabilities(config, propertiesConfigReader, deviceName, mode);
        AppiumDriver driver = new AppiumDriver(new URL(hubUrl), capabilities);
        TestContext.storeSession(driver.getSessionId().toString(), sessionLinkFor(provider, driver.getSessionId().toString()));
        return driver;
    }

    private static String determineHubUrl(Config config, String mode, String provider, String type) {
        if ("cloud".equalsIgnoreCase(mode)) {
            String baseHubUrl = switch (provider.toLowerCase()) {
                case "browserstack" -> config.getCloud().getBrowserstack().getHub();
                case "saucelabs" -> config.getCloud().getBrowserstack().getHub();
                case "lambdatest" -> config.getCloud().getBrowserstack().getHub();
                default -> throw new IllegalArgumentException("Unknow cloud provider " + provider);
            };
            String username = PropertiesConfigReader.getInstance().getProperty(provider.toUpperCase().substring(0, 2) + "_USERNAME");
            String accesskey = PropertiesConfigReader.getInstance().getProperty(provider.toUpperCase().substring(0, 2) + "_ACCESS_KEY");
            // Ensure proper URL formatting
            if (baseHubUrl.startsWith("http")) baseHubUrl = "https://" + baseHubUrl;
            return String.format("https://%s:%s@%s", username, accesskey, baseHubUrl);
        } else {
            return config.getGrid().getWebHub();
        }
    }

    private static String sessionLinkFor(String provider, String sessionId) {
        if (provider == null) return null;
        switch (provider.toLowerCase()) {
            case "browserstack":
                return "https://automate.browserstack.com/sessions/" + sessionId;
            case "saucelabs":
                return "https://app.saucelabs.com/tests/" + sessionId;
            case "lambdatest":
                return "https://automation.lambdatest.com/logs/?sessionID=" + sessionId;
            default:
                return null;
        }
    }
}
