package com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.dto;

public record UpdateRecursoRequest(
        String tipo,
        String descripcion,
        String disponibilidad
) {}
