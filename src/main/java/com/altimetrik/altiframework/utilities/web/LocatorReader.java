package com.altimetrik.altiframework.utilities.web;

import com.altimetrik.altiframework.models.LocatorsInfo;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Getter;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public class LocatorReader {

    @Getter
    private int defaultWait;
    private Map<String, LocatorsInfo> locators = new LinkedHashMap<>();

    public LocatorReader(String jsonFilePage) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            JsonNode root = mapper.readTree(new File(jsonFilePage));
            this.defaultWait = root.get("defaultWait").asInt();

            JsonNode locatorsNode = root.get("locators");
            Iterator<String> fields = locatorsNode.fieldNames();

            while (fields.hasNext()) {
                String fieldName = fields.next();
                JsonNode node = locatorsNode.get(fieldName);
                LocatorsInfo info = new LocatorsInfo();
                info = mapper.treeToValue(node, LocatorsInfo.class);
                locators.put(fieldName, info);
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to load locators from :" + jsonFilePage, e);
        }
    }

    public LocatorsInfo getLocator(String name) {
        return locators.get(name);
    }

}
