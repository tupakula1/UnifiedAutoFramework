package com.altimetrik.altiframework.config;

public class ExecutionConfig {

    private String mode;       // local | cloud
    private String provider;   // browserstack | saucelabs | lambdatest | grid
    private boolean parallel;
    private int maxThreads;

    public String getMode() { return mode; }
    public void setMode(String mode) { this.mode = mode; }

    public String getProvider() { return provider; }
    public void setProvider(String provider) { this.provider = provider; }

    public boolean isParallel() { return parallel; }
    public void setParallel(boolean parallel) { this.parallel = parallel; }

    public int getMaxThreads() { return maxThreads; }
    public void setMaxThreads(int maxThreads) { this.maxThreads = maxThreads; }
}
