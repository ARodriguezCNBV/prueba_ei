# CatalogosApi - API REST con Spring Boot 3 y SQLite

API REST construida con **Spring Boot 3**, **Spring Data JPA** y **SQLite** que expone los mismos tres endpoints que su equivalente en .NET, consumidos por la aplicación Angular.

---

## Requisitos previos

| Herramienta | Versión mínima | Descarga |
|-------------|---------------|---------|
| Java JDK    | **21**        | https://adoptium.net |
| Maven       | **3.9**       | https://maven.apache.org/download.cgi |

> Verifica con: `java --version` y `mvn --version`

---

## Estructura del proyecto

```
springboot-api/
├── pom.xml                                         ← dependencias Maven
├── src/main/
│   ├── java/com/catalogos/api/
│   │   ├── CatalogosApiApplication.java            ← punto de entrada
│   │   ├── config/
│   │   │   ├── CorsConfig.java                     ← permite peticiones desde Angular
│   │   │   └── DataInitializer.java                ← siembra datos al iniciar
│   │   ├── controller/
│   │   │   └── CatalogoController.java             ← endpoints REST
│   │   ├── model/
│   │   │   ├── EstadoCambio.java                   ← entidad JPA
│   │   │   ├── Periodo.java                        ← entidad JPA
│   │   │   ├── Usuario.java                        ← entidad JPA
│   │   │   ├── LoginRequest.java                   ← DTO entrada
│   │   │   └── LoginResponse.java                  ← DTO salida
│   │   ├── repository/
│   │   │   ├── EstadoCambioRepository.java         ← consultas JPQL
│   │   │   ├── PeriodoRepository.java              ← consultas JPQL
│   │   │   └── UsuarioRepository.java              ← consulta por login+password
│   │   └── service/
│   │       └── CatalogoService.java                ← lógica de negocio
│   └── resources/
│       ├── application.properties                  ← configuración SQLite/JPA
│       └── data.sql                                ← seed SQL alternativo
└── README.md
```

---

## Instalación y ejecución

### 1. Clonar / descomprimir el proyecto

```bash
cd springboot-api
```

### 2. Compilar y descargar dependencias

```bash
mvn clean install -DskipTests
```

### 3. Ejecutar la API

```bash
mvn spring-boot:run
```

La primera vez que se ejecuta, Spring Boot **crea automáticamente** la base de datos SQLite (`catalogos.db`) en el directorio de trabajo y la puebla con datos de prueba. No es necesario correr scripts SQL manualmente.

La API escuchará en:
```
http://localhost:8080
```

---

## Endpoints disponibles

### `GET /estadoCambios`

Devuelve la lista de estados de cambio.

| Parámetro query | Tipo   | Descripción                         |
|-----------------|--------|-------------------------------------|
| `q` (opcional)  | string | Filtra resultados por texto parcial |

**Ejemplos:**
```
GET http://localhost:8080/estadoCambios
GET http://localhost:8080/estadoCambios?q=apro
```

**Respuesta `200 OK`:**
```json
["Abierto", "En Progreso", "En Revisión", "Aprobado", ...]
```

---

### `GET /periodos`

Devuelve la lista de periodos.

| Parámetro query | Tipo   | Descripción                         |
|-----------------|--------|-------------------------------------|
| `q` (opcional)  | string | Filtra resultados por texto parcial |

**Ejemplos:**
```
GET http://localhost:8080/periodos
GET http://localhost:8080/periodos?q=enero
```

**Respuesta `200 OK`:**
```json
["Enero 2024", "Febrero 2024", ...]
```

---

### `POST /login`

Valida credenciales contra la base de datos SQLite usando JPQL (el equivalente de LINQ en Java).

**Body (JSON):**
```json
{
  "login": "user",
  "password": "password"
}
```

**Respuesta exitosa `200 OK`:**
```json
{
  "exitoso": true,
  "mensaje": "Bienvenido, user."
}
```

**Credenciales incorrectas `401 Unauthorized`:**
```json
{
  "exitoso": false,
  "mensaje": "Credenciales incorrectas."
}
```

**Campos vacíos `400 Bad Request`:**
```json
{
  "exitoso": false,
  "mensaje": "El login es obligatorio."
}
```

---

## Usuarios de prueba

| Login  | Password  |
|--------|-----------|
| user   | password  |
| admin  | admin123  |

---

## Diferencias clave vs la versión .NET

| Concepto .NET           | Equivalente Java/Spring          |
|-------------------------|----------------------------------|
| Entity Framework Core   | Spring Data JPA + Hibernate      |
| LINQ                    | JPQL (`@Query`) / Derived queries|
| Minimal APIs            | `@RestController` + `@GetMapping`|
| `appsettings.json`      | `application.properties`         |
| `DbContext`             | `JpaRepository<T, ID>`           |

---

## Notas adicionales

- La base de datos `catalogos.db` se crea en el directorio desde donde se ejecuta el proyecto.
- El CORS está configurado para aceptar peticiones desde `http://localhost:4200` (Angular).
- El puerto puede cambiarse en `application.properties` → `server.port`.
- Los datos se siembran automáticamente al iniciar, solo si las tablas están vacías.
