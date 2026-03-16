package com.apple.weatherforecast.integration.weather.dto.response;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class CurrentWeatherDTO {
    @JsonAlias("temperature_2m")
    private double temperature2m;
    @JsonAlias("relative_humidity_2m")
    private int relativeHumidity2m;
    @JsonAlias("apparent_temperature")
    private double apparentTemperature;
    private double precipitation;
}
