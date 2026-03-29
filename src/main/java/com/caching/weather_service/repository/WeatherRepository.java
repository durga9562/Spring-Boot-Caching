package com.caching.weather_service.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.caching.weather_service.entity.Weather;

import java.util.Optional;

public interface WeatherRepository extends JpaRepository<Weather, Long> {

    Optional<Weather> findByCity(String city);
    void deleteByCity(String city);
}
