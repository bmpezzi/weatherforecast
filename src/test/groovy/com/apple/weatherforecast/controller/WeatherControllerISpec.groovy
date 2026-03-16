package com.apple.weatherforecast.controller

import com.apple.weatherforecast.service.WeatherService
import com.apple.weatherforecast.specification.AbstractTest
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity

class WeatherControllerISpec extends AbstractTest {
    def weatherService = Mock(WeatherService)
    def weatherController = new WeatherController(weatherService)

    def "test getWeather"() {
        given:
        def zipCode = "95095"
        def weatherResponse = "<html><body><h1>Current Weather</h1><p>Current temperature is 28.4 ��C</p></body></html>"
        weatherService.getCurrentWeather(zipCode) >> weatherResponse

        when:
        ResponseEntity<String> response = weatherController.getWeather(zipCode)

        then:
        response.statusCode == HttpStatus.OK
        response.body == weatherResponse
    }

    def "test getAdditionalWeather"() {
        given:
        def zipCode = "95095"
        def additionalWeatherResponse = "<html><body><h1>Additional Weather</h1><p>Max Temperature is 35.2 °C</p></body></html>"
        weatherService.getAdditionalWeather(zipCode) >> additionalWeatherResponse

        when:
        ResponseEntity<String> response = weatherController.getAdditionalWeather(zipCode)

        then:
        response.statusCode == HttpStatus.OK
        response.body == additionalWeatherResponse
    }
}
