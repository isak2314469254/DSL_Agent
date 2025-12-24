package com.DSL.fsm;

/**
 *  一些会用到的装态
 */
public enum State {
    INIT,
    IDLE,
    FETCH_WEATHER,
    FETCH_NEWS,
    DONE,
    ERROR
}
