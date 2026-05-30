# Producto de la fase — Ficha de la solución

## Solución principal

- **Nombre:** ClimaSmart API
- **Problema que resuelve:** Consultar el clima actual de una ciudad y recomendar
  una actividad adecuada según la temperatura y el estado del cielo.
- **API externa elegida:** OpenWeatherMap (`/data/2.5/weather`).
- **Endpoint propio:** `GET /api/clima/recomendacion?ciudad=Lima`
- **Parámetros de entrada:**
  | Param | Tipo | Requerido | Ejemplo |
  |-------|------|-----------|---------|
  | `ciudad` | String | sí | `Lima` |
- **Respuesta esperada:**
  ```json
  {
    "ciudad": "Lima",
    "temperatura": 22.4,
    "sensacionTermica": 22.0,
    "humedad": 65,
    "descripcion": "cielo claro",
    "actividadRecomendada": "Clima agradable: buen momento para salir a caminar."
  }
  ```
- **Elemento de personalización:** lógica propia de recomendación en
  `recomendarActividad()` — cruza temperatura + descripción del cielo
  (lluvia, nieve, calor ≥28°C, frío ≤10°C) para sugerir un plan.

---

## Soluciones adicionales implementadas

### 2) ConvertiYa API
- **Nombre:** ConvertiYa API
- **Problema:** Convertir un monto de dinero entre dos monedas.
- **API externa:** ExchangeRate-API (`/v6/{key}/pair/...`).
- **Endpoint propio:** `GET /api/convertir?de=USD&a=COP&monto=100`
- **Parámetros:** `de` (ISO 4217), `a` (ISO 4217), `monto` (double > 0).
- **Respuesta esperada:**
  ```json
  { "de": "USD", "a": "COP", "monto": 100.0, "tasa": 4050.12, "resultado": 405012.0 }
  ```
- **Personalización:** devuelve tasa + resultado ya calculado, ocultando los
  campos crudos de la API externa.

### 3) FichaCine API
- **Nombre:** FichaCine API
- **Problema:** Obtener una ficha resumida de una película.
- **API externa:** OMDb (`/?t={titulo}&apikey={key}`).
- **Endpoint propio:** `GET /api/peliculas?titulo=Inception`
- **Parámetros:** `titulo` (String, requerido).
- **Respuesta esperada:**
  ```json
  {
    "titulo": "Inception",
    "anio": "2010",
    "genero": "Action, Adventure, Sci-Fi",
    "director": "Christopher Nolan",
    "ratingImdb": "8.8",
    "resumen": "A thief who steals corporate secrets..."
  }
  ```
- **Personalización:** recorta la respuesta de OMDb (≈25 campos) a una ficha
  amigable de 6 campos.

---

## Cómo correr

```powershell
# API Keys via variables de entorno (no en el codigo)
$env:OPENWEATHER_API_KEY = "tu_key"
$env:EXCHANGE_API_KEY    = "tu_key"
$env:OMDB_API_KEY        = "tu_key"

./mvnw spring-boot:run
```

- Swagger UI: http://localhost:8080/swagger-ui.html
- Ejemplo: http://localhost:8080/api/clima/recomendacion?ciudad=Lima
