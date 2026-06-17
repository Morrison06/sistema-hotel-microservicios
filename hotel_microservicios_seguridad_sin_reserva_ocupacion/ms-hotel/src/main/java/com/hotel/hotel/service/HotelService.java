package com.hotel.hotel.service;

import com.hotel.hotel.api.BusinessException;
import com.hotel.hotel.api.NotFoundException;
import com.hotel.hotel.domain.Hotel;
import com.hotel.hotel.domain.HotelRepository;
import com.hotel.hotel.dto.HotelRequest;
import com.hotel.hotel.dto.HotelResponse;
import com.hotel.hotel.dto.HotelUpdateRequest;
import com.hotel.hotel.events.DomainEventPublisher;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class HotelService {
    private final HotelRepository repository;
    private final DomainEventPublisher eventPublisher;

    public HotelService(HotelRepository repository, DomainEventPublisher eventPublisher) {
        this.repository = repository;
        this.eventPublisher = eventPublisher;
    }

    @Transactional(readOnly = true)
    public List<HotelResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public HotelResponse findById(String codigoHotel) {
        return repository.findById(codigoHotel).map(this::toResponse)
                .orElseThrow(() -> new NotFoundException("No existe el hotel: " + codigoHotel));
    }

    @Transactional
    public HotelResponse create(HotelRequest request) {
        if (repository.existsById(request.codigoHotel())) {
            throw new BusinessException("Ya existe el hotel: " + request.codigoHotel());
        }
        Hotel hotel = repository.save(new Hotel(request.codigoHotel(), request.descripcion(), request.codCiudad()));
        eventPublisher.publish("hotel.creado", Map.of("codigoHotel", hotel.getCodigoHotel()));
        return toResponse(hotel);
    }

    @Transactional
    public HotelResponse update(String codigoHotel, HotelUpdateRequest request) {
        Hotel hotel = repository.findById(codigoHotel)
                .orElseThrow(() -> new NotFoundException("No existe el hotel: " + codigoHotel));
        hotel.setDescripcion(request.descripcion());
        hotel.setCodCiudad(request.codCiudad());
        eventPublisher.publish("hotel.actualizado", Map.of("codigoHotel", hotel.getCodigoHotel()));
        return toResponse(repository.save(hotel));
    }

    @Transactional
    public void delete(String codigoHotel) {
        if (!repository.existsById(codigoHotel)) {
            throw new NotFoundException("No existe el hotel: " + codigoHotel);
        }
        repository.deleteById(codigoHotel);
        eventPublisher.publish("hotel.eliminado", Map.of("codigoHotel", codigoHotel));
    }

    private HotelResponse toResponse(Hotel hotel) {
        return new HotelResponse(hotel.getCodigoHotel(), hotel.getDescripcion(), hotel.getCodCiudad());
    }
}
