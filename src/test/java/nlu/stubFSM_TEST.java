package nlu;

import com.DSL.fsm.Context;
import com.DSL.fsm.Manager;
import com.DSL.fsm.State;
import com.DSL.nlu.IntentResult;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class stubFSM_TEST {
    @Test
    public void FSMtest() {
        Manager fsm = new Manager();
        fsm.register(State.START, new stubSTATEHandler("START->OK!"));
        fsm.register(State.FETCH_WEATHER, new stubSTATEHandler("FETCH_WEATHER->OK!"));
        fsm.register(State.FETCH_NEWS, new stubSTATEHandler("FETCH_NEWS->OK!"));

        // 从START开始处理一个天气意图
        IntentResult intent = new IntentResult("ASK_WEATHER");
        Context context = new Context(State.START);
        String reply = fsm.handle(intent, context);

        assertEquals("START->OK!", reply);
        assertEquals(State.FETCH_WEATHER, fsm.getCurrentState());

        // 接下来处理Fetch_Weather状态
        IntentResult intent2 = new IntentResult("ASK_WEATHER");
        String reply2 = fsm.handle(intent2, context);

        assertEquals("FETCH_WEATHER->OK!", reply2);
        assertEquals(State.START, fsm.getCurrentState());
    }
}
