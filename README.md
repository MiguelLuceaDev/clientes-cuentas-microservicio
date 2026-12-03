# Microservicio de Clientes y Cuentas Bancarias (`customer-accounts-service`)

Microservicio REST construido con **Java 17** y **Spring Boot 3**, siguiendo **Arquitectura Hexagonal (Puertos y Adaptadores)** y un enfoque **API-First** con OpenAPI 3.0. Gestiona clientes bancarios y sus cuentas asociadas utilizando una base de datos en memoria **H2**.

## Stack tecnológico

- **Lenguaje:** Java 17
- **Framework:** Spring Boot 3.x (Spring Web, Spring Data JPA, Validation)
- **Especificación API:** OpenAPI 3.0 (`openapi-generator-maven-plugin`) y Swagger UI
- **Base de datos:** H2 en memoria
- **Herramienta de construcción:** Maven
- **Pruebas:** JUnit 5, Mockito, Spring Boot Test, MockMvc, DataJpaTest
- **Utilidades:** Lombok
- **Contenedores:** Docker, Docker Compose

## Estructura del proyecto

```text
src/main/java/org/seguros/colectivos/customeraccounts/
  domain/
    model/                  # Entidades de dominio y Value Objects
    port/in/                # Casos de uso (puertos de entrada)
    port/out/               # Puertos de salida (persistencia)
    exception/              # Excepciones de dominio
  application/
    service/                # Implementación de casos de uso
  infrastructure/
    adapter/in/web/         # Controladores REST, DTOs web, mappers, handler
    adapter/out/persistence/ # Adaptadores JPA, entidades, repositorios, mappers
    config/                 # Configuración (OpenAPI estático, etc.)
src/main/resources/
  openapi/api.yaml          # Contrato OpenAPI (fuente de verdad)
  application.yml
  data.sql                  # Datos iniciales
```

## Requisitos

- **Java 17+**
- **Maven 3.9+** (o usar el wrapper `./mvnw` si está disponible)
- **Docker** y **Docker Compose** (opcional, para ejecución en contenedor)

## Ejecución del proyecto

### Ejecución local con Maven

```bash
# Generar interfaces y DTOs desde el contrato OpenAPI y compilar
mvn clean generate-sources

# Ejecutar la aplicación
mvn spring-boot:run
```

La aplicación arranca en `http://localhost:8080`.

### Ejecución con Docker Compose

```bash
# Construir imagen y levantar el servicio
docker compose up --build
```

Para ejecutar en segundo plano:

```bash
docker compose up --build -d
```

Para detenerlo:

```bash
docker compose down
```

### Construir imagen Docker manualmente

```bash
docker build -t customer-accounts-service:latest .
docker run --rm -p 8080:8080 customer-accounts-service:latest
```

## Ejecución de tests

```bash
# Ejecutar todos los tests
mvn test
```

Los tests incluyen:
- **Unitarios de dominio/VOs**: validaciones y comportamiento de `Dni`, `Saldo`, `FechaNacimiento`, `CuentaBancaria`, `Cliente`, etc.
- **Unitarios de aplicación (Mockito)**: casos de uso en servicios (`ClienteService`, `CuentaService`).
- **Integración web (MockMvc)**: endpoints REST de clientes y cuentas.
- **Integración persistencia (JPA/H2)**: adaptadores de persistencia con base H2 en memoria.

## URLs útiles

- **Swagger UI:** `http://localhost:8080/swagger-ui.html`
- **Contrato OpenAPI:** `src/main/resources/openapi/api.yaml`
- **Consola H2:** `http://localhost:8080/h2-console`
  - JDBC URL: `jdbc:h2:mem:testdb`
  - Usuario: `sa`
  - Contraseña: *(vacía)*

## Endpoints disponibles

| Método | Ruta | Descripción | Respuesta OK |
|---|---|---|---|
| `GET` | `/clientes` | Obtiene todos los clientes con sus cuentas | `200` lista de clientes |
| `GET` | `/clientes/mayores-de-edad` | Obtiene clientes con edad >= 18 años | `200` lista de clientes |
| `GET` | `/clientes/con-cuenta-superior-a/{cantidad}` | Obtiene clientes cuya suma total de cuentas es estrictamente mayor que `cantidad` | `200` lista de clientes |
| `GET` | `/clientes/{dni}` | Obtiene un cliente por su DNI | `200` cliente / `404` no encontrado |
| `POST` | `/cuentas` | Crea una cuenta bancaria; si el DNI no existe, crea el cliente con el DNI como dato mínimo | `201` cuenta creada |
| `PUT` | `/cuentas/{idCuenta}` | Actualiza el saldo de una cuenta bancaria existente | `200` cuenta actualizada / `404` no encontrada |

## Ejemplos de peticiones

### Obtener todos los clientes

```bash
curl -X GET http://localhost:8080/clientes
```

### Obtener clientes mayores de edad

```bash
curl -X GET http://localhost:8080/clientes/mayores-de-edad
```

### Obtener clientes con saldo total superior a una cantidad

```bash
curl -X GET http://localhost:8080/clientes/con-cuenta-superior-a/100000
```

Ejemplo de respuesta `200`:

```json
[
  {
    "dni": "11111111A",
    "nombre": "Juan",
    "apellido1": "Pérez",
    "apellido2": "López",
    "fechaNacimiento": "12/09/1959",
    "cuentas": [
      {
        "id": 1,
        "dniCliente": "11111111A",
        "tipoCuenta": "PREMIUM",
        "total": 150000.0
      }
    ]
  }
]
```

### Obtener cliente por DNI

```bash
curl -X GET http://localhost:8080/clientes/11111111A
```

Ejemplo de respuesta `404`:

```json
{
  "timestamp": "2026-12-04T10:00:00.000+00:00",
  "status": 404,
  "error": "Not Found",
  "message": "Cliente no encontrado con DNI 99999999Z",
  "path": "/clientes/99999999Z"
}
```

### Crear cuenta bancaria

Crea una cuenta para un cliente existente o crea el cliente automáticamente si el DNI no existe.

```bash
curl -X POST http://localhost:8080/cuentas \
  -H "Content-Type: application/json" \
  -d '{
    "dniCliente": "12345678Z",
    "tipoCuenta": "NORMAL",
    "total": 50000
  }'
```

Cuerpo de la petición (`CreateCuentaRequest`):

| Campo | Tipo | Obligatorio | Descripción |
|---|---|---|---|
| `dniCliente` | string | Sí | DNI del cliente |
| `tipoCuenta` | string | Sí | Tipo de cuenta: `PREMIUM`, `NORMAL`, `JUNIOR` |
| `total` | number (double) | Sí | Saldo inicial, mínimo `0` |

Ejemplo de respuesta `201`:

```json
{
  "id": 8,
  "dniCliente": "12345678Z",
  "tipoCuenta": "NORMAL",
  "total": 50000.0
}
```

### Actualizar saldo de una cuenta

```bash
curl -X PUT http://localhost:8080/cuentas/1 \
  -H "Content-Type: application/json" \
  -d '{
    "total": 180000
  }'
```

Cuerpo de la petición (`UpdateSaldoRequest`):

| Campo | Tipo | Obligatorio | Descripción |
|---|---|---|---|
| `total` | number (double) | Sí | Nuevo saldo, mínimo `0` |

Ejemplo de respuesta `200`:

```json
{
  "id": 1,
  "dniCliente": "11111111A",
  "tipoCuenta": "PREMIUM",
  "total": 180000.0
}
```

## Datos iniciales

Al arrancar, la aplicación carga datos desde `src/main/resources/data.sql` (configurado con `ddl-auto: create-drop` y `defer-datasource-initialization: true`), incluyendo 5 clientes y 7 cuentas de ejemplo.

## Notas

- La base de datos H2 es **en memoria**: los datos se reinician en cada arranque del contenedor/aplicación.
- Las interfaces y DTOs de la API se generan automáticamente desde `src/main/resources/openapi/api.yaml` durante la compilación en:
  - `org.seguros.colectivos.customeraccounts.infrastructure.adapter.in.web.api`
  - `org.seguros.colectivos.customeraccounts.infrastructure.adapter.in.web.dto`
