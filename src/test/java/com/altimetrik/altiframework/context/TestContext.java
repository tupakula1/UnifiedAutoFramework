package com.altimetrik.altiframework.context;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class TestContext {
    private static final Map<String, String> SESSION_MAP = new ConcurrentHashMap<>();

    private TestContext() {
    }

    public static void storeSession(String sessionId, String sessionUrl) {
        if (sessionId != null && sessionUrl != null) SESSION_MAP.put(sessionId, sessionUrl);
    }

    public static String getSessionUrl(String sessionId) {
        return SESSION_MAP.get(sessionId);
    }

    public static Map<String, String> getAllSessions() {
        return SESSION_MAP;
    }

}
