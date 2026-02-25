package com.securin.weather.service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.securin.weather.entity.WeatherData;
import com.securin.weather.repository.WeatherRepository;

@Service
public class WeatherService {
	@Autowired
	private WeatherRepository rep;
	public void saveFromCSV(MultipartFile f) {
		try {
			BufferedReader br = new BufferedReader(new InputStreamReader(f.getInputStream()));
			
			String line;
			boolean fLine=true;
			while ((line = br.readLine()) != null) {
				System.out.println("LINE: " + line);
				String data[]=line.split(",");
				if(fLine) {
					fLine=false;
					continue;
				}
				WeatherData w=new WeatherData();
				w.setDatetimeUtc(data[0]);
	            w.setConds(data[1]);
	            w.setDewptm(parseDouble(data[2]));
	            w.setFog(parseInt(data[3]));
	            w.setHail(parseInt(data[4]));
	            w.setHeatindexm(parseDouble(data[5]));
	            w.setHum(parseDouble(data[6]));
	            w.setPrecipm(parseDouble(data[7]));
	            w.setPressurem(parseDouble(data[8]));
	            w.setRain(parseInt(data[9]));
	            w.setSnow(parseInt(data[10]));
	            w.setTempm(parseDouble(data[11]));
	            w.setThunder(parseInt(data[12]));
	            w.setTornado(parseInt(data[13]));
	            w.setVism(parseDouble(data[14]));
	            w.setWdird(parseDouble(data[15]));
	            w.setWdire(data[16]);
	            w.setWgustm(parseDouble(data[17]));
	            w.setWindchillm(parseDouble(data[18]));
	            w.setWspdm(parseDouble(data[19]));
	            rep.save(w);
			}
		}
		catch (Exception e) {
            e.printStackTrace();
        }
    }
    private Double parseDouble(String value) {
        if (value == null || value.isEmpty() || value.equals("-9999"))
            return null;
        return Double.parseDouble(value);
    }
    private Integer parseInt(String value) {
        if (value == null || value.isEmpty())
            return null;
        return Integer.parseInt(value);
	}
    public List<WeatherData> filterAndSort(
            String conds,
            Double minTemp,
            Double maxTemp,
            String sortBy,
            String direction) {

        Sort sort = Sort.unsorted();
        if (sortBy != null) {
            sort = direction != null && direction.equalsIgnoreCase("desc")
                    ? Sort.by(sortBy).descending(): Sort.by(sortBy).ascending();
        }
        if (conds != null) {
            return rep.findByConds(conds, sort);
        }
        if (minTemp != null && maxTemp != null) {
            return rep.findByTempmBetween(minTemp, maxTemp, sort);
        }
        return rep.findAll(sort);
    }
}
