package com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.dto;

public record CreateRecursoRequest(
        String tipo,
        String descripcion,
        String disponibilidad
) {}
