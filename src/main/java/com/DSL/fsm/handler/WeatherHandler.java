package com.DSL.fsm.handler;

import com.DSL.fsm.Context;
import com.DSL.nlu.IntentResult;
import com.DSL.service.APIWeatherService;
import com.DSL.service.WeatherService;

import java.util.HashMap;
import java.util.Map;

public class WeatherHandler implements STATEHandler{

    // 之后可以扩充变量，包括日期之类的
    private final Map<String,String> defaultParams;
    // 构造器
    public WeatherHandler(Map<String,String> defaultParams) {
        this.defaultParams = new HashMap<>(defaultParams);

    }

    public Map<String,String> getDefaultParams(){
        return defaultParams;
    }

    @Override
    public String handle(IntentResult intentResult, Context context) {
        // 复制默认参数
        Map<String,String> params = new HashMap<>(defaultParams);
        String city = params.get("city");
        String date = params.get("date");
        // 覆盖用户提供的参数
        if (intentResult.getParameter("city") != null) {
            city = intentResult.getParameter("city");
        }
        if (intentResult.getParameter("date") != null) {
            date = intentResult.getParameter("date");
        }
        // TODO 调用天气API
        // TODO context利用上，记得默认和覆盖
        WeatherService weatherService = new APIWeatherService();
        String weather = weatherService.fetchWeather(city);
        String result = date + city + "天气是" + weather;
        return result;
    }

}
