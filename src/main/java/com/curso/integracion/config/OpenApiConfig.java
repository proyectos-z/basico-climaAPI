package com.curso.integracion.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Metadatos de la documentacion OpenAPI / Swagger.
 */
@Configuration
public class OpenApiConfig {

	@Bean
	OpenAPI apiInfo() {
		return new OpenAPI().info(new Info()
				.title("ClimaSmart API")
				.version("1.0")
				.description("API integradora que consume APIs externas (clima, monedas y peliculas) "
						+ "usando API Key, procesa la respuesta y devuelve solo lo relevante.")
				.contact(new Contact().name("Taller Integracion de Sistemas")));
	}
}
