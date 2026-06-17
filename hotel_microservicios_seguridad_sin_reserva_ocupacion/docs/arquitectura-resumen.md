# Resumen de arquitectura sin Reserva y Ocupación

## Componentes

```text
Clientes Web/Móvil
      |
      | HTTPS + JWT
      v
ms-lib-api-gateway  <---->  ms-lib-registry-server
      |
      +---- lb://ms-hotel ------> db_hotel
      |
      +---- lb://ms-categoria --> db_categoria
      |
      +---- lb://ms-habitacion -> db_habitacion
                     |
                     +-- valida hotel vía REST
                     +-- valida categoría vía REST
```

## Comunicaciones

- Cliente a Gateway: HTTPS/REST.
- Gateway a microservicios: HTTP interno mediante service discovery.
- `ms-habitacion` a `ms-hotel`: REST síncrono con OpenFeign.
- `ms-habitacion` a `ms-categoria`: REST síncrono con OpenFeign.
- Publicación de eventos: RabbitMQ topic exchange `hotel-platform.events`.

## Reglas de negocio

- Un hotel tiene muchas habitaciones.
- Una categoría puede pertenecer a muchas habitaciones.
- Una habitación pertenece a un hotel y a una categoría.
- `ms-habitacion` valida que existan `codigo_hotel` y `codigo_categoria` antes de crear o actualizar.
- Las referencias entre servicios son lógicas, no FK físicas.

## Microservicios excluidos

- `ms-reserva`
- `ms-ocupacion`

Por eso no se implementan tablas `reservas`, `ocupacion`, eventos `reserva.creada`, `reserva.cancelada` ni `ocupacion.actualizada`.
