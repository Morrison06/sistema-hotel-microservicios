package com.hotel.habitacion.service;

import com.hotel.habitacion.api.BusinessException;
import com.hotel.habitacion.api.NotFoundException;
import com.hotel.habitacion.client.CategoriaClient;
import com.hotel.habitacion.client.HotelClient;
import com.hotel.habitacion.domain.Habitacion;
import com.hotel.habitacion.domain.HabitacionRepository;
import com.hotel.habitacion.dto.HabitacionRequest;
import com.hotel.habitacion.dto.HabitacionResponse;
import com.hotel.habitacion.dto.HabitacionUpdateRequest;
import com.hotel.habitacion.events.DomainEventPublisher;
import feign.FeignException;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class HabitacionService {
    private final HabitacionRepository repository;
    private final HotelClient hotelClient;
    private final CategoriaClient categoriaClient;
    private final DomainEventPublisher eventPublisher;

    public HabitacionService(HabitacionRepository repository, HotelClient hotelClient,
                             CategoriaClient categoriaClient, DomainEventPublisher eventPublisher) {
        this.repository = repository;
        this.hotelClient = hotelClient;
        this.categoriaClient = categoriaClient;
        this.eventPublisher = eventPublisher;
    }

    @Transactional(readOnly = true)
    public List<HabitacionResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public HabitacionResponse findById(String codigoHabitacion) {
        return repository.findById(codigoHabitacion).map(this::toResponse)
                .orElseThrow(() -> new NotFoundException("No existe la habitación: " + codigoHabitacion));
    }

    @Transactional(readOnly = true)
    public List<HabitacionResponse> findByHotel(String codigoHotel) {
        return repository.findByCodigoHotel(codigoHotel).stream().map(this::toResponse).toList();
    }

    @Transactional
    public HabitacionResponse create(HabitacionRequest request) {
        if (repository.existsById(request.codigoHabitacion())) {
            throw new BusinessException("Ya existe la habitación: " + request.codigoHabitacion());
        }
        validateReferences(request.codigoHotel(), request.codigoCategoria());
        Habitacion habitacion = repository.save(new Habitacion(
                request.codigoHabitacion(), request.codigoHotel(), request.nroHabitacion(),
                request.codigoCategoria(), request.capacidadMaxima()
        ));
        eventPublisher.publish("habitacion.creada", Map.of("codigoHabitacion", habitacion.getCodigoHabitacion()));
        return toResponse(habitacion);
    }

    @Transactional
    public HabitacionResponse update(String codigoHabitacion, HabitacionUpdateRequest request) {
        Habitacion habitacion = repository.findById(codigoHabitacion)
                .orElseThrow(() -> new NotFoundException("No existe la habitación: " + codigoHabitacion));
        validateReferences(request.codigoHotel(), request.codigoCategoria());
        habitacion.setCodigoHotel(request.codigoHotel());
        habitacion.setNroHabitacion(request.nroHabitacion());
        habitacion.setCodigoCategoria(request.codigoCategoria());
        habitacion.setCapacidadMaxima(request.capacidadMaxima());
        eventPublisher.publish("habitacion.actualizada", Map.of("codigoHabitacion", habitacion.getCodigoHabitacion()));
        return toResponse(repository.save(habitacion));
    }

    @Transactional
    public void delete(String codigoHabitacion) {
        if (!repository.existsById(codigoHabitacion)) {
            throw new NotFoundException("No existe la habitación: " + codigoHabitacion);
        }
        repository.deleteById(codigoHabitacion);
        eventPublisher.publish("habitacion.eliminada", Map.of("codigoHabitacion", codigoHabitacion));
    }

    private void validateReferences(String codigoHotel, String codigoCategoria) {
        try {
            hotelClient.findById(codigoHotel);
        } catch (FeignException.NotFound ex) {
            throw new BusinessException("El hotel no existe: " + codigoHotel);
        } catch (FeignException ex) {
            throw new BusinessException("No se pudo validar el hotel: " + codigoHotel);
        }

        try {
            categoriaClient.findById(codigoCategoria);
        } catch (FeignException.NotFound ex) {
            throw new BusinessException("La categoría no existe: " + codigoCategoria);
        } catch (FeignException ex) {
            throw new BusinessException("No se pudo validar la categoría: " + codigoCategoria);
        }
    }

    private HabitacionResponse toResponse(Habitacion habitacion) {
        return new HabitacionResponse(
                habitacion.getCodigoHabitacion(),
                habitacion.getCodigoHotel(),
                habitacion.getNroHabitacion(),
                habitacion.getCodigoCategoria(),
                habitacion.getCapacidadMaxima()
        );
    }
}
