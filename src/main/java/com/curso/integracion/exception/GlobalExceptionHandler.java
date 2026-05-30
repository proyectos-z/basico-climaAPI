package com.curso.integracion.exception;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.time.OffsetDateTime;

/**
 * Manejo global de errores: convierte excepciones en un JSON uniforme
 * ({@link ErrorResponse}) sin exponer stacktrace.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

	/** Errores lanzados por los servicios (ej. 404 ciudad, 502 API Key). */
	@ExceptionHandler(ResponseStatusException.class)
	public ResponseEntity<ErrorResponse> handleResponseStatus(
			ResponseStatusException ex, HttpServletRequest req) {
		HttpStatusCode status = ex.getStatusCode();
		String reason = ex.getReason() != null ? ex.getReason() : status.toString();
		return build(status, reason, req);
	}

	/** Validacion de @RequestParam (@NotBlank) -> 400. */
	@ExceptionHandler(ConstraintViolationException.class)
	public ResponseEntity<ErrorResponse> handleConstraint(
			ConstraintViolationException ex, HttpServletRequest req) {
		return build(HttpStatus.BAD_REQUEST, ex.getMessage(), req);
	}

	/** Validacion de un DTO con @Valid (@NotBlank en campos) -> 400. */
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorResponse> handleBeanValidation(
			MethodArgumentNotValidException ex, HttpServletRequest req) {
		String msg = ex.getBindingResult().getFieldErrors().stream()
				.findFirst()
				.map(fe -> fe.getField() + ": " + fe.getDefaultMessage())
				.orElse("Parametros invalidos");
		return build(HttpStatus.BAD_REQUEST, msg, req);
	}

	/** Falta un parametro requerido -> 400. */
	@ExceptionHandler(MissingServletRequestParameterException.class)
	public ResponseEntity<ErrorResponse> handleMissingParam(
			MissingServletRequestParameterException ex, HttpServletRequest req) {
		return build(HttpStatus.BAD_REQUEST, ex.getMessage(), req);
	}

	/** Cualquier otro error no controlado -> 500 (sin filtrar detalles internos). */
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> handleGeneric(
			Exception ex, HttpServletRequest req) {
		return build(HttpStatus.INTERNAL_SERVER_ERROR,
				"Error interno inesperado", req);
	}

	private ResponseEntity<ErrorResponse> build(
			HttpStatusCode status, String message, HttpServletRequest req) {
		HttpStatus hs = HttpStatus.valueOf(status.value());
		ErrorResponse body = new ErrorResponse(
				OffsetDateTime.now(),
				hs.value(),
				hs.getReasonPhrase(),
				message,
				req.getRequestURI()
		);
		return ResponseEntity.status(status).body(body);
	}
}
