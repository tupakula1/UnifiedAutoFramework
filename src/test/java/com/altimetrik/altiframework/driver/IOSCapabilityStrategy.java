package com.altimetrik.altiframework.driver;

import com.altimetrik.altiframework.config.Config;
import com.altimetrik.altiframework.config.DeviceConfig;
import com.altimetrik.altiframework.config.PropertiesConfigReader;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.MutableCapabilities;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class IOSCapabilityStrategy implements CapabilityStrategy {
    public MutableCapabilities createCapabilities(Config config, PropertiesConfigReader propertiesConfigReader, String deviceName, String provider) throws Exception {
        List<DeviceConfig> deviceConfig = config.getMobile().getIos();
        XCUITestOptions options = new XCUITestOptions();
        for (DeviceConfig device : deviceConfig) {
            if (device.getDeviceName().equalsIgnoreCase(deviceName)) {
                options.setDeviceName(device.getDeviceName())
                        .setPlatformVersion(device.getPlatformVersion())
                        .setAutomationName(device.getAutomationName())
                        .setApp(device.getAppPath())
                        .setNoReset(device.isNoReset());
                if (provider != null) {
                    Map<String, Object> bstack = new HashMap<>();
                    bstack.put("deviceName", device.getDeviceName());
                    bstack.put("osVersion", device.getPlatformVersion());
                    bstack.put("projectName", "Hybrid-Automation");
                    options.setCapability("bstack:options", bstack);
                }
                break;
            }
        }
        if (options.getDeviceName().isEmpty()) {
            throw new RuntimeException("No matching device found for name " + deviceName);
        }
        return options;
    }
}
