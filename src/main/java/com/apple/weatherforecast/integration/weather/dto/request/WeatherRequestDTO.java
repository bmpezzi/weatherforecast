package com.apple.weatherforecast.integration.weather.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class WeatherRequestDTO {
    private String latitude;
    private String longitude;
    private List<String> hourly;
    private List<String> current;
    private List<String> daily;
}
