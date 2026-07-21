package org.example;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaPrincipal extends JFrame {

    private Agenda agenda;
    private DefaultTableModel modeloTabla;
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtTelefono;

    public VentanaPrincipal() {
        agenda = new Agenda();

        setTitle("Agenda Telefonica");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(new EmptyBorder(15, 15, 15, 15));
        panelPrincipal.setBackground(new Color(240, 240, 245));

        JLabel titulo = new JLabel("Agenda Telefónica", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setForeground(new Color(9, 15, 82));
        titulo.setBorder(new EmptyBorder(0, 0, 10, 0));
        panelPrincipal.add(titulo, BorderLayout.NORTH);

        JPanel panelFormulario = new JPanel(new GridLayout(8, 1, 5, 8));
        panelFormulario.setBackground(Color.WHITE);
        panelFormulario.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Datos del Contacto"),
                new EmptyBorder(50, 10, 10, 10)
        ));
        panelFormulario.setPreferredSize(new Dimension(250, 0));

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setFont(new Font("Arial", Font.BOLD, 13));
        txtNombre = new JTextField();

        JLabel lblApellido = new JLabel("Apellido:");
        lblApellido.setFont(new Font("Arial", Font.BOLD, 13));
        txtApellido = new JTextField();

        JLabel lblTelefono = new JLabel("Teléfono:");
        lblTelefono.setFont(new Font("Arial", Font.BOLD, 13));
        txtTelefono = new JTextField();

        JButton btnAgregar = new JButton("Agregar Contacto");
        btnAgregar.setBackground(new Color(76, 175, 80));
        btnAgregar.setForeground(Color.WHITE);
        btnAgregar.setFont(new Font("Arial", Font.BOLD, 13));
        btnAgregar.setFocusPainted(false);

        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarContacto();
            }
        });

        panelFormulario.add(lblNombre);
        panelFormulario.add(txtNombre);
        panelFormulario.add(lblApellido);
        panelFormulario.add(txtApellido);
        panelFormulario.add(lblTelefono);
        panelFormulario.add(txtTelefono);
        panelFormulario.add(new JLabel());
        panelFormulario.add(btnAgregar);

        panelPrincipal.add(panelFormulario, BorderLayout.WEST);

        String[] columnas = {"#", "Nombre", "Apellido", "Telefono"};
        modeloTabla = new DefaultTableModel(null, columnas);
        JTable tabla = new JTable(modeloTabla);
        tabla.setRowHeight(28);
        tabla.setFont(new Font("Arial", Font.PLAIN, 13));
        tabla.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        tabla.getTableHeader().setBackground(new Color(50, 50, 120));
        tabla.getTableHeader().setForeground(Color.WHITE);
        JScrollPane scrollTabla = new JScrollPane(tabla);
        scrollTabla.setBorder(BorderFactory.createTitledBorder("Contactos Registrados"));
        panelPrincipal.add(scrollTabla, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        panelBotones.setBackground(new Color(240, 240, 245));

        JButton btnEliminar = new JButton("Eliminar Seleccionado");
        btnEliminar.setBackground(new Color(244, 67, 54));
        btnEliminar.setForeground(Color.WHITE);
        btnEliminar.setFont(new Font("Arial", Font.BOLD, 12));
        btnEliminar.setFocusPainted(false);
        
        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarContacto(tabla);
            }
        });

        JButton btnModificar = new JButton("Modificar Telefono");
        btnModificar.setBackground(new Color(33, 150, 243));
        btnModificar.setForeground(Color.WHITE);
        btnModificar.setFont(new Font("Arial", Font.BOLD, 12));
        btnModificar.setFocusPainted(false);
        
        btnModificar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                modificarTelefono(tabla);
            }
        });

        JButton btnEspacios = new JButton("Ver Espacios");
        btnEspacios.setBackground(new Color(255, 152, 0));
        btnEspacios.setForeground(Color.WHITE);
        btnEspacios.setFont(new Font("Arial", Font.BOLD, 12));
        btnEspacios.setFocusPainted(false);

        btnEspacios.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int libres = agenda.espacioLibres();
                if (agenda.agendaLlena()) {
                    JOptionPane.showMessageDialog(VentanaPrincipal.this, "La agenda esta LLENA.", "Info", JOptionPane.WARNING_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(VentanaPrincipal.this, "Quedan " + libres + " espacios libres.", "Info", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

        panelBotones.add(btnEliminar);
        panelBotones.add(btnModificar);
        panelBotones.add(btnEspacios);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);
        add(panelPrincipal);
        
        precargarContactos();
    }

    private void agregarContacto() {
        try {
            Contacto c = new Contacto(txtNombre.getText(), txtApellido.getText(), txtTelefono.getText());
            agenda.añadirContacto(c);
            actualizarTabla();
            txtNombre.setText("");
            txtApellido.setText("");
            txtTelefono.setText("");
            JOptionPane.showMessageDialog(this, "Contacto agregado con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalArgumentException | IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarContacto(JTable tabla) {
        int filaSeleccionada = tabla.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un contacto de la tabla para eliminar.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String nombre = modeloTabla.getValueAt(filaSeleccionada, 1).toString();
        String apellido = modeloTabla.getValueAt(filaSeleccionada, 2).toString();
        
        try {
            Contacto c = new Contacto(nombre, apellido, "12345678");
            if (agenda.eliminarContacto(c)) {
                actualizarTabla();
                JOptionPane.showMessageDialog(this, "Contacto eliminado.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "No se pudo eliminar el contacto.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void modificarTelefono(JTable tabla) {
        int filaSeleccionada = tabla.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un contacto de la tabla para modificar su teléfono.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String nombre = modeloTabla.getValueAt(filaSeleccionada, 1).toString();
        String apellido = modeloTabla.getValueAt(filaSeleccionada, 2).toString();
        String telefonoActual = modeloTabla.getValueAt(filaSeleccionada, 3).toString();

        String nuevoTel = JOptionPane.showInputDialog(this, "Ingrese el nuevo teléfono para " + nombre + " " + apellido + ":", telefonoActual);
        
        if (nuevoTel != null && !nuevoTel.trim().isEmpty()) {
            try {
                agenda.modificarTelefono(nombre, apellido, nuevoTel);
                actualizarTabla();
                JOptionPane.showMessageDialog(this, "Teléfono modificado.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void actualizarTabla() {
        modeloTabla.setRowCount(0);

        Contacto[] lista = agenda.getContactos();
        int i = 1;
        for (Contacto c : lista) {
            Object[] fila = {i++, c.getNombre(), c.getApellido(), c.getTelefono()};
            modeloTabla.addRow(fila);
        }
    }

    private void precargarContactos() {
        try {
            agenda.añadirContacto(new Contacto("Juan", "Pérez", "300 1234567"));
            agenda.añadirContacto(new Contacto("María", "Gómez", "300 2345678"));
            agenda.añadirContacto(new Contacto("Carlos", "Rodríguez", "300 3456789"));
            agenda.añadirContacto(new Contacto("Ana", "Martínez", "300 4567890"));
            agenda.añadirContacto(new Contacto("Luis", "Hernández", "300 5678901"));
            agenda.añadirContacto(new Contacto("Laura", "Díaz", "300 6789012"));
            agenda.añadirContacto(new Contacto("Diego", "Torres", "300 7890123"));
            agenda.añadirContacto(new Contacto("Sofía", "Flores", "300 8901234"));
            agenda.añadirContacto(new Contacto("Javier", "Ruiz", "300 9012345"));
        } catch (Exception e) {
        }
        actualizarTabla();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal();
            ventana.setVisible(true);
        });
    }
}
