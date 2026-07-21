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
        if (c == null) throw new IllegalArgumentException("El contacto no puede ser nulo");

        if (agendaLlena()) {
            throw new IllegalStateException("La agenda está llena. No hay espacio disponible para nuevos contactos.");
        }

        if (existeContacto(c)) {
            throw new IllegalArgumentException("El contacto ya existe en la agenda.");
        }

        for (int i = 0; i < contactos.length; i++) {
            if (contactos[i] == null) {
                contactos[i] = c;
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

    public Contacto[] getContactos() {
        int ocupados = 0;
        for (Contacto c : contactos) {
            if (c != null) ocupados++;
        }

        Contacto[] copia = new Contacto[ocupados];
        int idx = 0;
        for (Contacto c : contactos) {
            if (c != null) {
                copia[idx++] = c;
            }
        }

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

        return copia;
    }

    public Contacto[] buscarContactos(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return new Contacto[0];
        }

        String termino = nombre.trim().toLowerCase();
        Contacto[] todos = getContactos();
        
        int coincidencias = 0;
        for (Contacto c : todos) {
            String nombreCompleto = (c.getNombre() + " " + c.getApellido()).toLowerCase();
            if (nombreCompleto.contains(termino)) {
                coincidencias++;
            }
        }
        
        Contacto[] resultado = new Contacto[coincidencias];
        int idx = 0;
        for (Contacto c : todos) {
            String nombreCompleto = (c.getNombre() + " " + c.getApellido()).toLowerCase();
            if (nombreCompleto.contains(termino)) {
                resultado[idx++] = c;
            }
        }
        return resultado;
    }

    public boolean eliminarContacto(Contacto c) {
        if (c == null) return false;

        for (int i = 0; i < contactos.length; i++) {
            if (contactos[i] != null && contactos[i].equals(c)) {
                contactos[i] = null;
                return true;
            }
        }
        return false;
    }

    public void modificarTelefono(String nombre, String apellido, String nuevoTelefono) {
        if (nombre == null || apellido == null) throw new IllegalArgumentException("Nombre o apellido nulos.");

        for (Contacto c : contactos) {
            if (c != null && c.getNombre().equalsIgnoreCase(nombre.trim()) 
                    && c.getApellido().equalsIgnoreCase(apellido.trim())) {
                c.setTelefono(nuevoTelefono);
                return;
            }
        }
        throw new IllegalArgumentException("El contacto no existe en la agenda.");
    }

    public boolean agendaLlena() {
        for (Contacto c : contactos) {
            if (c == null) {
                return false;
            }
        }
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
