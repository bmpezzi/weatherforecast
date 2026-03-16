package com.apple.weatherforecast.integration.weather.dto.response;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class DailyUnitsDTO {
    private String time;
    @JsonAlias("temperature_2m_max")
    private String temperature2mMax;
    @JsonAlias("temperature_2m_min")
    private String temperature2mMin;
    private String sunrise;
    private String sunset;
    @JsonAlias("daylight_duration")
    private String daylightDuration;
    @JsonAlias("sunshine_duration")
    private String sunshineDuration;
    @JsonAlias("uv_index_max")
    private String uvIndexMax;
}
