package nlu;

import com.DSL.dsl.DSLLoader;
import com.DSL.fsm.Manager;
import com.DSL.fsm.State;
import com.DSL.fsm.handler.STATEHandler;
import com.DSL.fsm.handler.WeatherHandler;
import org.junit.Test;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.*;

public class DSLLoader_TEST {
    @Test
    public void test() throws Exception {
        Map<State, STATEHandler> handlers;
        Manager manager = new Manager();
        DSLLoader loader = new DSLLoader(manager);

        // 第二次测试，测试是否文件没读到
        String filePath = "src/test/resources/DSL_TEST.yml";
        List<String> lines = Files.readAllLines(Paths.get(filePath));
        System.out.println("读取文件行数：" + lines.size());
        for (String line : lines) {
            System.out.println(line);
        }

        handlers = loader.buildHandlers(filePath);
        // 1. 检查 map 是否不为空
        assertNotNull(handlers);
        assertFalse(handlers.isEmpty());

        // 第三次测试，输出关键State，发现只存在ERRORState，说明buildHandlers失败
        // 通过调试发现引用的createHandlerForAction方法执行出错，发现是DSLConfig中的getRules调用过DSLMap中的valueOf了
        // 经过修改，现确保DSLRule存储的即为intent -> State的映射，且DSLMap的映射转为String -> State的映射
        // 第四次测试，发现最后一个rule忘记收尾了，重新加入了rule加入
        System.out.println("关键State:");
        for (State state : handlers.keySet()) {
            System.out.println(state);
        }

        // 2. 检查关键 State 是否存在
        assertTrue(handlers.containsKey(State.FETCH_WEATHER));
        assertTrue(handlers.containsKey(State.FETCH_NEWS));

        // 3. 检查 Handler 类型
        STATEHandler weatherHandler = handlers.get(State.FETCH_WEATHER);
        assertEquals(WeatherHandler.class, weatherHandler.getClass());


        // 4. 检查默认参数
        WeatherHandler wh = (WeatherHandler) weatherHandler;
        assertEquals("北京", wh.getDefaultParams().get("city"));
        assertEquals("today", wh.getDefaultParams().get("date"));
        //新闻此处未检查，未写完


    }
}
