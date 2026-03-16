package com.apple.weatherforecast.config


import com.apple.weatherforecast.config.key.CoordinatesKey
import com.apple.weatherforecast.integration.coordinates.dto.CoordinatesDTO
import com.apple.weatherforecast.integration.weather.dto.response.WeatherResponseDTO
import com.apple.weatherforecast.specification.AbstractTest
import org.cache2k.extra.spring.SpringCache2kCacheManager
import org.springframework.cache.Cache.ValueWrapper
import org.springframework.cache.CacheManager
import org.springframework.context.annotation.AnnotationConfigApplicationContext
import org.springframework.core.annotation.Order

@Order(1)
class CachingConfigSpec extends AbstractTest {
    AnnotationConfigApplicationContext context
    CacheManager cacheManager

    void setup() {
        context = new AnnotationConfigApplicationContext(CachingConfig.class)
        cacheManager = context.getBean(CacheManager.class)
        cacheManager.getCacheNames().each { cacheName ->
            cacheManager.getCache(cacheName).clear()
        }
    }

    def "test CacheManager configuration"() {
        expect:
        cacheManager != null
        cacheManager instanceof SpringCache2kCacheManager

        and:
        def coordinatesCache = cacheManager.getCache("coordinates")
        coordinatesCache != null

        and:
        def weatherCache = cacheManager.getCache("weather")
        weatherCache != null

        when:
        def coordinatesKey = new CoordinatesKey(latitude: "40.7128", longitude: "-74.0060")
        def coordinatesDTO = new CoordinatesDTO()
        coordinatesCache.put(coordinatesKey, coordinatesDTO)

        then:
        ValueWrapper valueWrapper = coordinatesCache.get(coordinatesKey)
        valueWrapper != null
        valueWrapper.get() == coordinatesDTO

        when:
        def weatherResponseDTO = new WeatherResponseDTO()
        weatherCache.put(coordinatesKey, weatherResponseDTO)

        then:
        ValueWrapper valueWrapper2 = weatherCache.get(coordinatesKey)
        valueWrapper2 != null
        valueWrapper2.get() == weatherResponseDTO

        cleanup:
        context.close()
    }
}
