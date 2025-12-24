package com.DSL.util;


import com.DSL.nlu.IntentResult;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Iterator;
import java.util.Map;

public class NLUResponseParser {
    // 注意，content是JSON字符串而不是JSON对象

    private static final ObjectMapper mapper = new ObjectMapper();
    public static IntentResult parseIntentResult(String originBody) throws Exception{
        JsonNode root = mapper.readTree(originBody);
        // 1. 错误保护
        if (root.has("error")) {
            throw new RuntimeException("LLM API error: " + root.get("error"));
        }

        // 2. choices 校验
        JsonNode choices = root.path("choices");
        if (!choices.isArray() || choices.isEmpty()) {
            throw new RuntimeException("Invalid response: choices empty");
        }

        // 3. 取 content（这是 JSON 字符串！）
        JsonNode contentNode = choices.get(0)
                .path("message")
                .path("content");

        if (contentNode.isMissingNode()) {
            throw new RuntimeException("Missing message.content");
        }

        String contentText = contentNode.asText();
        // contentText == {"intent": "ASK_WEATHER", "city": "北京"}

        // 4. 第二次 parse
        JsonNode intentJson = mapper.readTree(contentText);

        String intent = intentJson.path("intent").asText();
        if (intent == null || intent.isEmpty()) {
            throw new RuntimeException("Intent missing");
        }

        IntentResult result = new IntentResult(intent);

        // 5. 通用参数填充（支持 city / category / 以后任意字段）
        intentJson.fields().forEachRemaining(entry -> {
            if (!"intent".equals(entry.getKey())) {
                result.addParameter(entry.getKey(), entry.getValue().asText());
            }
        });

        return result;
    }
}
