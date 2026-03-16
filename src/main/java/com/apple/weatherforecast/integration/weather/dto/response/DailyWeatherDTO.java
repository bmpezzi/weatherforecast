package com.apple.weatherforecast.integration.weather.dto.response;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;

import java.util.List;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class DailyWeatherDTO {
    private List<String> time;
    @JsonAlias("temperature_2m_max")
    private List<Double> temperature2mMax;
    @JsonAlias("temperature_2m_min")
    private List<Double> temperature2mMin;
    @JsonAlias("daylight_duration")
    private List<Double> daylightDuration;
    @JsonAlias("sunshine_duration")
    private List<Double> sunshineDuration;
    @JsonAlias("uv_index_max")
    private List<Double> uvIndexMax;
}
