package com.hotel.categoria.controller;

import com.hotel.categoria.dto.CategoriaRequest;
import com.hotel.categoria.dto.CategoriaResponse;
import com.hotel.categoria.dto.CategoriaUpdateRequest;
import com.hotel.categoria.service.CategoriaService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {
    private final CategoriaService service;

    public CategoriaController(CategoriaService service) {
        this.service = service;
    }

    @GetMapping
    public List<CategoriaResponse> findAll() { return service.findAll(); }

    @GetMapping("/{codigoCategoria}")
    public CategoriaResponse findById(@PathVariable String codigoCategoria) { return service.findById(codigoCategoria); }

    @PostMapping
    public ResponseEntity<CategoriaResponse> create(@Valid @RequestBody CategoriaRequest request) {
        CategoriaResponse response = service.create(request);
        return ResponseEntity.created(URI.create("/categorias/" + response.codigoCategoria())).body(response);
    }

    @PutMapping("/{codigoCategoria}")
    public CategoriaResponse update(@PathVariable String codigoCategoria, @Valid @RequestBody CategoriaUpdateRequest request) {
        return service.update(codigoCategoria, request);
    }

    @DeleteMapping("/{codigoCategoria}")
    public ResponseEntity<Void> delete(@PathVariable String codigoCategoria) {
        service.delete(codigoCategoria);
        return ResponseEntity.noContent().build();
    }
}
