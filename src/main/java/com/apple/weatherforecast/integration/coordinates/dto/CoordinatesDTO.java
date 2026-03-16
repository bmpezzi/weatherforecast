package com.apple.weatherforecast.integration.coordinates.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class CoordinatesDTO {
    @JsonAlias("lat")
    private String latitude;
    @JsonAlias("lon")
    private String longitude;
}
