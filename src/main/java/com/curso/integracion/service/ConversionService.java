package com.curso.integracion.service;

import com.curso.integracion.config.MonedasProperties;
import com.curso.integracion.dto.ConversionResponse;
import com.curso.integracion.dto.ExchangeApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

/**
 * Integracion con ExchangeRate-API: convierte un monto entre dos monedas.
 * La API Key viaja dentro de la URL (/v6/{key}/pair/...).
 */
@Service
public class ConversionService {

	private final RestClient restClient;
	private final String apiKey;

	public ConversionService(MonedasProperties properties, RestClient.Builder builder) {
		this.apiKey = properties.apiKey();
		this.restClient = builder.clone().baseUrl(properties.baseUrl()).build();
	}

	public ConversionResponse convertir(String de, String a, double monto) {
		ExchangeApiResponse externa = restClient.get()
				.uri("/v6/{key}/pair/{de}/{a}/{monto}",
						apiKey, de.toUpperCase(), a.toUpperCase(), monto)
				.retrieve()
				.body(ExchangeApiResponse.class);

		if (externa == null || !"success".equals(externa.result())) {
			String tipo = externa != null ? externa.errorType() : "respuesta nula";
			throw new ResponseStatusException(HttpStatus.BAD_GATEWAY,
					"Error en API de monedas: " + tipo);
		}

		return new ConversionResponse(
				externa.baseCode(),
				externa.targetCode(),
				monto,
				externa.conversionRate(),
				externa.conversionResult()
		);
	}
}
