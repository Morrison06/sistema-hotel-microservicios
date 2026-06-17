package com.hotel.hotel.controller;

import com.hotel.hotel.dto.HotelRequest;
import com.hotel.hotel.dto.HotelResponse;
import com.hotel.hotel.dto.HotelUpdateRequest;
import com.hotel.hotel.service.HotelService;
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
@RequestMapping("/hoteles")
public class HotelController {
    private final HotelService service;

    public HotelController(HotelService service) {
        this.service = service;
    }

    @GetMapping
    public List<HotelResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{codigoHotel}")
    public HotelResponse findById(@PathVariable String codigoHotel) {
        return service.findById(codigoHotel);
    }

    @PostMapping
    public ResponseEntity<HotelResponse> create(@Valid @RequestBody HotelRequest request) {
        HotelResponse response = service.create(request);
        return ResponseEntity.created(URI.create("/hoteles/" + response.codigoHotel())).body(response);
    }

    @PutMapping("/{codigoHotel}")
    public HotelResponse update(@PathVariable String codigoHotel, @Valid @RequestBody HotelUpdateRequest request) {
        return service.update(codigoHotel, request);
    }

    @DeleteMapping("/{codigoHotel}")
    public ResponseEntity<Void> delete(@PathVariable String codigoHotel) {
        service.delete(codigoHotel);
        return ResponseEntity.noContent().build();
    }
}
