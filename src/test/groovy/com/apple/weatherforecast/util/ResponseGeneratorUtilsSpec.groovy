package com.apple.weatherforecast.util

import com.apple.weatherforecast.integration.weather.dto.response.*
import com.apple.weatherforecast.specification.AbstractTest

class ResponseGeneratorUtilsSpec extends AbstractTest {
    def dateTimeUtils = Mock(DateTimeUtils)
    def responseGeneratorUtils = new ResponseGeneratorUtils(dateTimeUtils)

    def "test generateCurrentWeatherResponse"() {
        given:
        def weatherResponseDTO = new WeatherResponseDTO(
                current: new CurrentWeatherDTO(temperature2m: 20.0, apparentTemperature: 18.0, relativeHumidity2m: 50, precipitation: 0.0),
                currentUnits: new CurrentUnitsDTO(temperature2m: "°C", apparentTemperature: "°C", relativeHumidity2m: "%", precipitation: "mm"),
                fromCache: true
        )

        when:
        def response = responseGeneratorUtils.generateCurrentWeatherResponse(weatherResponseDTO)

        then:
        response.contains("<h1>Current Weather</h1>")
        response.contains("Current temperature is 20.0 °C")
        response.contains("Apparent temperature is 18.0 °C")
        response.contains("Relative humidity is 50 %")
        response.contains("Precipitation is 0.0 mm")
    }

    def "test generateAdditionalWeatherResponse"() {
        given:
        def weatherResponseDTO = new WeatherResponseDTO(
                daily: new DailyWeatherDTO(
                        time: ["2023-10-01", "2023-10-02"],
                        temperature2mMax: [25.0d, 26.0d],
                        temperature2mMin: [15.0d, 16.0d],
                        daylightDuration: [36000.0d, 36100.0d],
                        sunshineDuration: [18000.0d, 18100.0d],
                        uvIndexMax: [5.0d, 6.0d]
                ),
                dailyUnits: new DailyUnitsDTO(
                        temperature2mMax: "°C",
                        temperature2mMin: "°C",
                        uvIndexMax: ""
                ),
                fromCache: true
        )

        dateTimeUtils.getFormattedLocalDate("2023-10-01", DateTimeUtils.YYYY_MM_DD, DateTimeUtils.MMM_DD) >> "Oct 01"
        dateTimeUtils.getFormattedLocalDate("2023-10-02", DateTimeUtils.YYYY_MM_DD, DateTimeUtils.MMM_DD) >> "Oct 02"
        dateTimeUtils.getTime(36000.0) >> "10:00:00"
        dateTimeUtils.getTime(36100.0) >> "10:01:40"
        dateTimeUtils.getTime(18000.0) >> "05:00:00"
        dateTimeUtils.getTime(18100.0) >> "05:01:40"

        when:
        def response = responseGeneratorUtils.generateAdditionalWeatherResponse(weatherResponseDTO)

        then:
        response.contains("<th>Oct 01</th>")
        response.contains("<th>Oct 02</th>")
        response.contains("<td>Max Temperature</td><td>25.0°C</td><td>26.0°C</td>")
        response.contains("<td>Min Temperature</td><td>15.0°C</td><td>16.0°C</td>")
        response.contains("<td>Daylight Duration</td><td>10:00:00</td><td>10:01:40</td>")
        response.contains("<td>Sunshine Duration</td><td>05:00:00</td><td>05:01:40</td>")
        response.contains("<td>UV Index Max</td><td>5.0</td><td>6.0</td>")
    }
}
