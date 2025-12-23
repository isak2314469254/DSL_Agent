package com.DSL.fsm;

import java.util.HashMap;
import java.util.Map;

/**
 * 负责保存与用户会话相关的业务数据
 * FSM 状态不放在这里，Manager 内部管理
 */
public class Context {

    // 构造器，此处默认城市为北京
    public Context() {
        parameters.put("city", "北京");
    }

    // 之前输入的意图相关参数,不是指本次的
    private Map<String, String> parameters = new HashMap<>();

    // 参数相关
    public Map<String, String> getParameters() {
        return parameters;
    }
    public String getParameter(String key) {
        return parameters.get(key);
    }
    public void setParameters(Map<String, String> parameters) {
        this.parameters = parameters;
    }

}
