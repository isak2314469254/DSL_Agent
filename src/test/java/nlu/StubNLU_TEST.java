package nlu;

import com.DSL.nlu.IntentResult;
import com.DSL.nlu.NLU;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class StubNLU_TEST {

    @Test
    public void testWeatherIntent(){
        NLU nlu  = new StubNLU();
        String input = "今天天气如何";
        IntentResult intentResult = nlu.parseIntent(input);

        assertEquals("ASK_WEATHER",intentResult.getIntent());
        assertEquals("北京",intentResult.getParameter("city"));
    }

    @Test
    public void testNEWSIntent(){
        NLU nlu  = new StubNLU();
        String input = "新闻头条";
        IntentResult intentResult = nlu.parseIntent(input);
        assertEquals("ASK_NEWS",intentResult.getIntent());
    }

}
