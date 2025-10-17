README
# Backend para Test Rick and Morty

Este es el backend para el test de desarrollador. Está hecho con Java y Spring Boot.

## Tecnologías
- Java 17
- Spring Boot
- JPA
- PostgreSQL
- Maven
- Docker

## Requisitos
- Tener instalado Java 17.
- Tener instalado Docker.

## Cómo ejecutar el proyecto

Sigue estos pasos en la terminal desde la carpeta del proyecto.

**1. Levantar la base de datos:**
```bash
sudo docker-compose up -d
```
Esto prende la base de datos de PostgreSQL.

**2. Ejecutar el backend:**
Puedes correrlo de dos formas.

**Opción 1 (con Maven):**
```bash
./mvnw spring-boot:run
```

**Opción 2 (desde IntelliJ):**
- Abre el proyecto en IntelliJ.
- Busca el archivo `BackendApiApplication.java`.
- Dale clic derecho y selecciona "Run".

La API estará corriendo en `http://localhost:8080`.

## Endpoints

- `GET /api/characters` - Trae todos los personajes.
- `POST /api/characters` - Crea un personaje nuevo.
- `PUT /api/characters/{id}` - Edita un personaje.
- `DELETE /api/characters/{id}` - Borra un personaje.
