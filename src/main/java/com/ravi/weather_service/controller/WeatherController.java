package com.ravi.weather_service.controller;

import com.ravi.weather_service.entity.Weather;
import com.ravi.weather_service.service.CacheInspectionService;
import com.ravi.weather_service.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    @Autowired
    private WeatherService weatherService;

    @Autowired
    private CacheInspectionService cacheInspectionService;

    @PostMapping
    public Weather addWeather(@RequestBody Weather weather){
        return weatherService.addWeather(weather);
    }

    @GetMapping("/{city}")
    public String getWeatherByCity(@PathVariable String city){
        return weatherService.getWeatherByCity(city);
    }

    @PutMapping("/{city}")
    public String updateWeather(@PathVariable String city, @RequestParam String forecast){
        return weatherService.updateWeather(city, forecast);
    }

    @DeleteMapping("/{city}")
    public ResponseEntity deleteWeather(@PathVariable String city){
        weatherService.deleteWeather(city);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/cacheData")
    public void getCacheDate() {
        cacheInspectionService.printCacheContent("weather");
    }
}
