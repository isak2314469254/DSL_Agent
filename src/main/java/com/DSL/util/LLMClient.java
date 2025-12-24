package com.DSL.util;
import com.DSL.nlu.IntentResult;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;


public class LLMClient {

    // 调用API
    public static String callAPI(String userInput) throws Exception{
        String systemPrompt =
                """
                        你是一个意图识别模块。需要根据用户输入识别其意图，
                        请严格返回如下 JSON，不要输出多余文字：
                        { "intent": "ASK_WEATHER|ASK_NEWS|GREETING|UNKNOWN|GOODBYE|WEATHER_WITH_LOCATION" 
                          "city": "北京"
                        }
                        如果用户询问了具体某地天气，则将city中的北京替换为制定项
                        """;
        // todo:城市查询目前还在考虑是默认处理还是必要条件

        String finalPrompt = systemPrompt + "用户输入：" + userInput;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(new URI("https://api.deepseek.com"))
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer sk-737e48bf07c54689bb77d5929d56f3dc")
                .POST(HttpRequest.BodyPublishers.ofString("{\"prompt\":\"" + finalPrompt + "\"}"))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }

}
