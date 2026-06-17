package com.hotel.hotel.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record HotelUpdateRequest(
        @NotBlank @Size(max = 100) String descripcion,
        @NotBlank @Size(max = 10) String codCiudad
) {}
