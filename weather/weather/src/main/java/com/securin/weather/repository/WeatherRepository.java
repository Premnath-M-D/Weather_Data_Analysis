package com.securin.weather.repository;

import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import com.securin.weather.entity.WeatherData;
public interface WeatherRepository extends JpaRepository<WeatherData, Long>{
	List<WeatherData> findByConds(String conds, Sort sort);
    List<WeatherData> findByTempmBetween(Double min, Double max, Sort sort);
}
