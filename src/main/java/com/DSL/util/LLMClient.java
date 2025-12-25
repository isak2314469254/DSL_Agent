package com.DSL.util;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;


public class LLMClient {
    private static final String apiKey = "sk-737e48bf07c54689bb77d5929d56f3dc";
    private static final String URL = "https://api.deepseek.com/chat/completions";

    // 调用API
    public static String callAPI(String userInput) throws Exception{

        String systemContent = "你是一个意图识别模块。需要根据用户输入识别其意图，请严格返回如下 JSON，不要输出多余文字："
                + "{\"intent\": \"ASK_WEATHER|ASK_NEWS|UNKNOWN\", \"city\": \"  \"}"
                + "intent项必须存在，当用户未询问，则不用生成city或者其它项并返回"
                + "即此时只需返回{\"intent\": \"ASK_WEATHER|ASK_NEWS|UNKNOWN\"}即可"
                + "如果用户询问了具体某地天气，则将city中的项目替换为指定项"
                + "如果还有其它因素也如上列出，比如如果询问的是今天天气，就加入date: 今天"
                + "还有比如新闻类别为 category: 时政"
                + "只要是相关因素就列出，不要太死板";

        Map<String, Object> systemMsg = new HashMap<>();
        systemMsg.put("role", "system");
        systemMsg.put("content", systemContent);

        Map<String, Object> userMsg = new HashMap<>();
        userMsg.put("role", "user");
        userMsg.put("content", userInput);

        Map<String, Object> body = new HashMap<>();
        body.put("model", "deepseek-chat");
        body.put("messages", Arrays.asList(systemMsg, userMsg));
        body.put("stream", false);

        // 转成 JSON 字符串
        ObjectMapper mapper = new ObjectMapper();
        String systemPrompt = mapper.writeValueAsString(body);

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(new URI(URL))
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + apiKey)
                .POST(HttpRequest.BodyPublishers.ofString(systemPrompt))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
//        System.out.println("=== Raw API Response ===");
//        System.out.println(response.body());
//        System.out.println("========================");
        return response.body();
    }

}
