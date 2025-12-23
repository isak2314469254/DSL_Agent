package com.DSL.fsm;

import com.DSL.fsm.handler.STARTHandler;
import com.DSL.fsm.handler.STATEHandler;
import com.DSL.fsm.handler.WeatherHandler;
import com.DSL.nlu.IntentResult;

import java.util.HashMap;
import java.util.Map;


/**
 * Controller
 * 负责状态转换以及调用执行程序
 */
public class Manager {

    private State currentState;
    private final Map<State, STATEHandler> handlers = new HashMap<>();

    public Manager(){
        this.currentState = State.START;
        // 不再进行硬编码，这一块交给DSL
//        handlers.put(State.START, new STARTHandler());
//        handlers.put(State.FETCH_WEATHER, new WeatherHandler());
//        handlers.put(State.ERROR, (intent, context) -> "系统状态异常");
    }

    // 用于注入测试桩
    public void register(State state, STATEHandler handler){
        handlers.put(state, handler);
    }

    public String handle(IntentResult intentResult, Context context){
        STATEHandler handler = handlers.get(currentState);

        if(handler == null){
            currentState = State.START;
            return "系统状态异常，已重置。";
        }

        String response = handler.handle(intentResult, context);
        currentState = nextState(currentState, intentResult);

        return response;
    }

    private State nextState(State current, IntentResult intent){
        switch (current) {
            case START:
                if ("ASK_WEATHER".equals(intent.getIntent())) {
                    return State.FETCH_WEATHER;
                }
                else if ("ASK_NEWS".equals(intent.getIntent())) {
                    return State.FETCH_NEWS;
                }
                else {
                    return State.START;
                }

            case FETCH_WEATHER:
                return State.START;

            case FETCH_NEWS:
                return State.START;

            default:
                return State.ERROR;
        }
    }

    // 请求当前状态
    public State getCurrentState() {
        return currentState;
    }
}
