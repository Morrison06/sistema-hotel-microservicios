package com.hotel.habitacion.domain;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HabitacionRepository extends JpaRepository<Habitacion, String> {
    List<Habitacion> findByCodigoHotel(String codigoHotel);
    List<Habitacion> findByCodigoCategoria(String codigoCategoria);
}
