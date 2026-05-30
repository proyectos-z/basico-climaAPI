package com.curso.integracion.service;

import com.curso.integracion.config.PeliculasProperties;
import com.curso.integracion.dto.OmdbApiResponse;
import com.curso.integracion.dto.PeliculaResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

/**
 * Integracion con OMDb: busca una pelicula por titulo y devuelve una ficha.
 * La API Key viaja como query param (apikey).
 */
@Service
public class PeliculaService {

	private final RestClient restClient;
	private final String apiKey;

	public PeliculaService(PeliculasProperties properties, RestClient.Builder builder) {
		this.apiKey = properties.apiKey();
		this.restClient = builder.clone().baseUrl(properties.baseUrl()).build();
	}

	public PeliculaResponse buscar(String titulo) {
		OmdbApiResponse externa = restClient.get()
				.uri(uri -> uri.path("/")
						.queryParam("t", titulo)
						.queryParam("apikey", apiKey)
						.build())
				.retrieve()
				.body(OmdbApiResponse.class);

		if (externa == null || !"True".equalsIgnoreCase(externa.response())) {
			String msg = externa != null && externa.error() != null
					? externa.error() : "Pelicula no encontrada";
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, msg + ": " + titulo);
		}

		return PeliculaResponse.from(externa);
	}
}
