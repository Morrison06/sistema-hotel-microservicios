package com.hotel.hotel.service;

import com.hotel.hotel.domain.HotelRepository;
import com.hotel.hotel.dto.HotelRequest;
import com.hotel.hotel.events.DomainEventPublisher;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class HotelServiceTest {
    @Test
    void createReturnsPersistedHotel() {
        HotelRepository repository = mock(HotelRepository.class);
        DomainEventPublisher publisher = mock(DomainEventPublisher.class);
        when(repository.existsById("H001")).thenReturn(false);
        when(repository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

        HotelService service = new HotelService(repository, publisher);
        var response = service.create(new HotelRequest("H001", "Hotel Centro", "LIM"));

        assertEquals("H001", response.codigoHotel());
        assertEquals("Hotel Centro", response.descripcion());
        assertEquals("LIM", response.codCiudad());
    }
}
