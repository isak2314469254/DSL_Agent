package com.DSL.fsm.handler;

import com.DSL.fsm.Context;
import com.DSL.nlu.IntentResult;
import com.DSL.service.APIWetherService;
import com.DSL.service.WeatherService;

public class WeatherHandler implements STATEHandler{

    @Override
    public String handle(IntentResult intentResult, Context context) {
        String city = intentResult.getParameter("city");
        // TODO 调用天气API
        // TODO context利用上
        WeatherService weatherService = new APIWetherService();
        String weather = weatherService.fetchWeather(city);
        String result = "今天" + city + "天气是" + weather;
        return result;
    }

}
