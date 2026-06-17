package com.hotel.habitacion.dto;

public record HabitacionResponse(
        String codigoHabitacion,
        String codigoHotel,
        String nroHabitacion,
        String codigoCategoria,
        Integer capacidadMaxima
) {}
