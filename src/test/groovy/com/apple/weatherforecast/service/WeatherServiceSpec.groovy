package com.apple.weatherforecast.service

import com.apple.weatherforecast.integration.coordinates.dto.CoordinatesDTO
import com.apple.weatherforecast.integration.weather.WeatherClient
import com.apple.weatherforecast.integration.weather.dto.response.WeatherResponseDTO
import com.apple.weatherforecast.specification.AbstractTest
import com.apple.weatherforecast.util.ResponseGeneratorUtils

class WeatherServiceSpec extends AbstractTest {
    def coordinatesService = Mock(CoordinatesService)
    def weatherClient = Mock(WeatherClient)
    def responseGeneratorUtils = Mock(ResponseGeneratorUtils)
    def weatherService = new WeatherService(coordinatesService, weatherClient, responseGeneratorUtils)

    def "test getCurrentWeather"() {
        given:
        def postalcode = "95095"
        def coordinatesDTO = new CoordinatesDTO(latitude: "40.7128", longitude: "-74.0060")
        coordinatesService.getCoordinates(postalcode) >> coordinatesDTO

        def weatherResponseDTO = Mock(WeatherResponseDTO)
        weatherClient.getWeather(_, _, _, _, _) >> weatherResponseDTO

        def result = """
            <html><body>
            <h1>Current Weather</h1>
            <p>Current temperature is 28.4 °C</p>
            <p>Apparent temperature is 31.9 °C</p>
            <p>Relative humidity is 60 %</p>
            <p>Precipitation is 0.0 mm</p>
            </body></html>
        """
        responseGeneratorUtils.generateCurrentWeatherResponse(weatherResponseDTO) >> result

        when:
        def response = weatherService.getCurrentWeather(postalcode)

        then:
        result == response
    }

    def "test getAdditionalWeather"() {
        given:
        def postalcode = "95095"
        def coordinatesDTO = new CoordinatesDTO(latitude: "40.7128", longitude: "-74.0060")
        coordinatesService.getCoordinates(postalcode) >> coordinatesDTO

        def weatherResponseDTO = Mock(WeatherResponseDTO)
        weatherClient.getWeather(_, _, _, _, _) >> weatherResponseDTO

        def result = """
            <table border='1'>
                <tr>
                    <th>Climate info</th>
                    <th>Mar 13</th>
                    <th>Mar 14</th>
                    <th>Mar 15</th>
                    <th>Mar 16</th>
                    <th>Mar 17</th>
                    <th>Mar 18</th>
                    <th>Mar 19</th>
                </tr>
                <tr>
                    <td>Max Temperature</td>
                    <td>35.2°C</td>
                    <td>36.3°C</td>
                    <td>37.3°C</td>
                    <td>38.4°C</td>
                    <td>39.3°C</td>
                    <td>37.8°C</td>
                    <td>36.5°C</td>
                </tr>
                <tr>
                    <td>Min Temperature</td>
                    <td>21.1°C</td>
                    <td>21.9°C</td>
                    <td>20.9°C</td>
                    <td>20.5°C</td>
                    <td>21.5°C</td>
                    <td>23.2°C</td>
                    <td>24.1°C</td>
                </tr>
                <tr>
                    <td>Daylight Duration</td>
                    <td>11:59:40</td>
                    <td>12:00:44</td>
                    <td>12:01:49</td>
                    <td>12:02:53</td>
                    <td>12:03:57</td>
                    <td>12:05:02</td>
                    <td>12:06:06</td>
                </tr>
                <tr>
                    <td>Sunshine Duration</td>
                    <td>11:00:00</td>
                    <td>11:00:48</td>
                    <td>11:06:30</td>
                    <td>11:08:59</td>
                    <td>11:21:20</td>
                    <td>10:58:43</td>
                    <td>11:01:25</td>
                </tr>
                <tr>
                    <td>UV Index Max</td>
                    <td>8.5</td>
                    <td>8.55</td>
                    <td>8.6</td>
                    <td>8.65</td>
                    <td>8.7</td>
                    <td>8.7</td>
                    <td>8.25</td>
                </tr>
            </table>
        """
        responseGeneratorUtils.generateAdditionalWeatherResponse(weatherResponseDTO) >> result

        when:
        def response = weatherService.getAdditionalWeather(postalcode)

        then:
        result == response
    }
}
