package com.apple.weatherforecast.config;

import com.apple.weatherforecast.config.key.CoordinatesKey;
import com.apple.weatherforecast.integration.coordinates.dto.CoordinatesDTO;
import com.apple.weatherforecast.integration.weather.dto.response.WeatherResponseDTO;
import org.cache2k.extra.spring.SpringCache2kCacheManager;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.CachingConfigurer;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import java.util.concurrent.TimeUnit;

@Configuration
@EnableCaching
@PropertySource("classpath:application.properties")
public class CachingConfig implements CachingConfigurer {
  @Value("${cache.timeout.value}")
  private String timeoutValue;

  @Bean
  @Override
  public CacheManager cacheManager() {
    return new SpringCache2kCacheManager()
            .addCaches(
                    b->b.name("coordinates").keyType(String.class).valueType(CoordinatesDTO.class)
                            .expireAfterWrite(Long.parseLong(timeoutValue), TimeUnit.SECONDS)
                            .entryCapacity(5000),
                    b->b.name("weather").keyType(CoordinatesKey.class).valueType(WeatherResponseDTO.class)
                            .expireAfterWrite(Long.parseLong(timeoutValue), TimeUnit.SECONDS)
                            .entryCapacity(5000));
  }
}
