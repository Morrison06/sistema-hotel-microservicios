package com.hotel.habitacion.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ms-categoria", path = "/categorias")
public interface CategoriaClient {
    @GetMapping("/{codigoCategoria}")
    CategoriaClientResponse findById(@PathVariable String codigoCategoria);
    record CategoriaClientResponse(String codigoCategoria, String descripcion) {}
}
