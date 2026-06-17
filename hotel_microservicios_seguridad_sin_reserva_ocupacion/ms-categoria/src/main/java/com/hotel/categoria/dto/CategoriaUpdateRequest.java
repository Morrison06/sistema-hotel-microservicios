package com.hotel.categoria.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoriaUpdateRequest(@NotBlank @Size(max = 100) String descripcion) {}
