package com.altimetrik.altiframework.utilities.common;

public class CommonUtils {

    public CommonUtils(){
        // Explicit Implementation
    }

    public String readPropertiesFile(String key) {
        try {
            return ConfigFile.properties.getProperty(key, String.format("The Key %s does not exists in properties file!", key));
        }catch (NullPointerException e){
            throw new NullPointerException(key + " is null");
        }
    }

}
