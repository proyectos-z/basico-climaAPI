package com.curso.integracion.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Propiedades de la API de peliculas (OMDb).
 *   api.peliculas.base-url=https://www.omdbapi.com
 *   api.peliculas.api-key=${OMDB_API_KEY:}
 */
@ConfigurationProperties(prefix = "api.peliculas")
public record PeliculasProperties(

		String baseUrl,

		String apiKey
) {
}
