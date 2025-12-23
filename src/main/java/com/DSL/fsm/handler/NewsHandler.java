package com.DSL.fsm.handler;

import com.DSL.fsm.Context;
import com.DSL.nlu.IntentResult;

public class NewsHandler implements STATEHandler{
    @Override
    public String handle(IntentResult intentResult, Context context) {
        // TODO Auto-generated method stub
        return "我是新闻";
    }
}
