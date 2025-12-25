package com.DSL.nlu;
import java.util.HashMap;
import java.util.Map;

// 用于存储与设置、拿出解析后的意图和参数

public class IntentResult {
    private String intent;
    private Map<String, String> parameters;

    public IntentResult(String intent) {
        this.intent = intent;
        this.parameters = new HashMap<>();  //可能有多个参数，用map存储
    }

    public String getIntent() {
        return intent;
    }

    public String getParameter(String key) {
        return parameters.get(key);
    }

    public void addParameter(String key, String value) {
        parameters.put(key, value);
    }

    public Map<String, String> getParameters() {
        return parameters;
    }

    // 打印intent与参数
    public void printIntentResult() {
        System.out.println("Intent: " + intent);
        System.out.println("Parameters: " + parameters);
    }
}
