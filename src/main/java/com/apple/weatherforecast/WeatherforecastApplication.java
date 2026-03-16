package com.apple.weatherforecast;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class WeatherforecastApplication {
	public static void main(String[] args) {
		SpringApplication.run(WeatherforecastApplication.class, args);
	}
}
