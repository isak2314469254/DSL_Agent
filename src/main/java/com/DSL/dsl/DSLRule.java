package com.DSL.dsl;

import java.util.HashMap;
import java.util.Map;

public class DSLRule {
    private String action;
    private final Map<String, String> defaultParams = new HashMap<>();

    public void setAction(String action) {
        this.action = action;
    }

    public String getAction() {
        return action;
    }

    public void addDefaultParam(String key, String value) {
        defaultParams.put(key, value);
    }

    public Map<String, String> getDefaultParams() {
        return defaultParams;
    }
}
