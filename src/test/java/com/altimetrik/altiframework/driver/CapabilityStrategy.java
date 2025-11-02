package com.altimetrik.altiframework.driver;


import com.altimetrik.altiframework.config.Config;
import com.altimetrik.altiframework.config.PropertiesConfigReader;
import org.openqa.selenium.MutableCapabilities;

public interface CapabilityStrategy {
    /**
     * type is browser name (chrome/firefox/edge) or deviceName for mobile
     * provider is cloud provider string; can be null for local
     */
    MutableCapabilities createCapabilities(Config config, PropertiesConfigReader propertiesConfigReader, String type, String provider) throws Exception;
}

