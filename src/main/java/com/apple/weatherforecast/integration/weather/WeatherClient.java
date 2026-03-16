package com.apple.weatherforecast.integration.weather;

import com.apple.weatherforecast.integration.weather.dto.response.WeatherResponseDTO;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Cacheable(value = "weather", key="{ #latitude, #longitude }")
@FeignClient(name = "WeatherIntegrationClient", url = "https://api.open-meteo.com/v1")
public interface WeatherClient {
    @GetMapping(value = "/forecast", consumes = "application/json", produces = "application/json")
    WeatherResponseDTO getWeather(@RequestParam String latitude,
                                  @RequestParam String longitude,
                                  @RequestParam List<String> hourly,
                                  @RequestParam List<String> current,
                                  @RequestParam List<String> daily);
}
