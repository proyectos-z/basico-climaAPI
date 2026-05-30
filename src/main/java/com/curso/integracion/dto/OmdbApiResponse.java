package com.curso.integracion.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Respuesta cruda de OMDb. Campos en PascalCase.
 * http://www.omdbapi.com/?t={titulo}&apikey={key}
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record OmdbApiResponse(

		@JsonProperty("Title") String title,
		@JsonProperty("Year") String year,
		@JsonProperty("Genre") String genre,
		@JsonProperty("Director") String director,
		@JsonProperty("Plot") String plot,
		@JsonProperty("imdbRating") String imdbRating,
		@JsonProperty("Response") String response,   // "True" / "False"
		@JsonProperty("Error") String error
) {
}
