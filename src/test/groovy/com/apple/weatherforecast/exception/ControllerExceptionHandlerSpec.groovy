package com.apple.weatherforecast.exception

import com.apple.weatherforecast.specification.AbstractTest
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity

class ControllerExceptionHandlerSpec extends AbstractTest {
    def "test handleException"() {
        given:
        def exceptionHandler = new ControllerExceptionHandler()
        def exception = new Exception("Test exception")

        when:
        ResponseEntity<String> response = exceptionHandler.handleException(exception)

        then:
        response.statusCode == HttpStatus.INTERNAL_SERVER_ERROR
        response.body == "An error occurred"
    }
}
