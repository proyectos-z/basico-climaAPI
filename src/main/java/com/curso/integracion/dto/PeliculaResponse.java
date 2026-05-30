package com.curso.integracion.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Ficha amigable de la pelicula para el usuario final.
 */
@Schema(description = "Ficha resumida de una pelicula")
public record PeliculaResponse(

		@Schema(description = "Titulo", example = "Inception")
		String titulo,

		@Schema(description = "Anio de estreno", example = "2010")
		String anio,

		@Schema(description = "Genero(s)", example = "Action, Sci-Fi")
		String genero,

		@Schema(description = "Director", example = "Christopher Nolan")
		String director,

		@Schema(description = "Calificacion IMDb", example = "8.8")
		String ratingImdb,

		@Schema(description = "Sinopsis breve")
		String resumen
) {

	public static PeliculaResponse from(OmdbApiResponse o) {
		return new PeliculaResponse(
				o.title(), o.year(), o.genre(),
				o.director(), o.imdbRating(), o.plot()
		);
	}
}
