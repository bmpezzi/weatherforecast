package com.apple.weatherforecast.service;

import com.apple.weatherforecast.integration.coordinates.dto.CoordinatesDTO;
import com.apple.weatherforecast.integration.weather.WeatherClient;
import com.apple.weatherforecast.integration.weather.dto.request.WeatherRequestDTO;
import com.apple.weatherforecast.integration.weather.dto.response.WeatherResponseDTO;
import com.apple.weatherforecast.util.ResponseGeneratorUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WeatherService {
    private final CoordinatesService coordinatesService;
    private final WeatherClient weatherClient;
    private final ResponseGeneratorUtils responseGeneratorUtils;

    public String getCurrentWeather(String zipCode) {
        long start = System.currentTimeMillis();
        CoordinatesDTO coordinatesDTO = coordinatesService.getCoordinates(zipCode);
        WeatherRequestDTO weatherRequestDTO = buildWeatherRequestDTO(coordinatesDTO.getLatitude(), coordinatesDTO.getLongitude());
        WeatherResponseDTO weatherResponseDTO = weatherClient.getWeather(weatherRequestDTO.getLatitude(),
                weatherRequestDTO.getLongitude(),
                null,
                weatherRequestDTO.getCurrent(),
                weatherRequestDTO.getDaily());
        long end = System.currentTimeMillis();
        if (end-start<10) {
            weatherResponseDTO.setFromCache(true);
        }
        return responseGeneratorUtils.generateCurrentWeatherResponse(weatherResponseDTO);
    }

    public String getAdditionalWeather(String zipCode) {
        long start = System.currentTimeMillis();
        CoordinatesDTO coordinatesDTO = coordinatesService.getCoordinates(zipCode);
        WeatherRequestDTO weatherRequestDTO = buildWeatherRequestDTO(coordinatesDTO.getLatitude(), coordinatesDTO.getLongitude());
        WeatherResponseDTO weatherResponseDTO = weatherClient.getWeather(weatherRequestDTO.getLatitude(),
                weatherRequestDTO.getLongitude(),
                null,
                weatherRequestDTO.getCurrent(),
                weatherRequestDTO.getDaily());
        long end = System.currentTimeMillis();
        if (end-start<10) {
            weatherResponseDTO.setFromCache(true);
        }
        return responseGeneratorUtils.generateAdditionalWeatherResponse(weatherResponseDTO);
    }

    private WeatherRequestDTO buildWeatherRequestDTO(String latitude, String longitude) {
        return WeatherRequestDTO.builder()
                .latitude(latitude)
                .longitude(longitude)
                .current(buildCurrent())
                .daily(buildDaily())
                .build();
    }

    private List<String> buildCurrent() {
        return List.of("temperature_2m", "relative_humidity_2m", "apparent_temperature", "precipitation");
    }

    private List<String> buildDaily() {
        return List.of("temperature_2m_max", "temperature_2m_min", "daylight_duration", "sunshine_duration", "uv_index_max");
    }
}
