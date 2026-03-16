package com.apple.weatherforecast.integration.weather.dto.response;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class WeatherResponseDTO {
    @JsonAlias("current_units")
    private CurrentUnitsDTO currentUnits;
    private CurrentWeatherDTO current;
    @JsonAlias("daily_units")
    private DailyUnitsDTO dailyUnits;
    private DailyWeatherDTO daily;
    private boolean fromCache;
}
