package com.DSL.dsl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DSLConfig {
    // 此处的rules存储的是intent -> STATE的映射
    private final Map<String, DSLRule> rules = new HashMap<>();

    public void addRule(String intent, DSLRule rule) {
        rules.put(intent, rule);
    }

    public DSLRule getRule(String intent) {
        return rules.get(intent);
    }

    public List<DSLRule> getRules(){
        return List.copyOf(rules.values());
    }
}
