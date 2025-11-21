# GYMBROS Backend

Backend en Spring Boot para **GYMBROS**, la plataforma que conecta compañeros de entrenamiento.

## Requisitos

- Java 17
- Maven 3.9+
- Oracle Database XE (se recomienda el contenedor `gvenzl/oracle-xe:18-slim`)

## Configuración de la Base de Datos

Edita `src/main/resources/application.properties` con las credenciales adecuadas:

```properties
spring.datasource.url=jdbc:oracle:thin:@//localhost:1521/XEPDB1
spring.datasource.username=GYMBRO_APP
spring.datasource.password=GYMBRO123
```

## Ejecutar Localmente

```bash
mvn spring-boot:run
```

## Documentación de la API

Swagger UI disponible en `http://localhost:8080/swagger-ui/index.html`.

Endpoints principales:

- `POST /api/auth/register`
- `POST /api/auth/login`
- `GET /api/usuarios`
- `GET /api/gimnasios`
