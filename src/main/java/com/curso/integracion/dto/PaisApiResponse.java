package com.curso.integracion.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Respuesta cruda de RestCountries (segunda API externa).
 * GET /v3.1/alpha/{codigo}?fields=name  -> devuelve un array.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record PaisApiResponse(

		Name name
) {

	@JsonIgnoreProperties(ignoreUnknown = true)
	public record Name(String common) {   // nombre comun del pais, ej. "Peru"
	}
}
