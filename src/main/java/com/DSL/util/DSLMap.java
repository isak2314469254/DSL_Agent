package com.DSL.util;

import com.DSL.fsm.State;
import com.DSL.fsm.handler.NewsHandler;
import com.DSL.fsm.handler.INITHandler;
import com.DSL.fsm.handler.STATEHandler;
import com.DSL.fsm.handler.WeatherHandler;

import java.util.Map;

public class DSLMap {
    public State valueOf(String intent) {
        return switch (intent) {
            case "FETCH_WEATHER" -> State.FETCH_WEATHER;
            case "FETCH_NEWS" -> State.FETCH_NEWS;
            case "INIT" -> State.INIT;
            default -> State.ERROR;
        };
    }

    public STATEHandler createHandlerForAction(String action, Map<String, String> defaultParams) {
        return switch (action) {
            case "FETCH_WEATHER" -> new WeatherHandler(defaultParams);
            case "FETCH_NEWS" -> new NewsHandler(defaultParams);
            case "INIT" -> new INITHandler();
            default -> null;
        };
    }
}
