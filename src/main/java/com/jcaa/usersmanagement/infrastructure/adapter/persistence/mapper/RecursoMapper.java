package com.jcaa.usersmanagement.infrastructure.adapter.persistence.mapper;

import com.jcaa.usersmanagement.domain.model.Recurso;
import com.jcaa.usersmanagement.infrastructure.adapter.persistence.entity.RecursoEntity;

// El Mapper es un traductor de datos.
// Convierte objetos de Dominio a Entidades de base de datos y viceversa,
// garantizando que el dominio nunca se contamine con la infraestructura.
public class RecursoMapper {

    // Convierte de Entidad de Base de Datos a Modelo de Dominio Puro
    public static Recurso toDomain(RecursoEntity entity) {
        if (entity == null) return null;
        return new Recurso(
                entity.getIdRecurso(),
                entity.getTipo(),
                entity.getDescripcion(),
                entity.getDisponibilidad()
        );
    }

    // Convierte de Modelo de Dominio Puro a Entidad de Base de Datos
    public static RecursoEntity toEntity(Recurso domain) {
        if (domain == null) return null;
        return new RecursoEntity(
                domain.getIdRecurso(),
                domain.getTipo(),
                domain.getDescripcion(),
                domain.getDisponibilidad()
        );
    }
}
