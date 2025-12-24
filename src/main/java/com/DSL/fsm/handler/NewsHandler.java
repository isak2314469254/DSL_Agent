package com.DSL.fsm.handler;

import com.DSL.fsm.Context;
import com.DSL.nlu.IntentResult;
import com.DSL.service.CrawlerNewsService;
import com.DSL.service.NewsService;

import java.util.HashMap;
import java.util.Map;

public class NewsHandler implements STATEHandler{

    private final Map<String,String> defaultParams;

    // 构造器
    public NewsHandler(Map<String,String> defaultParams){
        this.defaultParams = defaultParams;
    }

    @Override
    public String handle(IntentResult intentResult, Context context) {
        // TODO 这目前还是个测试桩
        // 复制默认参数
        Map<String,String> params = new HashMap<>(defaultParams);
        String category = params.get("category");
        String date = params.get("date");

        // 覆盖用户提供的参数
        if (intentResult.getParameter("category") != null) {
            category = intentResult.getParameter("category");
        }
        if (intentResult.getParameter("date") != null) {
            date = intentResult.getParameter("date");
        }


        NewsService newsService = new CrawlerNewsService();
        String news = newsService.getNews(category);
        String result = date+ "有以下" + category + "新闻：\n" + news;
        return result;
    }
}
