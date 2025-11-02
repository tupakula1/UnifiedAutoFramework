package com.altimetrik.altiframework.driver;

import com.altimetrik.altiframework.config.Config;
import com.altimetrik.altiframework.config.DeviceConfig;
import com.altimetrik.altiframework.config.PropertiesConfigReader;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.MutableCapabilities;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AndroidCapabilityStrategy implements CapabilityStrategy {
    public MutableCapabilities createCapabilities(Config config, PropertiesConfigReader properties, String deviceName, String provider) {
        List<DeviceConfig> deviceConfig = config.getMobile().getAndroid();
        UiAutomator2Options options = new UiAutomator2Options();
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
