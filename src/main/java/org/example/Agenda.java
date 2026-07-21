package org.example;

import java.util.Arrays;
import java.util.Comparator;

public class Agenda {
    private Contacto[] contactos;

    public Agenda() {
        this.contactos = new Contacto[10];
    }

    public Agenda(int tamanoMaximo) {
        if (tamanoMaximo <= 0) {
            throw new IllegalArgumentException("El tamaño máximo debe ser mayor que 0");
        }
        this.contactos = new Contacto[tamanoMaximo];
    }

    public void añadirContacto(Contacto c) {
        if (c == null) return;

        if (agendaLlena()) {
            return; // El mensaje de agenda llena ya se muestra en agendaLlena()
        }

        if (existeContacto(c)) {
            System.out.println("No se pudo añadir: El contacto ya existe en la agenda.");
            return;
        }

        // Buscar la primera posición libre en el arreglo
        for (int i = 0; i < contactos.length; i++) {
            if (contactos[i] == null) {
                contactos[i] = c;
                System.out.println("Contacto añadido exitosamente.");
                return;
            }
        }
    }

    public boolean existeContacto(Contacto c) {
        if (c == null) return false;
        for (Contacto contacto : contactos) {
            if (contacto != null && contacto.equals(c)) {
                return true;
            }
        }
        return false;
    }

    public void listarContactos() {
        int ocupados = 0;
        for (Contacto c : contactos) {
            if (c != null) ocupados++;
        }

        if (ocupados == 0) {
            System.out.println("La agenda está vacía.");
            return;
        }

        // Crear una copia sin elementos nulos para ordenar
        Contacto[] copia = new Contacto[ocupados];
        int idx = 0;
        for (Contacto c : contactos) {
            if (c != null) {
                copia[idx++] = c;
            }
        }

        // Ordenar alfabéticamente por nombre y luego por apellido
        Arrays.sort(copia, new Comparator<Contacto>() {
            @Override
            public int compare(Contacto c1, Contacto c2) {
                int res = c1.getNombre().compareToIgnoreCase(c2.getNombre());
                if (res != 0) {
                    return res;
                }
                return c1.getApellido().compareToIgnoreCase(c2.getApellido());
            }
        });

        System.out.println("--- LISTA DE CONTACTOS ---");
        for (Contacto c : copia) {
            System.out.println(c.getNombre() + " " + c.getApellido() + " - " + c.getTelefono());
        }
    }

    public void buscaContacto(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            System.out.println("Debe ingresar un término de búsqueda válido.");
            return;
        }

        String termino = nombre.trim().toLowerCase();
        boolean encontrado = false;

        for (Contacto c : contactos) {
            if (c != null) {
                String nombreCompleto = (c.getNombre() + " " + c.getApellido()).toLowerCase();
                if (nombreCompleto.contains(termino)) {
                    System.out.println("Teléfono de " + c.getNombre() + " " + c.getApellido() + ": " + c.getTelefono());
                    encontrado = true;
                }
            }
        }

        if (!encontrado) {
            System.out.println("Contacto no encontrado.");
        }
    }

    public boolean eliminarContacto(Contacto c) {
        if (c == null) return false;

        for (int i = 0; i < contactos.length; i++) {
            if (contactos[i] != null && contactos[i].equals(c)) {
                System.out.println("El contacto " + contactos[i].getNombre() + " " + contactos[i].getApellido() + " ha sido eliminado exitosamente.");
                contactos[i] = null;
                return true;
            }
        }

        System.out.println("No se pudo eliminar: El contacto no existe en la agenda.");
        return false;
    }

    public void modificarTelefono(String nombre, String apellido, String nuevoTelefono) {
        if (nombre == null || apellido == null) return;

        for (Contacto c : contactos) {
            if (c != null && c.getNombre().equalsIgnoreCase(nombre.trim()) 
                    && c.getApellido().equalsIgnoreCase(apellido.trim())) {
                try {
                    c.setTelefono(nuevoTelefono);
                    System.out.println("Teléfono modificado exitosamente.");
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
                return;
            }
        }
        System.out.println("No se pudo modificar: El contacto no existe.");
    }

    public boolean agendaLlena() {
        for (Contacto c : contactos) {
            if (c == null) {
                return false; // Si hay al menos un espacio nulo, no está llena
            }
        }
        System.out.println("La agenda está llena. No hay espacio disponible para nuevos contactos.");
        return true;
    }

    public int espacioLibres() {
        int vacios = 0;
        for (Contacto c : contactos) {
            if (c == null) {
                vacios++;
            }
        }
        return vacios;
    }
}
