package com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.controller;

import com.jcaa.usersmanagement.application.service.RecursoService;
import com.jcaa.usersmanagement.domain.model.Recurso;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.dto.CreateRecursoRequest;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.dto.RecursoResponse;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.dto.UpdateRecursoRequest;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.mapper.RecursoDtoMapper;

import java.util.List;
import java.util.stream.Collectors;

public class RecursoController {

    private final RecursoService recursoService;

    public RecursoController(RecursoService recursoService) {
        this.recursoService = recursoService;
    }

    public RecursoResponse crearRecurso(CreateRecursoRequest request) {
        Recurso dominioIn = RecursoDtoMapper.toDomain(request);
        Recurso dominioOut = recursoService.crearRecurso(dominioIn);
        return RecursoDtoMapper.toResponse(dominioOut);
    }

    public RecursoResponse obtenerPorId(Integer id) {
        Recurso dominio = recursoService.obtenerPorId(id);
        return RecursoDtoMapper.toResponse(dominio);
    }

    public RecursoResponse actualizarRecurso(Integer id, UpdateRecursoRequest request) {
        Recurso dominioIn = RecursoDtoMapper.toDomain(request);
        Recurso dominioOut = recursoService.actualizarRecurso(id, dominioIn);
        return RecursoDtoMapper.toResponse(dominioOut);
    }

    public void eliminarRecurso(Integer id) {
        recursoService.eliminarRecurso(id);
    }

    public List<RecursoResponse> listarTodos() {
        return recursoService.listarTodos().stream()
                .map(RecursoDtoMapper::toResponse)
                .collect(Collectors.toList());
    }
}