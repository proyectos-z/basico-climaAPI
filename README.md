# ClimaSmart API

API REST en Spring Boot que actúa como intermediaria entre el usuario y APIs externas.
Recibe una solicitud, consulta un servicio externo usando una **API Key**, procesa la
respuesta y devuelve **solo lo relevante** + una recomendación personalizada.
Documentada con **Swagger / OpenAPI**.

## Requisitos

- Java 21
- Maven (incluido el wrapper `./mvnw`)
- API Keys gratuitas:
  - [OpenWeatherMap](https://home.openweathermap.org/api_keys) (clima) — **obligatoria**
  - [ExchangeRate-API](https://www.exchangerate-api.com) (monedas) — opcional
  - [OMDb](https://www.omdbapi.com/apikey.aspx) (películas) — opcional

## Configuración

Las API Keys NO van en el código. Se cargan desde un archivo `.env` (ignorado por Git).

1. Copia la plantilla:
   ```bash
   cp .env.example .env
   ```
2. Edita `.env` con tus keys:
   ```
   OPENWEATHER_API_KEY=tu_key
   EXCHANGE_API_KEY=tu_key
   OMDB_API_KEY=tu_key
   ```

`application.properties` resuelve `api.externa.api-key=${OPENWEATHER_API_KEY:}` desde ese `.env`
(vía `spring.config.import=optional:file:.env[.properties]`). En producción puedes usar
variables de entorno del sistema en vez del `.env`.

## Ejecución

```bash
./mvnw spring-boot:run
```

App en `http://localhost:8080`.

> Si el puerto 8080 está ocupado:
> ```bash
> ./mvnw spring-boot:run -Dspring-boot.run.arguments=--server.port=8081
> ```

## Documentación Swagger

- UI: http://localhost:8080/swagger-ui/index.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs

## Endpoints

### Clima (principal)
```
GET /api/consulta?ciudad=Lima
```
Respuesta:
```json
{
  "ciudad": "Lima",
  "temperatura": 18.83,
  "descripcion": "algo de nubes",
  "categoria": "TEMPLADO",
  "recomendacion": "Clima fresco y estable: buen momento para paseos, deporte o recreacion.",
  "solucion": "ClimaSmart - Fred"
}
```

### Monedas
```
GET /api/convertir?de=USD&a=COP&monto=100
```

### Películas
```
GET /api/peliculas?titulo=Inception
```

## Manejo de errores

Respuestas de error uniformes (vía `@RestControllerAdvice`), sin stacktrace:
```json
{
  "timestamp": "2026-05-30T03:26:01Z",
  "status": 404,
  "error": "Not Found",
  "message": "Ciudad no encontrada: XYZ",
  "path": "/api/consulta"
}
```
| Código | Caso |
|--------|------|
| 400 | parámetro `ciudad` vacío o ausente |
| 404 | ciudad no encontrada |
| 502 | API Key inválida o error en la API externa |

## Pruebas con Postman

Importa `postman/ClimaSmart.postman_collection.json`. Incluye casos OK y de error.
La variable `{{baseUrl}}` apunta a `http://localhost:8080`.

## Estructura

```
src/main/java/com/curso/integracion
├── controller   (ConsultaController, ConversionController, PeliculaController)
├── service      (ConsultaService, ConversionService, PeliculaService)
├── dto          (ConsultaRequest, ConsultaResponse, ApiExternaResponse, ...)
├── config       (ApiProperties, MonedasProperties, PeliculasProperties, OpenApiConfig)
├── exception    (GlobalExceptionHandler, ErrorResponse)
└── ApiIntegradoraApplication.java
```

## Características implementadas

- Consumo de 3 APIs externas con API Key.
- Procesamiento de la respuesta (no se reenvía el JSON crudo).
- Personalización: clasificación de clima + recomendación + identificador de solución.
- Validación de parámetros (`@Valid` + DTO de request).
- Manejo global de errores (`@RestControllerAdvice`).
- API Keys fuera del repositorio (`.env`).
- Documentación Swagger/OpenAPI.
