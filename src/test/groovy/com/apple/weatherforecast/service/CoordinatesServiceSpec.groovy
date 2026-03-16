package com.apple.weatherforecast.service

import com.apple.weatherforecast.integration.coordinates.CoordinatesClient
import com.apple.weatherforecast.integration.coordinates.dto.CoordinatesDTO
import com.apple.weatherforecast.specification.AbstractTest

class CoordinatesServiceSpec extends AbstractTest {
    def coordinatesClient = Mock(CoordinatesClient)
    def coordinatesService = new CoordinatesService(coordinatesClient)

    def "test getCoordinates"() {
        given:
        def postalcode = "95095"
        def coordinatesDTO = new CoordinatesDTO(latitude: "40.7128", longitude: "-74.0060")
        coordinatesClient.getCoordinates(postalcode) >> Arrays.asList(coordinatesDTO)

        when:
        def result = coordinatesService.getCoordinates(postalcode)

        then:
        result == coordinatesDTO
    }
}
