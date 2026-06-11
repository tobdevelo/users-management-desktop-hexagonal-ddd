package com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli;

import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.controller.RecursoController;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.dto.CreateRecursoRequest;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.dto.RecursoResponse;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.dto.UpdateRecursoRequest;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.io.ConsoleIO;

import java.util.List;

public class RecursoManagementCli {

    private final RecursoController recursoController;
    private final ConsoleIO consoleIO;

    public RecursoManagementCli(RecursoController recursoController, ConsoleIO consoleIO) {
        this.recursoController = recursoController;
        this.consoleIO = consoleIO;
    }

    public void start() {
        boolean running = true;
        while (running) {
            System.out.println("\n--- GESTIÓN DE RECURSOS ---");
            System.out.println("1. Crear Recurso");
            System.out.println("2. Buscar Recurso por ID");
            System.out.println("3. Actualizar Recurso");
            System.out.println("4. Eliminar Recurso");
            System.out.println("5. Listar Todos los Recursos");
            System.out.println("6. Volver al Menú Principal");

            String option = consoleIO.readRequired("Seleccione una opción: ");

            switch (option) {
                case "1" -> registrarRecurso();
                case "2" -> buscarRecurso();
                case "3" -> modificarRecurso();
                case "4" -> borrarRecurso();
                case "5" -> listarRecursos();
                case "6" -> running = false;
                default -> System.out.println("Opción inválida. Intente de nuevo.");
            }
        }
    }

    private void registrarRecurso() {
        System.out.println("\n[REGISTRAR NUEVO RECURSO]");
        String tipo = consoleIO.readRequired("Tipo de Recurso (Ej: Portatil, Videobeam): ");
        String descripcion = consoleIO.readRequired("Descripción: ");
        String disponibilidad = consoleIO.readRequired("Disponibilidad (Disponible / Prestado): ");

        CreateRecursoRequest request = new CreateRecursoRequest(tipo, descripcion, disponibilidad);
        try {
            RecursoResponse response = recursoController.crearRecurso(request);
            System.out.println("✔ Recurso creado exitosamente con ID: " + response.idRecurso());
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    private void buscarRecurso() {
        System.out.println("\n[BUSCAR RECURSO]");
        String idStr = consoleIO.readRequired("Ingrese el ID del recurso: ");
        try {
            Integer id = Integer.parseInt(idStr);
            RecursoResponse response = recursoController.obtenerPorId(id);
            imprimirRecurso(response);
        } catch (Exception e) {
            System.out.println("❌ Error: Recurso no encontrado o ID inválido.");
        }
    }

    private void modificarRecurso() {
        System.out.println("\n[ACTUALIZAR RECURSO]");
        String idStr = consoleIO.readRequired("Ingrese el ID del recurso a editar: ");
        try {
            Integer id = Integer.parseInt(idStr);
            recursoController.obtenerPorId(id);

            String tipo = consoleIO.readRequired("Nuevo Tipo: ");
            String descripcion = consoleIO.readRequired("Nueva Descripción: ");
            String disponibilidad = consoleIO.readRequired("Nueva Disponibilidad: ");

            UpdateRecursoRequest request = new UpdateRecursoRequest(tipo, descripcion, disponibilidad);
            recursoController.actualizarRecurso(id, request);
            System.out.println("✔ Recurso actualizado correctamente.");
        } catch (Exception e) {
            System.out.println("❌ Error: No se pudo actualizar el recurso.");
        }
    }

    private void borrarRecurso() {
        System.out.println("\n[ELIMINAR RECURSO]");
        String idStr = consoleIO.readRequired("Ingrese el ID del recurso a eliminar: ");
        try {
            Integer id = Integer.parseInt(idStr);
            recursoController.eliminarRecurso(id);
            System.out.println("✔ Recurso eliminado correctamente.");
        } catch (Exception e) {
            System.out.println("❌ Error al eliminar el recurso.");
        }
    }

    private void listarRecursos() {
        System.out.println("\n[LISTA DE RECURSOS REGISTRADOS]");
        try {
            List<RecursoResponse> recursos = recursoController.listarTodos();
            if (recursos.isEmpty()) {
                System.out.println("No hay recursos en la base de datos.");
            } else {
                recursos.forEach(this::imprimirRecurso);
            }
        } catch (Exception e) {
            System.out.println("❌ Error al listar: " + e.getMessage());
        }
    }

    private void imprimirRecurso(RecursoResponse r) {
        System.out.println(String.format("ID: %d | Tipo: %s | Desc: %s | Estado: %s",
                r.idRecurso(), r.tipo(), r.descripcion(), r.disponibilidad()));
    }
}