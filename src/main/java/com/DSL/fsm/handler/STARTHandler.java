package com.DSL.fsm.handler;

import com.DSL.fsm.Context;
import com.DSL.nlu.IntentResult;

public class STARTHandler implements STATEHandler{
    @Override
    public String handle(IntentResult intentResult, Context context) {
        return "START!";
    }
}
