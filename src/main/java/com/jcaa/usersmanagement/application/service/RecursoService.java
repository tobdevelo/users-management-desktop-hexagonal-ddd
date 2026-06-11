package com.jcaa.usersmanagement.application.service;

import com.jcaa.usersmanagement.application.port.out.IRecursoRepositoryPort;
import com.jcaa.usersmanagement.domain.exception.RecursoNotFoundException;
import com.jcaa.usersmanagement.domain.model.Recurso;
import java.util.List;

// El Servicio de Aplicación implementa y coordina los Casos de Uso del CRUDL.
public class RecursoService {

    // Atributo privado acoplado al puerto (Inversión de Dependencias - SOLID)
    private final IRecursoRepositoryPort recursoRepositoryPort;

    // Constructor que recibe el puerto. La infraestructura rellenará este espacio más adelante.
    public RecursoService(IRecursoRepositoryPort recursoRepositoryPort) {
        this.recursoRepositoryPort = recursoRepositoryPort;
    }

    // C - Caso de Uso: Crear un nuevo recurso
    public Recurso crearRecurso(Recurso recurso) {
        return recursoRepositoryPort.save(recurso);
    }

    // R - Caso de Uso: Consultar un recurso individual por su ID
    public Recurso obtenerPorId(Integer id) {
        // Si lo encuentra lo retorna; si no, lanza nuestra excepción controlada de dominio
        return recursoRepositoryPort.findById(id)
                .orElseThrow(() -> new RecursoNotFoundException("El recurso con ID " + id + " no existe."));
    }

    // U - Caso de Uso: Actualizar los datos de un recurso existente
    public Recurso actualizarRecurso(Integer id, Recurso recursoActualizado) {
        // Reutilizamos 'obtenerPorId' para validar si existe antes de editarlo
        Recurso existente = obtenerPorId(id);

        // Modificamos sus atributos con los datos nuevos que vienen de la vista
        existente.setTipo(recursoActualizado.getTipo());
        existente.setDescripcion(recursoActualizado.getDescripcion());
        existente.setDisponibilidad(recursoActualizado.getDisponibilidad());

        // Guardamos el objeto modificado mediante el puerto
        return recursoRepositoryPort.save(existente);
    }

    // D - Caso de Uso: Eliminar un recurso por su ID
    public void eliminarRecurso(Integer id) {
        obtenerPorId(id); // Valida que exista antes de intentar borrarlo
        recursoRepositoryPort.deleteById(id);
    }

    // L - Caso de Uso: Listar todos los recursos de forma masiva
    public List<Recurso> listarTodos() {
        return recursoRepositoryPort.findAll();
    }
}