package com.curso.integracion.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Respuesta cruda de ExchangeRate-API (endpoint /pair).
 * https://www.exchangerate-api.com/docs/pair-conversion-requests
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record ExchangeApiResponse(

		String result,                                       // "success" / "error"
		@JsonProperty("base_code") String baseCode,
		@JsonProperty("target_code") String targetCode,
		@JsonProperty("conversion_rate") Double conversionRate,
		@JsonProperty("conversion_result") Double conversionResult,
		@JsonProperty("error-type") String errorType
) {
}
