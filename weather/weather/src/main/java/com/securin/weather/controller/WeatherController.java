package com.securin.weather.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.securin.weather.entity.WeatherData;
import com.securin.weather.repository.WeatherRepository;
import com.securin.weather.service.WeatherService;

@RestController
@RequestMapping("/weather")
public class WeatherController {
	@Autowired
    private WeatherService service;
    @Autowired
    private WeatherRepository rep;
    @PostMapping("/upload")
    public String uploadFile(@RequestParam("file") MultipartFile file) {
        service.saveFromCSV(file);
        return "Weather data uploaded successfully!";
    }
    @PostMapping("/single")
    public WeatherData adddata(@RequestBody WeatherData wd ) {
    	return rep.save(wd);
    }
    @GetMapping
    public List<WeatherData> getAll(
            @RequestParam(required = false) String sortBy,
            @RequestParam(required = false, defaultValue = "asc") String direction) {
        if (sortBy != null) {
            Sort sort = direction.equalsIgnoreCase("desc")? Sort.by(sortBy).descending(): Sort.by(sortBy).ascending();
            return rep.findAll(sort);
        }
        return rep.findAll();
    }
    @GetMapping("/{id}")
    public WeatherData getById(@PathVariable Long id) {
        return rep.findById(id).orElse(null);
    }
    @PutMapping("/{id}")
    public WeatherData updateWeather(@PathVariable Long id,@RequestBody WeatherData up) {
        WeatherData existing = rep.findById(id).orElseThrow(() -> new RuntimeException("Weather record not found"));
        existing.setDatetimeUtc(up.getDatetimeUtc());
        existing.setConds(up.getConds());
        existing.setTempm(up.getTempm());
        existing.setHum(up.getHum());
        existing.setPressurem(up.getPressurem());
        existing.setWspdm(up.getWspdm());
        return rep.save(existing);
    }
    @DeleteMapping("/soft/{id}")
    public String softDelete(@PathVariable Long id) {
        WeatherData weather = rep.findById(id)
                .orElseThrow(() -> new RuntimeException("Weather record not found"));
        weather.setIsDeleted(true);
        rep.save(weather);
        return "Weather record soft deleted";
    }
    @GetMapping("/filter")
    public List<WeatherData> filterWeather(
            @RequestParam(required = false) String conds,
            @RequestParam(required = false) Double minTemp,
            @RequestParam(required = false) Double maxTemp,
            @RequestParam(required = false) String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {
    			return service.filterAndSort(conds, minTemp, maxTemp, sortBy, direction);
    }
}
