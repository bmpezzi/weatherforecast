package com.apple.weatherforecast.controller;

import com.apple.weatherforecast.service.WeatherService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("weather")
@RequiredArgsConstructor
public class WeatherController {
    private final WeatherService weatherService;

    @GetMapping(value = "/{zipCode}", produces = "text/html")
    public ResponseEntity<String> getWeather(@PathVariable(name = "zipCode") String zipCode) {
        return ResponseEntity.ok(weatherService.getCurrentWeather(zipCode));
    }

    @GetMapping(value = "/{zipCode}/additional", produces = "text/html")
    public ResponseEntity<String> getAdditionalWeather(@PathVariable(name = "zipCode") String zipCode) {
        return ResponseEntity.ok(weatherService.getAdditionalWeather(zipCode));
    }
}
