package nlu;

import com.DSL.nlu.IntentResult;
import com.DSL.nlu.NLU;

/**
 * 一个对应LLMNLU的测试桩
 */
public class StubNLU implements NLU {
    @Override
    public IntentResult parseIntent(String userInput){
        if (userInput.contains("天气")) {
            IntentResult result = new IntentResult("ASK_WEATHER");
            result.addParameter("city", "北京");
            return result;
        }
        if (userInput.contains("新闻")) {
            return new IntentResult("ASK_NEWS");
        }
        return new IntentResult("UNKNOWN");
    }
}
