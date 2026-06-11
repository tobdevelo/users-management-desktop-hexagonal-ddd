package com.jcaa.usersmanagement.application.port.out;

import com.jcaa.usersmanagement.domain.model.Recurso;
import com.jcaa.usersmanagement.infrastructure.adapter.persistence.exception.PersistenceException;

import java.util.List;
import java.util.Optional;

// Un Puerto de Salida es una interfaz en Arquitectura Hexagonal.
// Define QUÉ acciones requerimos de la persistencia (Base de Datos),
// aislando por completo al dominio de los detalles técnicos de MySQL.
public interface IRecursoRepositoryPort {

    // Método para guardar un recurso nuevo o guardar modificaciones de uno existente
    Recurso save(Recurso recurso);

    // Método para buscar un recurso por su ID (Usa 'Optional' por si no existe en la BD)
    Optional<Recurso> findById(Integer id);

    // Método para traer la lista de todos los recursos (Operación Listar)
    List<Recurso> findAll() throws PersistenceException;

    // Método para eliminar físicamente un recurso usando su ID (Operación Eliminar)
    void deleteById(Integer id);
}