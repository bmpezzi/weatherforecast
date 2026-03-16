package com.apple.weatherforecast.util;

import com.apple.weatherforecast.integration.weather.dto.response.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ResponseGeneratorUtils {
    private static final String CLOSE_TD = "</td>";
    private static final String CLOSE_TR = "</tr>";

    private final DateTimeUtils dateTimeUtils;

    public String generateCurrentWeatherResponse(WeatherResponseDTO weatherResponseDTO) {
        CurrentWeatherDTO currentWeatherDTO = weatherResponseDTO.getCurrent();
        CurrentUnitsDTO currentUnitsDTO = weatherResponseDTO.getCurrentUnits();

        StringBuilder htmlResponse = new StringBuilder();
        htmlResponse.append("<html><body>");
        htmlResponse.append("<h1>Current Weather</h1>");
        if (weatherResponseDTO.isFromCache()) {
            htmlResponse.append("<h2>Loaded from cache</h2>");
        }
        htmlResponse.append("<p>").append(phraseBuilder("Current temperature is", currentWeatherDTO.getTemperature2m(), currentUnitsDTO.getTemperature2m())).append("</p>");
        htmlResponse.append("<p>").append(phraseBuilder("Apparent temperature is", currentWeatherDTO.getApparentTemperature(), currentUnitsDTO.getApparentTemperature())).append("</p>");
        htmlResponse.append("<p>").append(phraseBuilder("Relative humidity is", currentWeatherDTO.getRelativeHumidity2m(), currentUnitsDTO.getRelativeHumidity2m())).append("</p>");
        htmlResponse.append("<p>").append(phraseBuilder("Precipitation is", currentWeatherDTO.getPrecipitation(), currentUnitsDTO.getPrecipitation())).append("</p>");
        htmlResponse.append("</body></html>");

        return htmlResponse.toString();
    }

    private String phraseBuilder(String p1, Object p2, String p3) {
        return p1 + " " + p2 + " " + p3;
    }

    public String generateAdditionalWeatherResponse(WeatherResponseDTO weatherResponseDTO) {
        DailyWeatherDTO dailyWeatherDTO = weatherResponseDTO.getDaily();
        DailyUnitsDTO dailyUnitsDTO = weatherResponseDTO.getDailyUnits();

        StringBuilder tableRows = new StringBuilder();

        if (weatherResponseDTO.isFromCache()) {
            tableRows.append("<h2>Loaded from cache</h2>");
        }

        tableRows.append("<table border='1'>");

        // Header row with dates
        tableRows.append("<tr><th>Climate info</th>");
        for (String date : dailyWeatherDTO.getTime()) {
            tableRows.append("<th>").append(dateTimeUtils.getFormattedLocalDate(date, DateTimeUtils.YYYY_MM_DD, DateTimeUtils.MMM_DD)).append("</th>");
        }
        tableRows.append(CLOSE_TR);

        // Generate rows for each parameter
        appendRow(tableRows, "Max Temperature", dailyWeatherDTO.getTemperature2mMax(), dailyUnitsDTO.getTemperature2mMax(), false);
        appendRow(tableRows, "Min Temperature", dailyWeatherDTO.getTemperature2mMin(), dailyUnitsDTO.getTemperature2mMin(), false);
        appendRow(tableRows, "Daylight Duration", dailyWeatherDTO.getDaylightDuration(), "", true);
        appendRow(tableRows, "Sunshine Duration", dailyWeatherDTO.getSunshineDuration(), "", true);
        appendRow(tableRows, "UV Index Max", dailyWeatherDTO.getUvIndexMax(), dailyUnitsDTO.getUvIndexMax(), false);

        tableRows.append("</table>");
        return tableRows.toString();
    }

    private void appendRow(StringBuilder tableRows, String parameter, List<Double> values, String unit, boolean isDuration) {
        tableRows.append("<tr><td>").append(parameter).append(CLOSE_TD);
        for (Double value : values) {
            tableRows.append("<td>").append(isDuration ? dateTimeUtils.getTime(value) : value).append(unit).append(CLOSE_TD);
        }
        tableRows.append(CLOSE_TR);
    }
}
