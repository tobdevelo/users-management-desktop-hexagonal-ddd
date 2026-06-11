package com.jcaa.usersmanagement;

import com.jcaa.usersmanagement.infrastructure.config.DependencyContainer;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.UserManagementCli;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.RecursoManagementCli;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.io.ConsoleIO;

import java.util.Scanner;

public final class Main {

  public static void main(final String[] args) {
    // Cambiamos el log por un println estándar para eliminar el error de compilación
    System.out.println("[INFO] Starting Users Management System...");

    final DependencyContainer container = new DependencyContainer();

    try (final Scanner scanner = new Scanner(System.in)) {
      final ConsoleIO consoleIO = new ConsoleIO(scanner, System.out);

      boolean exitSystem = false;
      while (!exitSystem) {
        System.out.println("\n=================================");
        System.out.println("   SISTEMA DE GESTIÓN PRINCIPAL   ");
        System.out.println("=================================");
        System.out.println("1. Gestionar Usuarios");
        System.out.println("2. Gestionar Recursos");
        System.out.println("3. Salir del Sistema");

        String mainOption = consoleIO.readRequired("Seleccione un módulo: ");

        switch (mainOption) {
          case "1" -> {
            // Abre el menú de usuarios original del profesor
            new UserManagementCli(container.userController(), consoleIO).start();
          }
          case "2" -> {
            // Abre tu nuevo menú de recursos sincronizado
            new RecursoManagementCli(container.recursoController(), consoleIO).start();
          }
          case "3" -> {
            System.out.println("Saliendo del sistema de forma segura... ¡Hasta luego!");
            exitSystem = true;
          }
          default -> System.out.println("Opción inválida. Intente de nuevo.");
        }
      }
    }
  }
}