# Proyecto Belleza

API REST para gestionar servicios y citas de un salón de belleza, con registro y login de usuarios.

## Tecnologías

- Java 17
- Spring Boot 3.4.3
- Spring Data JPA
- Spring Security (BCrypt)
- MySQL
- Swagger (springdoc-openapi)

## Estructura

- `controller`: endpoints de la API
- `service`: lógica de negocio
- `repository`: acceso a la base de datos
- `entity`: tablas mapeadas con JPA
- `DTO`: objetos de transferencia de datos
- `validator`: validaciones
- `exception`: excepciones personalizadas
- `config`: configuración de seguridad

## Cómo ejecutarlo

1. Instalar MySQL y crear la base `belleza_db`.
2. Configurar usuario y contraseña en `application.properties`.
3. Ejecutar `DemoApplication`.
4. Abrir Swagger: `http://localhost:8080/swagger-ui.html`

## Endpoints

- `POST /auth/registro`: registrar usuario
- `POST /auth/login`: iniciar sesión
- `/api/citas`: CRUD de citas
- `/api/servicios`: CRUD de servicios