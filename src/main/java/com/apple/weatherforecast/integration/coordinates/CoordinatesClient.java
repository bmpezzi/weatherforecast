package com.apple.weatherforecast.integration.coordinates;

import com.apple.weatherforecast.integration.coordinates.dto.CoordinatesDTO;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Cacheable(value = "coordinates", key = "#postalcode")
@FeignClient(name = "CoordinatesIntegrationClient", url = "https://nominatim.openstreetmap.org")
public interface CoordinatesClient {
    @GetMapping(value = "/search?format=json", consumes = "application/json", produces = "application/json")
    List<CoordinatesDTO> getCoordinates(@RequestParam String postalcode);
}
