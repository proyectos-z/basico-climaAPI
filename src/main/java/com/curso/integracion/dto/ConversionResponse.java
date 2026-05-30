package com.curso.integracion.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Respuesta al usuario: solo lo relevante de la conversion de monedas.
 */
@Schema(description = "Resultado de la conversion de monedas")
public record ConversionResponse(

		@Schema(description = "Moneda origen (ISO 4217)", example = "USD")
		String de,

		@Schema(description = "Moneda destino (ISO 4217)", example = "COP")
		String a,

		@Schema(description = "Monto a convertir", example = "100.0")
		double monto,

		@Schema(description = "Tasa de cambio aplicada", example = "4050.12")
		double tasa,

		@Schema(description = "Monto convertido", example = "405012.0")
		double resultado
) {
}
