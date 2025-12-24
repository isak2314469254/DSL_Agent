package nlu;

import com.DSL.dsl.DSLLoader;
import com.DSL.fsm.Context;
import com.DSL.fsm.Manager;
import com.DSL.fsm.State;
import com.DSL.fsm.handler.STATEHandler;
import com.DSL.nlu.IntentResult;
import org.junit.Test;


import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class ManagerWeather_TEST {
    @Test
    public void ManagerWTest() throws Exception{
        System.out.println("TEST START");
        IntentResult intentResult  = new IntentResult("ASK_WEATHER");
        Context context = new Context();

        String FILE_PATH = "src/test/resources/DSL_TEST.yml";
        DSLLoader dslLoader = new DSLLoader();
        Map<State, STATEHandler> handlers = dslLoader.buildHandlers(FILE_PATH);
        Manager manager = new Manager(handlers);


        // 先初始化
        String first = manager.init(context);
        String reply = manager.handle(intentResult, context);


        // 检查默认参数是否生效
        assertTrue(reply.contains("北京"));

        // 检查 FSM 状态是否回到 START
        assertEquals(State.IDLE, manager.getCurrentState());
    }

    @Test
    public void ManagerWTest2() throws Exception{
        System.out.println("TEST START");
        IntentResult intentResult = new IntentResult("ASK_WEATHER");

        intentResult.addParameter("city","上海");
        String FILE_PATH = "src/test/resources/DSL_TEST.yml";
        DSLLoader dslLoader = new DSLLoader();
        Map<State, STATEHandler> handlers = dslLoader.buildHandlers(FILE_PATH);
        Manager manager = new Manager(handlers);
        Context context = new Context();
        String first = manager.init(context);
        String reply = manager.handle(intentResult, context);
        assertTrue(reply.contains("上海")); // 用户参数覆盖默认值
    }
}
