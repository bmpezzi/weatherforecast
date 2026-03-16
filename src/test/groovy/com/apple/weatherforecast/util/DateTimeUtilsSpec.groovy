package com.apple.weatherforecast.util

import com.apple.weatherforecast.specification.AbstractTest

class DateTimeUtilsSpec extends AbstractTest {

    def "test getTime"() {
        expect:
        new DateTimeUtils().getTime(totalSeconds) == expectedTime

        where:
        totalSeconds || expectedTime
        3661         || "01:01:01"
        7322         || "02:02:02"
        0            || "00:00:00"
    }

    def "test getFormattedLocalDate"() {
        given:
        def dateTimeUtils = new DateTimeUtils()

        expect:
        dateTimeUtils.getFormattedLocalDate(date, inputPattern, outputPattern) == expectedFormattedDate

        where:
        date         | inputPattern     | outputPattern | expectedFormattedDate
        "2023-10-01" | "yyyy-MM-dd"     | "MMM dd"      | "Oct 01"
        "2023-12-25" | "yyyy-MM-dd"     | "MMM dd"      | "Dec 25"
    }
}
