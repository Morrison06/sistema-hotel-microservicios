package com.hotel.categoria.service;

import com.hotel.categoria.domain.CategoriaRepository;
import com.hotel.categoria.dto.CategoriaRequest;
import com.hotel.categoria.events.DomainEventPublisher;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class CategoriaServiceTest {
    @Test
    void createReturnsPersistedCategoria() {
        CategoriaRepository repository = mock(CategoriaRepository.class);
        DomainEventPublisher publisher = mock(DomainEventPublisher.class);
        when(repository.existsById("CAT01")).thenReturn(false);
        when(repository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

        CategoriaService service = new CategoriaService(repository, publisher);
        var response = service.create(new CategoriaRequest("CAT01", "Suite Ejecutiva"));

        assertEquals("CAT01", response.codigoCategoria());
        assertEquals("Suite Ejecutiva", response.descripcion());
    }
}
