package com.curso.integracion.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Propiedades de la API externa (OpenWeatherMap), mapeadas desde
 * application.properties con el prefijo "api.externa".
 *
 *   api.externa.base-url=https://api.openweathermap.org
 *   api.externa.api-key=${OPENWEATHER_API_KEY}
 *   api.externa.timeout=5000
 */
@ConfigurationProperties(prefix = "api.externa")
public record ApiProperties(

		String baseUrl,

		String apiKey,

		int timeout
) {
}
