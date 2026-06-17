package com.hotel.habitacion.service;

import com.hotel.habitacion.client.CategoriaClient;
import com.hotel.habitacion.client.HotelClient;
import com.hotel.habitacion.domain.HabitacionRepository;
import com.hotel.habitacion.dto.HabitacionRequest;
import com.hotel.habitacion.events.DomainEventPublisher;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class HabitacionServiceTest {
    @Test
    void createValidatesReferencesAndReturnsHabitacion() {
        HabitacionRepository repository = mock(HabitacionRepository.class);
        HotelClient hotelClient = mock(HotelClient.class);
        CategoriaClient categoriaClient = mock(CategoriaClient.class);
        DomainEventPublisher publisher = mock(DomainEventPublisher.class);
        when(repository.existsById("HB001")).thenReturn(false);
        when(hotelClient.findById("H001")).thenReturn(new HotelClient.HotelClientResponse("H001", "Hotel Centro", "LIM"));
        when(categoriaClient.findById("CAT01")).thenReturn(new CategoriaClient.CategoriaClientResponse("CAT01", "Suite"));
        when(repository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

        HabitacionService service = new HabitacionService(repository, hotelClient, categoriaClient, publisher);
        var response = service.create(new HabitacionRequest("HB001", "H001", "301", "CAT01", 2));

        assertEquals("HB001", response.codigoHabitacion());
        assertEquals("H001", response.codigoHotel());
        assertEquals("CAT01", response.codigoCategoria());
    }
}
