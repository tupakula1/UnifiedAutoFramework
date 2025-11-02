package com.altimetrik.altiframework.config;

import java.util.Map;

public class Config {

    private String env;   // stage | uat | prod
    private Map<String, EnvConfig> environments;
    private WebConfig web;
    private MobileConfig mobile;
    private ExecutionConfig execution;
    private CloudConfig cloud;
    private GridConfig grid;

    public String getEnv() { return env; }
    public void setEnv(String env) { this.env = env; }

    public Map<String, EnvConfig> getEnvironments() { return environments; }
    public void setEnvironments(Map<String, EnvConfig> environments) { this.environments = environments; }

    public WebConfig getWeb() { return web; }
    public void setWeb(WebConfig web) { this.web = web; }

    public MobileConfig getMobile() { return mobile; }
    public void setMobile(MobileConfig mobile) { this.mobile = mobile; }

    public ExecutionConfig getExecution() { return execution; }
    public void setExecution(ExecutionConfig execution) { this.execution = execution; }

    public CloudConfig getCloud() { return cloud; }
    public void setCloud(CloudConfig cloud) { this.cloud = cloud; }

    public GridConfig getGrid() { return grid; }
    public void setGrid(GridConfig grid) { this.grid = grid; }

    // Helper
    public EnvConfig getActiveEnvironment() {
        return environments.get(env);
    }
}
