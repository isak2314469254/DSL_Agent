package com.DSL.fsm;

import com.DSL.fsm.handler.STATEHandler;
import com.DSL.nlu.IntentResult;

import java.util.HashMap;
import java.util.Map;


/**
 * Controller
 * 负责状态转换以及调用执行程序
 */
public class Manager {

    private State currentState;
    private final Map<State, STATEHandler> handlers;

    public Manager(Map<State, STATEHandler> handlers){

            this.currentState = State.INIT;
            this.handlers = handlers;
            // Handlers不再进行硬编码，这一块交给DSL
            // DSL注入不再放在Manager中

    }

    // 这个构造器只是为了DEBUG
    public Manager(){
        this.currentState = State.INIT;
        this.handlers = new HashMap<>();
    }

    // 用于注入测试桩
    public void register(State state, STATEHandler handler){
        handlers.put(state, handler);
    }

    public String handle(IntentResult intentResult, Context context){
        if(currentState != State.IDLE)
            return "系统未就绪，请稍后再试";

        // 判断下一状态
        State next = nextState(currentState, intentResult);

        // 如果下一状态仍是IDLE，说明遇到了无法处理的意图
        if(next == State.IDLE)
            return "无法处理您的请求，请重新输入。";

        // 执行业务
        STATEHandler handler = handlers.get(next);
        if(handler == null) {
            currentState = State.IDLE;
            return "该业务不存在";
        }

        currentState = next;
        String reply = handler.handle(intentResult, context);

        // 业务结束，返回 IDLE
        currentState = State.IDLE;
        return reply;
    }

    private State nextState(State current, IntentResult intent){
        if (current == State.IDLE){
            switch (intent.getIntent()){
                case "ASK_WEATHER":
                    return State.FETCH_WEATHER;
                case "ASK_NEWS":
                    return State.FETCH_NEWS;
                default:
                    return State.IDLE;
            }
        }
        return State.ERROR;
    }

    // 请求当前状态
    public State getCurrentState() {
        return currentState;
    }

    // 初始化
    public String init(Context context){
        STATEHandler initHandler = handlers.get(State.INIT);
        if(initHandler != null){
            String reply = initHandler.handle(null, context);
            currentState = State.IDLE;
            return reply;
        }
        currentState = State.IDLE;
        return "初始化似乎未正确进行";
    }

    // 打印Manager状态与handlers
    public void printState(){
        System.out.println("Current State: " + currentState.toString());
        System.out.println("Handlers: " + handlers.toString());
    }
}
