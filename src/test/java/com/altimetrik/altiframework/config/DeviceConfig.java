package com.altimetrik.altiframework.config;

public class DeviceConfig {

    private String deviceName;
    private String platformVersion;
    private String automationName;
    private String appPath;
    private boolean noReset;

    public String getDeviceName() { return deviceName; }
    public void setDeviceName(String deviceName) { this.deviceName = deviceName; }

    public String getPlatformVersion() { return platformVersion; }
    public void setPlatformVersion(String platformVersion) { this.platformVersion = platformVersion; }

    public String getAutomationName() { return automationName; }
    public void setAutomationName(String automationName) { this.automationName = automationName; }

    public String getAppPath() { return appPath; }
    public void setAppPath(String appPath) { this.appPath = appPath; }

    public boolean isNoReset() { return noReset; }
    public void setNoReset(boolean noReset) { this.noReset = noReset; }
}
