package nlu;

import com.DSL.service.NewsService;

public class StubNewsService implements NewsService {
    @Override
    public String getNews(String category){
        return "我是大萝卜";
    }
}
