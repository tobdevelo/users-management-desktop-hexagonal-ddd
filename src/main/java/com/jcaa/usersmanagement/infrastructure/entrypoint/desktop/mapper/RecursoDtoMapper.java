package com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.mapper;

import com.jcaa.usersmanagement.domain.model.Recurso;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.dto.CreateRecursoRequest;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.dto.RecursoResponse;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.dto.UpdateRecursoRequest;

public class RecursoDtoMapper {

    public static Recurso toDomain(CreateRecursoRequest request) {
        if (request == null) return null;
        return new Recurso(null, request.tipo(), request.descripcion(), request.disponibilidad());
    }

    public static Recurso toDomain(UpdateRecursoRequest request) {
        if (request == null) return null;
        return new Recurso(null, request.tipo(), request.descripcion(), request.disponibilidad());
    }

    public static RecursoResponse toResponse(Recurso domain) {
        if (domain == null) return null;
        return new RecursoResponse(
                domain.getIdRecurso(),
                domain.getTipo(),
                domain.getDescripcion(),
                domain.getDisponibilidad()
        );
    }
}