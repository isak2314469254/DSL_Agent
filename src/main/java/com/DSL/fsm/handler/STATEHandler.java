package com.DSL.fsm.handler;

import com.DSL.fsm.Context;
import com.DSL.nlu.IntentResult;

public interface STATEHandler {
    String handle(IntentResult intentResult, Context context);
}
