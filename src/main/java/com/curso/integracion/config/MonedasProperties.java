package com.curso.integracion.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Propiedades de la API de conversion de monedas (ExchangeRate-API).
 *   api.monedas.base-url=https://v6.exchangerate-api.com
 *   api.monedas.api-key=${EXCHANGE_API_KEY:}
 */
@ConfigurationProperties(prefix = "api.monedas")
public record MonedasProperties(

		String baseUrl,

		String apiKey
) {
}
