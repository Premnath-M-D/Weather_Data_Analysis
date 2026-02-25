package com.securin.weather.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "weather_data")
public class WeatherData {
	@Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	    @Column(name = "datetime_utc")
	    private String datetimeUtc;
	    @Column(name = "_conds")
	    private String conds;
	    @Column(name = "_dewptm")
	    private Double dewptm;
	    @Column(name = "_fog")
	    private Integer fog;
	    @Column(name = "_hail")
	    private Integer hail;
	    @Column(name = "_heatindexm")
	    private Double heatindexm;
	    @Column(name = "_hum")
	    private Double hum;
	    @Column(name = "_precipm")
	    private Double precipm;
	    @Column(name = "_pressurem")
	    private Double pressurem;
	    @Column(name = "_rain")
	    private Integer rain;
	    @Column(name = "_snow")
	    private Integer snow;
	    @Column(name = "_tempm")
	    private Double tempm;
	    @Column(name = "_thunder")
	    private Integer thunder;
	    @Column(name = "_tornado")
	    private Integer tornado;
	    @Column(name = "_vism")
	    private Double vism;
	    @Column(name = "_wdird")
	    private Double wdird;
	    @Column(name = "_wdire")
	    private String wdire;
	    @Column(name = "_wgustm")
	    private Double wgustm;
	    @Column(name = "_windchillm")
	    private Double windchillm;
	    @Column(name = "_wspdm")
	    private Double wspdm;
		private Boolean isDeleted = false;
}
