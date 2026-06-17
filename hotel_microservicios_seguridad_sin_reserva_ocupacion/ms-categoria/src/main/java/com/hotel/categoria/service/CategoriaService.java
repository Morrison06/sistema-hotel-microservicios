package com.hotel.categoria.service;

import com.hotel.categoria.api.BusinessException;
import com.hotel.categoria.api.NotFoundException;
import com.hotel.categoria.domain.Categoria;
import com.hotel.categoria.domain.CategoriaRepository;
import com.hotel.categoria.dto.CategoriaRequest;
import com.hotel.categoria.dto.CategoriaResponse;
import com.hotel.categoria.dto.CategoriaUpdateRequest;
import com.hotel.categoria.events.DomainEventPublisher;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CategoriaService {
    private final CategoriaRepository repository;
    private final DomainEventPublisher eventPublisher;

    public CategoriaService(CategoriaRepository repository, DomainEventPublisher eventPublisher) {
        this.repository = repository;
        this.eventPublisher = eventPublisher;
    }

    @Transactional(readOnly = true)
    public List<CategoriaResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public CategoriaResponse findById(String codigoCategoria) {
        return repository.findById(codigoCategoria).map(this::toResponse)
                .orElseThrow(() -> new NotFoundException("No existe la categoría: " + codigoCategoria));
    }

    @Transactional
    public CategoriaResponse create(CategoriaRequest request) {
        if (repository.existsById(request.codigoCategoria())) {
            throw new BusinessException("Ya existe la categoría: " + request.codigoCategoria());
        }
        Categoria categoria = repository.save(new Categoria(request.codigoCategoria(), request.descripcion()));
        eventPublisher.publish("categoria.creada", Map.of("codigoCategoria", categoria.getCodigoCategoria()));
        return toResponse(categoria);
    }

    @Transactional
    public CategoriaResponse update(String codigoCategoria, CategoriaUpdateRequest request) {
        Categoria categoria = repository.findById(codigoCategoria)
                .orElseThrow(() -> new NotFoundException("No existe la categoría: " + codigoCategoria));
        categoria.setDescripcion(request.descripcion());
        eventPublisher.publish("categoria.actualizada", Map.of("codigoCategoria", categoria.getCodigoCategoria()));
        return toResponse(repository.save(categoria));
    }

    @Transactional
    public void delete(String codigoCategoria) {
        if (!repository.existsById(codigoCategoria)) {
            throw new NotFoundException("No existe la categoría: " + codigoCategoria);
        }
        repository.deleteById(codigoCategoria);
        eventPublisher.publish("categoria.eliminada", Map.of("codigoCategoria", codigoCategoria));
    }

    private CategoriaResponse toResponse(Categoria categoria) {
        return new CategoriaResponse(categoria.getCodigoCategoria(), categoria.getDescripcion());
    }
}
