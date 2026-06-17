package com.hotel.habitacion.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ms-hotel", path = "/hoteles")
public interface HotelClient {
    @GetMapping("/{codigoHotel}")
    HotelClientResponse findById(@PathVariable String codigoHotel);
    record HotelClientResponse(String codigoHotel, String descripcion, String codCiudad) {}
}
