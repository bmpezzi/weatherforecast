package com.apple.weatherforecast.config.key;

import lombok.Data;

import java.io.Serializable;

@Data
public class CoordinatesKey implements Serializable {
    private String latitude;
    private String longitude;
}
