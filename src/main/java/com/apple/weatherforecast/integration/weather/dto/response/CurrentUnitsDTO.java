package com.apple.weatherforecast.integration.weather.dto.response;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class CurrentUnitsDTO {
    private String time;
    private String interval;
    @JsonAlias("temperature_2m")
    private String temperature2m;
    @JsonAlias("relative_humidity_2m")
    private String relativeHumidity2m;
    @JsonAlias("apparent_temperature")
    private String apparentTemperature;
    private String precipitation;
}
