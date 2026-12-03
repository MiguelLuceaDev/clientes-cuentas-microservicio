# Microservicio de Clientes y Cuentas Bancarias (`customer-accounts-service`)

Microservicio REST construido con **Java 17** y **Spring Boot 3**, siguiendo **Arquitectura Hexagonal (Puertos y Adaptadores)** y un enfoque **API-First** con OpenAPI 3.0. Gestiona clientes bancarios y sus cuentas asociadas utilizando una base de datos en memoria **H2**.

## Stack tecnológico

- **Lenguaje:** Java 17
- **Framework:** Spring Boot 3.x (Spring Web, Spring Data JPA, Validation)
- **Especificación API:** OpenAPI 3.0 (`openapi-generator-maven-plugin`) y Swagger UI
- **Base de datos:** H2 en memoria
- **Herramienta de construcción:** Maven
- **Pruebas:** JUnit 5, Spring Boot Test, MockMvc
- **Utilidades:** Lombok

## Estructura del proyecto

```text
src/main/java/org/seguros/colectivos/customeraccounts/
  domain/
    model/
    port/in/
    port/out/
  application/
    service/
  infrastructure/
    adapter/in/web/
    adapter/out/persistence/
      entity/
      repository/
      mapper/
    config/
src/main/resources/
  openapi/api.yaml
  application.yml
```

## Configuración OpenAPI / Swagger

- **Contrato OpenAPI:** `src/main/resources/openapi/api.yaml`
- **Swagger UI:** `http://localhost:8080/swagger-ui.html`
- **Consola H2:** `http://localhost:8080/h2-console`

Las interfaces y DTOs de la API se generan automáticamente desde el contrato en tiempo de compilación, en:

- `org.seguros.colectivos.customeraccounts.infrastructure.adapter.in.web.api`
- `org.seguros.colectivos.customeraccounts.infrastructure.adapter.in.web.dto`

## Ejecución

```bash
# Generar interfaces y DTOs desde el contrato OpenAPI
mvn clean generate-sources

# Ejecutar la aplicación
mvn spring-boot:run
```

## Pruebas

```bash
mvn test
```
