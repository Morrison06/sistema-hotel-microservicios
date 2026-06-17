package com.hotel.hotel.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record HotelRequest(
        @NotBlank @Size(max = 10) String codigoHotel,
        @NotBlank @Size(max = 100) String descripcion,
        @NotBlank @Size(max = 10) String codCiudad
) {}
