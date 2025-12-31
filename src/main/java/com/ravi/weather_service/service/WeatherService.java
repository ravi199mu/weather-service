package com.ravi.weather_service.service;

import com.ravi.weather_service.entity.Weather;
import com.ravi.weather_service.repository.WeatherRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class WeatherService {

    @Autowired
    public WeatherRepository weatherRepository;


    public Weather addWeather(Weather weather){
        return weatherRepository.save(weather);
    }

    @Cacheable(value = "weather", key = "#city")
    public String getWeatherByCity(String city){
        System.out.println("fetching data from db for :"+city);
        Optional<Weather> weather = weatherRepository.findByCity(city);
        return weather.map(Weather::getForecast).orElse("Weather data is not available");
    }

    @CachePut(value = "weather", key = "#city")
    public String updateWeather(String city, String updatedWeather){
        weatherRepository.findByCity(city).ifPresent(weather1 -> {
            weather1.setForecast(updatedWeather);
            weatherRepository.save(weather1);
        });
        return updatedWeather;
    }

    @CacheEvict(value = "weather", key = "#city")
    @Transactional
    public void deleteWeather(String city){
        weatherRepository.deleteByCity(city);
    }
}
