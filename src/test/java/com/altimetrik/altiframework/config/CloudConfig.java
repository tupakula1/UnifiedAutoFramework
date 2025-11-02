package com.altimetrik.altiframework.config;

public class CloudConfig {

    private ProviderConfig browserstack;
    private ProviderConfig saucelabs;
    private ProviderConfig lambdatest;

    public ProviderConfig getBrowserstack() { return browserstack; }
    public void setBrowserstack(ProviderConfig browserstack) { this.browserstack = browserstack; }

    public ProviderConfig getSaucelabs() { return saucelabs; }
    public void setSaucelabs(ProviderConfig saucelabs) { this.saucelabs = saucelabs; }

    public ProviderConfig getLambdatest() { return lambdatest; }
    public void setLambdatest(ProviderConfig lambdatest) { this.lambdatest = lambdatest; }

    public static class ProviderConfig {
        private String hub;

        public String getHub() { return hub; }
        public void setHub(String hub) { this.hub = hub; }
    }
}
