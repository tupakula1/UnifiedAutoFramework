package com.altimetrik.altiframework.config;

import java.util.List;
import java.util.Map;

public class WebConfig {
    // chrome, firefox, edge
    private Map<String, BrowserConfig> browsers;

    public Map<String, BrowserConfig> getBrowsers() { return browsers; }
    public void setBrowsers(Map<String, BrowserConfig> browsers) { this.browsers = browsers; }

    public static class BrowserConfig {
        private String browserName;
        private boolean headless;
        private List<String> args;

        public String getBrowserName() { return browserName; }
        public void setBrowserName(String browserName) { this.browserName = browserName; }

        public boolean isHeadless() { return headless; }
        public void setHeadless(boolean headless) { this.headless = headless; }

        public java.util.List<String> getArgs() { return args; }
        public void setArgs(java.util.List<String> args) { this.args = args; }
    }
}
