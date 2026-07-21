package org.example;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    public VentanaPrincipal() {
        setTitle("Agenda Telefónica");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(new EmptyBorder(15, 15, 15, 15));
        panelPrincipal.setBackground(new Color(240, 240, 245));
        JLabel titulo = new JLabel("Agenda Telefónica", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setForeground(new Color(9, 227, 18));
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
        JTextField txtNombre = new JTextField();
        JLabel lblApellido = new JLabel("Apellido:");
        lblApellido.setFont(new Font("Arial", Font.BOLD, 13));
        JTextField txtApellido = new JTextField();
        JLabel lblTelefono = new JLabel("Teléfono:");
        lblTelefono.setFont(new Font("Arial", Font.BOLD, 13));
        JTextField txtTelefono = new JTextField();

        JButton btnAgregar = new JButton("Agregar Contacto");

        btnAgregar.setBackground(new Color(76, 175, 80));
        btnAgregar.setForeground(Color.WHITE);
        btnAgregar.setFont(new Font("Arial", Font.BOLD, 13));
        btnAgregar.setFocusPainted(false);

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
        Object[][] datosDePrueba = {
                {1, "asdfdsa", "sdada", "3101234567"},
                {2, "asdwqeq", "dsada", "3209876543"},
                {3, "dasdadsa", "adsada", "3005551234"},
                {4, "adsada", "adssada", "3005551235"},
                {5, "dskad", "waadas", "3005551124"},
                {6, "sdadawq", "erwfw", "3005514124"},
                {7, "qwertyu", "trgfres", "3105514124"},
                {8, "tgtyjju", "cxcvcx", "3125514124"},
                {9, "tytgtty", "bnmnb", "3145514124"},
                {10, "gnjgnjnj", "cvxbznc", "315514124"}
        };

        DefaultTableModel modelo = new DefaultTableModel(datosDePrueba, columnas);
        JTable tabla = new JTable(modelo);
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
        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.setBackground(new Color(244, 67, 54));
        btnEliminar.setForeground(Color.WHITE);
        btnEliminar.setFont(new Font("Arial", Font.BOLD, 12));
        btnEliminar.setFocusPainted(false);
        JButton btnModificar = new JButton("Modificar Teléfono");
        btnModificar.setBackground(new Color(33, 150, 243));
        btnModificar.setForeground(Color.WHITE);
        btnModificar.setFont(new Font("Arial", Font.BOLD, 12));
        btnModificar.setFocusPainted(false);

        JButton btnEspacios = new JButton("Espacios Libres");
        btnEspacios.setBackground(new Color(255, 152, 0));
        btnEspacios.setForeground(Color.WHITE);
        btnEspacios.setFont(new Font("Arial", Font.BOLD, 12));
        btnEspacios.setFocusPainted(false);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnModificar);
        panelBotones.add(btnEspacios);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);
        add(panelPrincipal);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal();
            ventana.setVisible(true);
        });
    }
}
