package nlu;

import com.DSL.service.WeatherService;

public class  StubWeatherService implements WeatherService {
    @Override
    public String fetchWeather(String city) {
        // TODO Auto-generated method stub
        return "晴天";
    }
}
