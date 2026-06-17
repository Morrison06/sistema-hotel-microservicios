package com.hotel.categoria.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoriaRequest(
        @NotBlank @Size(max = 10) String codigoCategoria,
        @NotBlank @Size(max = 100) String descripcion
) {}
