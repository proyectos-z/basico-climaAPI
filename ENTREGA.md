# Plantilla de entrega del estudiante

**Nombre del estudiante:** Fred P.

**Nombre de la solución:** ClimaSmart API

**API externa usada:** OpenWeatherMap — endpoint `/data/2.5/weather`
(clima actual por ciudad). La API Key viaja como query param `appid`.

**Endpoint propio:**
```
GET /api/consulta?ciudad=Lima
```

**Parámetros de entrada:**

| Param | Tipo | Requerido | Validación | Ejemplo |
|-------|------|-----------|-----------|---------|
| `ciudad` | String | sí | `@NotBlank` | `Lima` |

**Ejemplo de respuesta JSON:**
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

**Personalización realizada:**
1. Regla de negocio `clasificar()`: categoría `FRIO` (<15°C) / `TEMPLADO` (15–25°C) / `CALUROSO` (>25°C).
2. Recomendación propia `recomendarActividad()`: lluvia → interiores, >30°C → evitar sol,
   despejado → aire libre, fresco → paseos/deporte.
3. Campo `solucion` con identificador propio en cada respuesta.
La API **transforma** la respuesta externa; no reenvía el JSON crudo.

**Dónde configuré la API Key:**
- `application.properties`: `api.externa.api-key=${OPENWEATHER_API_KEY:}` (placeholder, NO la key literal).
- Key real en `.env` (gitignored), cargado con `spring.config.import=optional:file:.env[.properties]`.
- En el código se inyecta por constructor y viaja como `queryParam("appid", apiKey)` — nunca en el repo ni concatenada.

**URL de Swagger:**
```
http://localhost:8080/swagger-ui/index.html
```
(OpenAPI JSON: `http://localhost:8080/v3/api-docs`)

**Prompt usado con IA:**
> "Revisa este servicio de Spring Boot que consume una API externa. Indica si hay
> malas prácticas, cómo mejorar el manejo de errores y cómo evitar exponer la API Key
> en el código. [servicio]"
>
> "Ayúdame a mejorar la documentación Swagger de este controlador. Quiero que el
> resumen y la descripción sean claros para un usuario que va a probar el endpoint."

**¿Qué aprendí del uso de IA?:**
Que la IA acelera, pero hay que revisar. El servicio de ejemplo que sugirió tenía 6 malas
prácticas (URL concatenada sin encoding, API Key dentro del string de la URL, `@Value` en
campos, sin manejo de errores, devolvía String crudo). Aprendí a detectarlas y corregirlas
en vez de copiar: usar `queryParam` (encoding automático), inyección por constructor,
`onStatus`/`@RestControllerAdvice` para errores, y DTO procesado. La IA propone; el criterio
de qué aceptar o corregir es mío, y siempre valido ejecutando.

**Dificultad encontrada:**
Al probar el endpoint, OpenWeatherMap devolvía `401 Invalid API key` aunque la key era correcta.
Además mi app del IDE arrancaba en 8080 sin tomar la variable de entorno.

**Cómo la resolví:**
1. Verifiqué la key directo contra OWM (`curl .../weather?...&appid=KEY`) → era `cod:401`:
   la key recién creada aún no estaba activa (OWM tarda ~10 min–2 h). Esperé y reintenté → `200`.
2. La instancia 8080 no tenía la env var: la cargué desde un archivo `.env`
   (`spring.config.import=optional:file:.env[.properties]`), así no depende de exportar la
   variable cada vez. Reinicié el proceso y funcionó.

---

## Notas técnicas (extras implementados)

- Manejo global de errores con `@RestControllerAdvice` → JSON uniforme sin stacktrace.
- Validación de parámetros con `@Validated` + `@NotBlank`.
- Variables de entorno para la API Key (`.env` + `.env.example`, `.env` en `.gitignore`).
- Consumo de 3 APIs externas: clima (OpenWeatherMap), monedas (ExchangeRate-API), películas (OMDb).
- Documentación Swagger con `@Tag`, `@Operation`, `@ApiResponses`, `@Parameter`, `@Schema`.
