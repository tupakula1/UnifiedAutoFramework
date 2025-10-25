package com.altimetrik.altiframework.utilities.common;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import lombok.Getter;

import java.io.FileReader;
import java.io.IOException;
import java.util.Objects;
import java.util.Properties;

@Getter
public class ConfigFile {
    private static ConfigFile instance = null;
    private String base_url;
    private String password;
    public static final Properties properties = new Properties();

    private ConfigFile() {
        if (System.getProperty("BASE_URL") != null) {
            base_url = System.getProperty("BASE_URL");
            password = System.getProperty("PASSWORD");
        } else {
            try (FileReader fileReader = new FileReader("src/test/resources/config.properties")) {
                System.out.println("--- config properties file loaded");
                properties.load(Objects.requireNonNull(fileReader));
            } catch (IOException e) {
                e.getLocalizedMessage();
            }
            CommonUtils commonUtils = new CommonUtils();
            base_url = commonUtils.readPropertiesFile("BASE_URL");
            password = commonUtils.readPropertiesFile("PASSWORD");
        }
    }


    public static synchronized ConfigFile getInstance() {
        if (instance == null) {
            instance = new ConfigFile();
        }
        return instance;
    }
}
