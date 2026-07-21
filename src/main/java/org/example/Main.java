package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Agenda agenda = null;

        System.out.println("========== CONFIGURACIÓN DE LA AGENDA ==========");
        System.out.println("1. Usar tamaño por defecto (10 contactos)");
        System.out.println("2. Definir tamaño máximo personalizado");
        System.out.print("Seleccione una opción: ");

        int configOp = leerEntero(sc);
        if (configOp == 2) {
            System.out.print("Ingrese el tamaño máximo de la agenda: ");
            int tam = leerEntero(sc);
            while (tam <= 0) {
                System.out.print("El tamaño debe ser mayor que 0. Intente de nuevo: ");
                tam = leerEntero(sc);
            }
            agenda = new Agenda(tam);
        } else {
            agenda = new Agenda();
        }

        // Precargar 10 contactos de prueba (Colombia)
        precargarContactos(agenda);

        int opcion;
        do {
            System.out.println("\n========== MENÚ DE LA AGENDA ==========");
            System.out.println("1. Agregar contacto");
            System.out.println("2. Buscar contacto");
            System.out.println("3. Eliminar contacto");
            System.out.println("4. Listar contactos");
            System.out.println("5. Modificar teléfono");
            System.out.println("6. Verificar si la agenda está llena");
            System.out.println("7. Ver espacios libres");
            System.out.println("8. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero(sc);

            switch (opcion) {
                case 1:
                    try {
                        System.out.print("Nombre: ");
                        String nombre = sc.nextLine();

                        System.out.print("Apellido: ");
                        String apellido = sc.nextLine();

                        System.out.print("Teléfono (ej. +57 300 1234567): ");
                        String telefono = sc.nextLine();

                        Contacto contacto = new Contacto(nombre, apellido, telefono);
                        agenda.añadirContacto(contacto);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error al registrar contacto: " + e.getMessage());
                    }
                    break;

                case 2:
                    System.out.print("Ingrese el nombre o apellido a buscar: ");
                    String query = sc.nextLine();
                    agenda.buscaContacto(query);
                    break;

                case 3:
                    System.out.print("Ingrese el nombre del contacto a eliminar: ");
                    String nEliminar = sc.nextLine();
                    System.out.print("Ingrese el apellido del contacto a eliminar: ");
                    String aEliminar = sc.nextLine();

                    Contacto tempEliminar = new Contacto(nEliminar, aEliminar, "12345678");
                    agenda.eliminarContacto(tempEliminar);
                    break;

                case 4:
                    agenda.listarContactos();
                    break;

                case 5:
                    System.out.print("Ingrese el nombre del contacto: ");
                    String nMod = sc.nextLine();
                    System.out.print("Ingrese el apellido del contacto: ");
                    String aMod = sc.nextLine();
                    System.out.print("Ingrese el nuevo teléfono: ");
                    String nuevoTel = sc.nextLine();

                    agenda.modificarTelefono(nMod, aMod, nuevoTel);
                    break;

                case 6:
                    if (!agenda.agendaLlena()) {
                        System.out.println("La agenda aún tiene espacio disponible.");
                    }
                    break;

                case 7:
                    System.out.println("Espacios libres en la agenda: " + agenda.espacioLibres());
                    break;

                case 8:
                    System.out.println("Gracias por usar la agenda. ¡Hasta luego!");
                    break;

                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
        } while (opcion != 8);

        sc.close();
    }

    private static void precargarContactos(Agenda agenda) {
        System.out.println("\nCargando contactos de prueba de Colombia...");
        try {
            agenda.añadirContacto(new Contacto("Juan", "Pérez", "+57 300 1234567"));
            agenda.añadirContacto(new Contacto("María", "Gómez", "+57 300 2345678"));
            agenda.añadirContacto(new Contacto("Carlos", "Rodríguez", "+57 300 3456789"));
            agenda.añadirContacto(new Contacto("Ana", "Martínez", "+57 300 4567890"));
            agenda.añadirContacto(new Contacto("Luis", "Hernández", "+57 300 5678901"));
            agenda.añadirContacto(new Contacto("Laura", "Díaz", "+57 300 6789012"));
            agenda.añadirContacto(new Contacto("Diego", "Torres", "+57 300 7890123"));
            agenda.añadirContacto(new Contacto("Sofía", "Flores", "+57 300 8901234"));
            agenda.añadirContacto(new Contacto("Javier", "Ruiz", "+57 300 9012345"));
            agenda.añadirContacto(new Contacto("Elena", "Morales", "+57 300 0123456"));
            System.out.println("Se han precargado 10 contactos exitosamente.\n");
        } catch (IllegalArgumentException e) {
            System.out.println("Error al precargar algunos contactos: " + e.getMessage());
        }
    }

    private static int leerEntero(Scanner scanner) {
        while (true) {
            try {
                String linea = scanner.nextLine();
                return Integer.parseInt(linea.trim());
            } catch (NumberFormatException e) {
                System.out.print("Entrada no válida. Por favor, ingrese un número entero: ");
            }
        }
    }
}