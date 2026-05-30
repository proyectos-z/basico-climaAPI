package com.curso.integracion.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Mapea la respuesta cruda de OpenWeatherMap.
 * GET /data/2.5/weather?q={ciudad}&units=metric&lang=es&appid={key}
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record ApiExternaResponse(

		String name,                 // nombre de la ciudad
		List<Weather> weather,       // estado (cielo despejado, lluvia, etc.)
		Main main,                   // temperatura, humedad
		Wind wind,                   // viento
		Sys sys                      // pais (codigo ISO)
) {

	@JsonIgnoreProperties(ignoreUnknown = true)
	public record Weather(String main, String description) {
	}

	@JsonIgnoreProperties(ignoreUnknown = true)
	public record Main(double temp, @JsonProperty("feels_like") double feelsLike, int humidity) {
	}

	@JsonIgnoreProperties(ignoreUnknown = true)
	public record Wind(double speed) {
	}

	@JsonIgnoreProperties(ignoreUnknown = true)
	public record Sys(String country) {   // codigo ISO-2, ej. "PE"
	}
}
