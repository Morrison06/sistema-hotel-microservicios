package com.hotel.habitacion.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record HabitacionRequest(
        @NotBlank @Size(max = 10) String codigoHabitacion,
        @NotBlank @Size(max = 10) String codigoHotel,
        @NotBlank @Size(max = 10) String nroHabitacion,
        @NotBlank @Size(max = 10) String codigoCategoria,
        @NotNull @Min(1) Integer capacidadMaxima
) {}
