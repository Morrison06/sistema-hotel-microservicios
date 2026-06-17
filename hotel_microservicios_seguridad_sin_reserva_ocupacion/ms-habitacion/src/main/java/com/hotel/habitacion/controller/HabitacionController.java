package com.hotel.habitacion.controller;

import com.hotel.habitacion.dto.HabitacionRequest;
import com.hotel.habitacion.dto.HabitacionResponse;
import com.hotel.habitacion.dto.HabitacionUpdateRequest;
import com.hotel.habitacion.service.HabitacionService;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/habitaciones")
public class HabitacionController {
    private final HabitacionService service;

    public HabitacionController(HabitacionService service) {
        this.service = service;
    }

    @GetMapping
    public List<HabitacionResponse> findAll(@RequestParam(required = false) String codigoHotel) {
        if (codigoHotel != null && !codigoHotel.isBlank()) {
            return service.findByHotel(codigoHotel);
        }
        return service.findAll();
    }

    @GetMapping("/{codigoHabitacion}")
    public HabitacionResponse findById(@PathVariable String codigoHabitacion) {
        return service.findById(codigoHabitacion);
    }

    @PostMapping
    public ResponseEntity<HabitacionResponse> create(@Valid @RequestBody HabitacionRequest request) {
        HabitacionResponse response = service.create(request);
        return ResponseEntity.created(URI.create("/habitaciones/" + response.codigoHabitacion())).body(response);
    }

    @PutMapping("/{codigoHabitacion}")
    public HabitacionResponse update(@PathVariable String codigoHabitacion, @Valid @RequestBody HabitacionUpdateRequest request) {
        return service.update(codigoHabitacion, request);
    }

    @DeleteMapping("/{codigoHabitacion}")
    public ResponseEntity<Void> delete(@PathVariable String codigoHabitacion) {
        service.delete(codigoHabitacion);
        return ResponseEntity.noContent().build();
    }
}
