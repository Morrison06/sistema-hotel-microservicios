# Arquitectura de Microservicios – Sistema de Hoteles con Seguridad

Implementación basada en el diagrama proporcionado, **sin incluir los microservicios `ms-reserva` y `ms-ocupacion`**.

## Microservicios incluidos

1. `ms-lib-config-server` – Configuración centralizada con Spring Cloud Config Server.
2. `ms-lib-registry-server` – Registro y descubrimiento con Netflix Eureka Server.
3. `ms-lib-api-gateway` – API Gateway con validación JWT, RBAC, logging y rate limiting básico.
4. `ms-hotel` – Gestión de hoteles.
5. `ms-habitacion` – Gestión de habitaciones y validación contra hotel/categoría.
6. `ms-categoria` – Gestión de categorías.

## Seguridad implementada

- Autenticación con JWT firmado HS256 para el entorno educativo/demo.
- Autorización basada en roles `ADMIN` y `USER` desde el Gateway.
- Validación perimetral en Gateway.
- Cabecera interna `X-Internal-Gateway` agregada por Gateway y exigida por los microservicios para evitar acceso directo.
- Logging de solicitudes/respuestas en Gateway.
- Rate limiting simple en memoria por IP.
- Actuator + endpoint Prometheus para monitoreo.

> En producción se recomienda reemplazar el login demo del gateway por un servidor OAuth2/OIDC real, por ejemplo Keycloak, Auth0, Azure AD, Cognito u otro proveedor corporativo.

## Modelo de datos implementado

### `ms-hotel` – BD `db_hotel`
Tabla `hoteles`:

| Campo | Tipo | Restricción |
|---|---:|---|
| `codigo_hotel` | VARCHAR(10) | PK |
| `descripcion` | VARCHAR(100) | NOT NULL |
| `cod_ciudad` | VARCHAR(10) | NOT NULL, índice |

### `ms-categoria` – BD `db_categoria`
Tabla `categorias`:

| Campo | Tipo | Restricción |
|---|---:|---|
| `codigo_categoria` | VARCHAR(10) | PK |
| `descripcion` | VARCHAR(100) | NOT NULL |

### `ms-habitacion` – BD `db_habitacion`
Tabla `habitaciones`:

| Campo | Tipo | Restricción lógica |
|---|---:|---|
| `codigo_habitacion` | VARCHAR(10) | PK |
| `codigo_hotel` | VARCHAR(10) | referencia lógica a `ms-hotel` |
| `nro_habitacion` | VARCHAR(10) | NOT NULL |
| `codigo_categoria` | VARCHAR(10) | referencia lógica a `ms-categoria` |
| `capacidad_maxima` | INT | mínimo 1 |

Las referencias entre dominios son **lógicas**, sin claves foráneas físicas entre bases de datos, respetando el patrón **Database per Service**.

## Endpoints principales

### Autenticación

```http
POST http://localhost:8090/auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "admin123"
}
```

Usuarios demo:

| Usuario | Clave | Rol |
|---|---|---|
| `admin` | `admin123` | `ADMIN` |
| `recepcion` | `recepcion123` | `USER` |

### Hoteles

- `GET /hoteles`
- `GET /hoteles/{codigoHotel}`
- `POST /hoteles` — requiere `ADMIN`
- `PUT /hoteles/{codigoHotel}` — requiere `ADMIN`
- `DELETE /hoteles/{codigoHotel}` — requiere `ADMIN`

Ejemplo:

```json
{
  "codigoHotel": "H001",
  "descripcion": "Hotel Centro Lima",
  "codCiudad": "LIM"
}
```

### Categorías

- `GET /categorias`
- `GET /categorias/{codigoCategoria}`
- `POST /categorias` — requiere `ADMIN`
- `PUT /categorias/{codigoCategoria}` — requiere `ADMIN`
- `DELETE /categorias/{codigoCategoria}` — requiere `ADMIN`

Ejemplo:

```json
{
  "codigoCategoria": "CAT01",
  "descripcion": "Suite Ejecutiva"
}
```

### Habitaciones

- `GET /habitaciones`
- `GET /habitaciones/{codigoHabitacion}`
- `POST /habitaciones` — requiere `ADMIN`
- `PUT /habitaciones/{codigoHabitacion}` — requiere `ADMIN`
- `DELETE /habitaciones/{codigoHabitacion}` — requiere `ADMIN`

Ejemplo:

```json
{
  "codigoHabitacion": "HB001",
  "codigoHotel": "H001",
  "nroHabitacion": "301",
  "codigoCategoria": "CAT01",
  "capacidadMaxima": 2
}
```

## Ejecución con Docker

Desde la carpeta raíz:

```bash
docker compose up --build
```

Servicios:

| Servicio | URL |
|---|---|
| Eureka | http://localhost:8761 |
| Config Server | http://localhost:8888 |
| Gateway | http://localhost:8090 |
| Swagger Hoteles | http://localhost:8081/swagger-ui/index.html |
| Swagger Habitaciones | http://localhost:8082/swagger-ui/index.html |
| Swagger Categorías | http://localhost:8083/swagger-ui/index.html |
| RabbitMQ Management | http://localhost:15672 |
| Prometheus | http://localhost:9090 |
| Grafana | http://localhost:3000 |

RabbitMQ demo:

- Usuario: `guest`
- Clave: `guest`

Grafana demo:

- Usuario: `admin`
- Clave: `admin`

## Ejecución local sin Docker

1. Levantar MySQL y crear bases:

```sql
CREATE DATABASE IF NOT EXISTS db_hotel;
CREATE DATABASE IF NOT EXISTS db_habitacion;
CREATE DATABASE IF NOT EXISTS db_categoria;
```

2. Ejecutar en orden:

```bash
cd ms-lib-config-server && mvn spring-boot:run
cd ms-lib-registry-server && mvn spring-boot:run
cd ms-hotel && mvn spring-boot:run
cd ms-categoria && mvn spring-boot:run
cd ms-habitacion && mvn spring-boot:run
cd ms-lib-api-gateway && mvn spring-boot:run
```

## Colección Postman

Archivo incluido:

```text
postman/Hotel Microservicios Seguridad - Sin Reserva y Ocupacion.postman_collection.json
```

Flujo recomendado:

1. Login como `admin`.
2. Guardar `token` en variable de colección.
3. Crear hotel.
4. Crear categoría.
5. Crear habitación.
6. Listar habitaciones.

## Eventos

Se publica en RabbitMQ con exchange `hotel-platform.events`:

- `hotel.creado`
- `hotel.actualizado`
- `hotel.eliminado`
- `categoria.creada`
- `categoria.actualizada`
- `categoria.eliminada`
- `habitacion.creada`
- `habitacion.actualizada`
- `habitacion.eliminada`

## Pruebas

Cada microservicio incluye dependencias de pruebas. Ejecutar:

```bash
mvn test
```

## Entregables cubiertos

- Código fuente por microservicio.
- Documentación API con OpenAPI/Swagger.
- Modelo de datos y scripts SQL.
- Dockerfile por servicio.
- `docker-compose.yml`.
- Configuración centralizada.
- Seguridad JWT + RBAC en Gateway.
- Comunicación REST síncrona.
- Eventos RabbitMQ.
- Monitoreo básico con Actuator, Prometheus y Grafana.
- Colección Postman.
- Guía de instalación y despliegue.
