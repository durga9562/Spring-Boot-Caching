package com.caching.weather_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.caching.weather_service.entity.WeatherLog;

public interface WeatherLogRepository extends JpaRepository<WeatherLog, Long> {
}
