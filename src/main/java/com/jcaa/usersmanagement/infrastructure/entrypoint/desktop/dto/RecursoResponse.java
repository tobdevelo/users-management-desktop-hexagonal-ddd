package com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.dto;

public record RecursoResponse(
        Integer idRecurso,
        String tipo,
        String descripcion,
        String disponibilidad
) {}