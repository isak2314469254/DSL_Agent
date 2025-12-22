package com.DSL.nlu;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.DSL.util.LLMClient;

/**
 * 调用大模型来解释用户意图
 */
public class LLMNLU implements NLU{

    @Override
    public IntentResult parseIntent(String userInput){
        //  调用大模型，返回的是固定格式的json
        try {
            IntentResult result = callLLMApi(userInput);
            return result;
        }
        catch (NLUException e){
            IntentResult result = new IntentResult("UNKNOW");
            return result;
        }
    }

    private IntentResult callLLMApi(String userInput) throws NLUException{
        // todo: 调用大模型，返回固定格式的json
        try {
            String originalJson = LLMClient.callAPI(userInput);
            ObjectMapper mapper = new ObjectMapper();
            IntentResult result = mapper.readValue(originalJson, IntentResult.class);
            return result;
        }
        catch (Exception e){
            throw new NLUException("LLM 意图识别失败", e);
        }
    }
}
