package com.DSL.fsm;

import java.util.HashMap;
import java.util.Map;

/**
 * 用于存储已有的数据
 */
public class Context {
    // 当前FSM状态
    private State currentState;

    // 之前输入的意图相关参数
    private Map<String, String> parameters = new HashMap<>();

    // 构造器
    public Context(State initialState) {
        this.currentState = initialState;
    }

    // 状态相关
    public State getCurrentState() {
        return currentState;
    }
    public void setCurrentState(State currentState) {
        this.currentState = currentState;
    }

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
