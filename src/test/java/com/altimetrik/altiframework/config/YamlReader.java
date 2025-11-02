package com.altimetrik.altiframework.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;

import java.io.InputStream;

public class YamlReader {

    private static final YamlReader INSTANCE = new YamlReader();
    private final Config config;

    private YamlReader() {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("config.yaml")) {
            if (is == null) {
                throw new IllegalStateException("config.yaml not found in resources");
            }
            ObjectMapper mapper = new ObjectMapper(new YAMLFactory());
            config = mapper.readValue(is, Config.class);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load config.yaml", e);
        }
    }

    public static YamlReader get() { return INSTANCE; }

    public Config getConfig() { return config; }
}
