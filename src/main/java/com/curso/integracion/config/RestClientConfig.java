package com.curso.integracion.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

import java.time.Duration;

/**
 * Builder central de RestClient con timeouts de conexion y lectura.
 * Evita que una API externa lenta o caida cuelgue la peticion del usuario.
 * Los servicios hacen builder.clone().baseUrl(...) para no compartir estado.
 */
@Configuration
public class RestClientConfig {

	@Bean
	RestClient.Builder restClientBuilder(@Value("${api.http.timeout:5000}") long timeoutMs) {
		SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
		factory.setConnectTimeout(Duration.ofMillis(timeoutMs));
		factory.setReadTimeout(Duration.ofMillis(timeoutMs));
		return RestClient.builder().requestFactory(factory);
	}
}
