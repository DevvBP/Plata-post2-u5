# API REST V2 con DTOs y Manejo de Errores - Proyecto Biblioteca

Este proyecto de Spring Boot implementa una **API REST de Biblioteca** siguiendo una arquitectura robusta (Entidad, Repositorio, Servicio, Controlador). 
En esta versión 2 (V2), se han introducido mejoras significativas:

## Mejoras V2:
1. **Patrón DTO (Data Transfer Object):** Implementación de `LibroRequestDTO` y `LibroResponseDTO` para separar la capa de presentación del modelo de dominio.
2. **Manejo Global de Excepciones:** Se ha implementado un `@RestControllerAdvice` (`GlobalExceptionHandler.java`) para gestionar de forma centralizada y responder con códigos correctos:
   - `400 Bad Request` para errores de validación (`@Valid`) o reglas de negocio (ej. ISBN duplicado).
   - `404 Not Found` al buscar IDs inexistentes.
3. **Validaciones en DTOs:** Uso de anotaciones como `@NotBlank`, `@Min`, y `@Max` para proteger la persistencia de datos inconsistentes.
4. **Documentación Swagger / OpenAPI:** Todo el controlador `LibroControllerV2` y sus endpoints están documentados y pueden probarse visualmente.

## Estructura de DTOs
Los Data Transfer Objects y el `LibroMapper` aseguran que el Cliente no interactúa jamás en forma directa con la Entidad de la Base de Datos `Libro`, proveyendo máxima seguridad y flexibilidad para enmascarar u omitir campos internos si fuera necesario.

## Evidencias Visuales
En la carpeta `/docs` encontrarás los archivos (tanto visuales `.png` como logs `.txt`) con los siguientes casos de prueba:
1. `evidencia_endpoints.txt`: Respuestas a un **POST válido**, **POST duplicado (400)**, **GET ID Inexistente (404)** y **POST título vacío (400)**.
2. Capturas de Swagger UI de la documentación oficial generada en tiempo de ejecución.

## Ejecución y Acceso
Correr el proyecto con:
```bash
mvn spring-boot:run
```
Acceso Swagger UI (sección UI Interactiva): `http://localhost:8080/swagger-ui.html`
Acceso OpenAPI Docs (formato JSON): `http://localhost:8080/api-docs`

---
*Autorización Administrativa:*
Generado y subido automáticamente a GitHub.`
