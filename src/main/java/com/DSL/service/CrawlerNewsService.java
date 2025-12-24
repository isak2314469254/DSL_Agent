package com.DSL.service;

import com.DSL.util.NewsCrawler;

// todo 这里是暂时使用的测试桩
public class CrawlerNewsService implements NewsService {
    @Override
    public String getNews(String category)  {
        try {
            String news = NewsCrawler.crawlNews();
            return news;
        }
        catch (Exception e) {
            return "新闻获取失败";
        }
    }
}