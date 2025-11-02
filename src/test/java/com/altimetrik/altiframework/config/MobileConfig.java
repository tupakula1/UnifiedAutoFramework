package com.altimetrik.altiframework.config;

import java.util.List;

public class MobileConfig {

    private List<DeviceConfig> android;
    private List<DeviceConfig> ios;

    public List<DeviceConfig> getAndroid() { return android; }
    public void setAndroid(List<DeviceConfig> android) { this.android = android; }

    public List<DeviceConfig> getIos() { return ios; }
    public void setIos(List<DeviceConfig> ios) { this.ios = ios; }
}
