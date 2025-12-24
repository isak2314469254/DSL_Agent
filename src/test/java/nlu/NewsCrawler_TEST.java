package nlu;

import com.DSL.util.NewsCrawler;
import org.junit.Test;

public class NewsCrawler_TEST {
    @Test
    public void test() throws Exception{
        String news = NewsCrawler.crawlNews();
        System.out.println(news);
    }
}
