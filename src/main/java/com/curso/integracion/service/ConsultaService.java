package com.curso.integracion.service;

import com.curso.integracion.config.ApiProperties;
import com.curso.integracion.dto.ApiExternaResponse;
import com.curso.integracion.dto.ConsultaResponse;
import com.curso.integracion.dto.PaisApiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

/**
 * Integración que encadena DOS APIs externas:
 *  1. OpenWeatherMap (con API Key) -> clima de la ciudad,
 *  2. RestCountries -> nombre del pais a partir del codigo ISO que devuelve OWM,
 *  3. procesa y devuelve solo lo relevante + recomendacion (valor agregado).
 */
@Service
public class ConsultaService {

	private static final Logger log = LoggerFactory.getLogger(ConsultaService.class);

	private final RestClient restClient;       // API 1: OpenWeatherMap
	private final RestClient paisesClient;     // API 2: RestCountries
	private final String apiKey;
	private final String solucion;

	// Inyección por constructor: campos final, testeable, sin @Value en campos.
	public ConsultaService(ApiProperties properties,
			@Value("${solucion.identificador:ClimaSmart}") String solucion,
			@Value("${api.paises.base-url:https://restcountries.com}") String paisesBaseUrl,
			RestClient.Builder builder) {
		this.apiKey = properties.apiKey();
		this.solucion = solucion;
		this.restClient = builder.clone().baseUrl(properties.baseUrl()).build();
		this.paisesClient = builder.clone().baseUrl(paisesBaseUrl).build();
	}

	public ConsultaResponse consultarApiExterna(String ciudad) {
		ApiExternaResponse externa = restClient.get()
				// queryParam -> URL-encoding automático; la key no se concatena en el string
				.uri(uri -> uri.path("/data/2.5/weather")
						.queryParam("q", ciudad)
						.queryParam("units", "metric")
						.queryParam("lang", "es")
						.queryParam("appid", apiKey)
						.build())
				.retrieve()
				.onStatus(status -> status.value() == 404, (req, res) -> {
					throw new ResponseStatusException(HttpStatus.NOT_FOUND,
							"Ciudad no encontrada: " + ciudad);
				})
				.onStatus(status -> status.value() == 401, (req, res) -> {
					throw new ResponseStatusException(HttpStatus.BAD_GATEWAY,
							"API Key inválida o ausente");
				})
				.body(ApiExternaResponse.class);

		return procesar(ciudad, externa);
	}

	private ConsultaResponse procesar(String ciudad, ApiExternaResponse e) {
		double temp = e.main().temp();
		String descripcion = e.weather().isEmpty()
				? "sin datos"
				: e.weather().get(0).description();
		String codigoPais = e.sys() != null ? e.sys().country() : null;

		return new ConsultaResponse(
				e.name() != null ? e.name() : ciudad,
				obtenerPais(codigoPais),
				temp,
				descripcion,
				clasificar(temp),
				recomendarActividad(temp, descripcion),
				solucion
		);
	}

	/**
	 * Segunda API externa (RestCountries): traduce el codigo ISO del pais a su
	 * nombre. Si falla, devuelve el codigo (no rompe la consulta principal).
	 */
	private String obtenerPais(String codigoIso) {
		if (codigoIso == null || codigoIso.isBlank()) {
			return null;
		}
		try {
			PaisApiResponse pais = paisesClient.get()
					.uri(uri -> uri.path("/v3.1/alpha/{code}")
							.queryParam("fields", "name")
							.build(codigoIso))
					.retrieve()
					.body(PaisApiResponse.class);

			if (pais != null && pais.name() != null && pais.name().common() != null) {
				return pais.name().common();
			}
		} catch (Exception ex) {
			// API secundaria opcional: ante cualquier fallo, degradar al codigo ISO.
			log.warn("RestCountries no disponible para '{}': {}", codigoIso, ex.getMessage());
		}
		return codigoIso;
	}

	/** Personalizacion: clasifica el clima segun la temperatura. */
	private String clasificar(double temp) {
		if (temp < 15) {
			return "FRIO";
		}
		if (temp <= 25) {
			return "TEMPLADO";
		}
		return "CALUROSO";
	}

	/**
	 * Valor agregado: transforma los datos meteorológicos en una recomendación
	 * útil para la toma de decisiones.
	 *
	 * Reglas:
	 *   - Lluvia / tormenta        -> actividades en interiores.
	 *   - Temperatura alta (>30°C) -> evitar exposicion prolongada al sol.
	 *   - Cielo despejado          -> actividades al aire libre.
	 *   - Clima fresco y estable   -> paseos, deporte o recreacion.
	 */
	private String recomendarActividad(double temp, String descripcion) {
		String d = descripcion.toLowerCase();

		if (d.contains("lluvia") || d.contains("tormenta") || d.contains("llovizna")) {
			return "Lluvia: mejor planifica actividades en interiores (cine, lectura, museos).";
		}
		if (temp > 30) {
			return "Temperatura alta: evita la exposicion prolongada al sol, hidratate y busca sombra.";
		}
		if (d.contains("despejado") || d.contains("cielo claro") || d.contains("sol")) {
			return "Cielo despejado: ideal para actividades al aire libre.";
		}
		return "Clima fresco y estable: buen momento para paseos, deporte o recreacion.";
	}
}
