package com.DSL.util;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;



public class NewsCrawler {
    public static String crawlNews() throws Exception {
        // 抓取页面
        String url = "https://news.sina.com.cn/";
        Document doc = (Document) Jsoup.connect(url)
                .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/58.0.3029.110 Safari/537.3")
                .timeout(5000)
                .get();

        // 提取新闻
        Elements news = doc.select("div.blk_main_li ul.uni-blk-list02 li a");
        String newsContent = "";
        for (Element element : news) {
            newsContent += element.text() + "\n";
        }
        return newsContent;
    }
}

