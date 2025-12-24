package nlu;

import com.DSL.fsm.Context;
import com.DSL.fsm.handler.STATEHandler;
import com.DSL.nlu.IntentResult;

public class StubSTATEHandler implements STATEHandler {
    private final  String reply;
    public StubSTATEHandler(String reply) {
        this.reply = reply;
    }

    @Override
    public String handle(IntentResult intentResult, Context context) {
        return reply;
    }
}
