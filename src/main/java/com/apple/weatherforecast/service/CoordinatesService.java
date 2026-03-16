package com.apple.weatherforecast.service;

import com.apple.weatherforecast.integration.coordinates.CoordinatesClient;
import com.apple.weatherforecast.integration.coordinates.dto.CoordinatesDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CoordinatesService {
    private final CoordinatesClient coordinatesClient;

    public CoordinatesDTO getCoordinates(String zipCode) {
        return coordinatesClient.getCoordinates(zipCode).getFirst();
    }
}
