package org.example;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaPrincipal extends JFrame {

    // Paleta pixel art
    private static final Color FONDO_OSCURO = new Color(45, 43, 58);
    private static final Color PANEL_MORADO = new Color(122, 78, 110);
    private static final Color ACENTO_SALMON = new Color(212, 154, 138);
    private static final Color TEXTO_CLARO = new Color(224, 216, 200);
    private static final Color TEXTO_OSCURO = new Color(45, 43, 58);
    private static final Color EXITO = new Color(138, 180, 148);
    private static final Color ERROR = new Color(196, 106, 106);
    private static final Color ADVERTENCIA = new Color(218, 184, 122);

    private static final Font FUENTE_PIXEL = new Font("Monospaced", Font.BOLD, 14);
    private static final Font FUENTE_TITULO = new Font("Monospaced", Font.BOLD, 28);

    private Agenda agenda;
    private DefaultTableModel modeloTabla;
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtTelefono;
    private JTable tabla;

    public VentanaPrincipal() {
        agenda = new Agenda();

        setTitle("Agenda Telefonica");
        setSize(760, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(FONDO_OSCURO);

        JPanel panelPrincipal = new JPanel(new BorderLayout(12, 12));
        panelPrincipal.setBorder(new EmptyBorder(16, 16, 16, 16));
        panelPrincipal.setBackground(FONDO_OSCURO);

        JLabel titulo = new JLabel("AGENDA TELEFONICA", SwingConstants.CENTER);
        titulo.setFont(FUENTE_TITULO);
        titulo.setForeground(TEXTO_CLARO);
        titulo.setBorder(new EmptyBorder(0, 0, 12, 0));
        panelPrincipal.add(titulo, BorderLayout.NORTH);

        JPanel panelFormulario = new JPanel(new GridLayout(8, 1, 6, 10));
        panelFormulario.setBackground(PANEL_MORADO);
        panelFormulario.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(TEXTO_CLARO, 3),
                new EmptyBorder(16, 16, 16, 16)
        ));
        panelFormulario.setPreferredSize(new Dimension(260, 0));

        JLabel lblNombre = crearEtiqueta("Nombre:");
        txtNombre = crearCampoTexto();

        JLabel lblApellido = crearEtiqueta("Apellido:");
        txtApellido = crearCampoTexto();

        JLabel lblTelefono = crearEtiqueta("Telefono:");
        txtTelefono = crearCampoTexto();

        JButton btnAgregar = crearBoton("Agregar", ACENTO_SALMON);
        btnAgregar.addActionListener(new AgregarListener());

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
        tabla = new JTable(modeloTabla);
        tabla.setRowHeight(28);
        tabla.setFont(FUENTE_PIXEL);
        tabla.setBackground(FONDO_OSCURO);
        tabla.setForeground(TEXTO_CLARO);
        tabla.setGridColor(PANEL_MORADO);
        tabla.setSelectionBackground(ACENTO_SALMON);
        tabla.setSelectionForeground(TEXTO_OSCURO);
        tabla.setBorder(new LineBorder(TEXTO_CLARO, 3));

        DefaultTableCellRenderer centrado = new DefaultTableCellRenderer();
        centrado.setHorizontalAlignment(SwingConstants.CENTER);
        centrado.setBackground(FONDO_OSCURO);
        centrado.setForeground(TEXTO_CLARO);
        for (int i = 0; i < tabla.getColumnCount(); i++) {
            tabla.getColumnModel().getColumn(i).setCellRenderer(centrado);
        }

        tabla.getTableHeader().setFont(FUENTE_PIXEL);
        tabla.getTableHeader().setBackground(PANEL_MORADO);
        tabla.getTableHeader().setForeground(TEXTO_CLARO);
        tabla.getTableHeader().setBorder(new LineBorder(TEXTO_CLARO, 3));

        JScrollPane scrollTabla = new JScrollPane(tabla);
        scrollTabla.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(TEXTO_CLARO, 3),
                new EmptyBorder(8, 8, 8, 8)
        ));
        scrollTabla.setBackground(FONDO_OSCURO);
        scrollTabla.getViewport().setBackground(FONDO_OSCURO);
        panelPrincipal.add(scrollTabla, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        panelBotones.setBackground(FONDO_OSCURO);

        JButton btnEliminar = crearBoton("Eliminar", ERROR);
        btnEliminar.addActionListener(new EliminarListener());

        JButton btnModificar = crearBoton("Modificar", ACENTO_SALMON);
        btnModificar.addActionListener(new ModificarListener());

        JButton btnEspacios = crearBoton("Espacios", ADVERTENCIA);
        btnEspacios.setForeground(TEXTO_OSCURO);
        btnEspacios.addActionListener(new EspaciosListener());

        panelBotones.add(btnEliminar);
        panelBotones.add(btnModificar);
        panelBotones.add(btnEspacios);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);
        add(panelPrincipal);

        precargarContactos();
    }

    private JLabel crearEtiqueta(String texto) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(FUENTE_PIXEL);
        etiqueta.setForeground(TEXTO_CLARO);
        return etiqueta;
    }

    private JTextField crearCampoTexto() {
        JTextField campo = new JTextField();
        campo.setFont(FUENTE_PIXEL);
        campo.setBackground(TEXTO_CLARO);
        campo.setForeground(TEXTO_OSCURO);
        campo.setCaretColor(TEXTO_OSCURO);
        campo.setBorder(new LineBorder(FONDO_OSCURO, 3));
        return campo;
    }

    private JButton crearBoton(String texto, Color colorFondo) {
        JButton boton = new JButton(texto);
        boton.setBackground(colorFondo);
        boton.setForeground(TEXTO_CLARO);
        boton.setFont(FUENTE_PIXEL);
        boton.setFocusPainted(false);
        boton.setBorder(new LineBorder(TEXTO_CLARO, 3));
        boton.setPreferredSize(new Dimension(110, 36));
        return boton;
    }

    private void mostrarModal(String titulo, String mensaje, Color colorFondo) {
        JDialog modal = new JDialog(this, titulo, true);
        modal.setSize(420, 190);
        modal.setLocationRelativeTo(this);
        modal.setResizable(false);
        modal.getContentPane().setBackground(FONDO_OSCURO);

        JPanel panel = new JPanel(new BorderLayout(12, 12));
        panel.setBorder(new EmptyBorder(16, 16, 16, 16));
        panel.setBackground(FONDO_OSCURO);

        JLabel lblMensaje = new JLabel("<html><center>" + mensaje + "</center></html>", SwingConstants.CENTER);
        lblMensaje.setFont(FUENTE_PIXEL);
        lblMensaje.setForeground(TEXTO_CLARO);
        panel.add(lblMensaje, BorderLayout.CENTER);

        JButton btnAceptar = crearBoton("OK", colorFondo);
        btnAceptar.setPreferredSize(new Dimension(80, 36));
        btnAceptar.addActionListener(e -> modal.dispose());

        JPanel panelBoton = new JPanel();
        panelBoton.setBackground(FONDO_OSCURO);
        panelBoton.add(btnAceptar);
        panel.add(panelBoton, BorderLayout.SOUTH);

        modal.add(panel);
        modal.setVisible(true);
    }

    private void agregarContacto() {
        try {
            Contacto c = new Contacto(txtNombre.getText(), txtApellido.getText(), txtTelefono.getText());
            agenda.añadirContacto(c);
            actualizarTabla();
            txtNombre.setText("");
            txtApellido.setText("");
            txtTelefono.setText("");
            mostrarModal("Agregar contacto", "Contacto agregado con exito.", EXITO);
        } catch (IllegalArgumentException | IllegalStateException ex) {
            mostrarModal("Agregar contacto", ex.getMessage(), ERROR);
        }
    }

    private void eliminarContacto() {
        int filaSeleccionada = tabla.getSelectedRow();
        if (filaSeleccionada == -1) {
            mostrarModal("Eliminar contacto", "Debe seleccionar un contacto de la tabla para eliminar.", ERROR);
            return;
        }

        String nombre = modeloTabla.getValueAt(filaSeleccionada, 1).toString();
        String apellido = modeloTabla.getValueAt(filaSeleccionada, 2).toString();

        try {
            Contacto c = new Contacto(nombre, apellido, "12345678");
            if (agenda.eliminarContacto(c)) {
                actualizarTabla();
                mostrarModal("Eliminar contacto", "Contacto eliminado.", EXITO);
            }
        } catch (Exception ex) {
            mostrarModal("Eliminar contacto", "No se pudo eliminar el contacto.", ERROR);
        }
    }

    private void modificarTelefono() {
        int filaSeleccionada = tabla.getSelectedRow();
        if (filaSeleccionada == -1) {
            mostrarModal("Modificar telefono", "Debe seleccionar un contacto de la tabla para modificar su telefono.", ERROR);
            return;
        }

        String nombre = modeloTabla.getValueAt(filaSeleccionada, 1).toString();
        String apellido = modeloTabla.getValueAt(filaSeleccionada, 2).toString();
        String telefonoActual = modeloTabla.getValueAt(filaSeleccionada, 3).toString();

        String nuevoTel = JOptionPane.showInputDialog(this, "Ingrese el nuevo telefono para " + nombre + " " + apellido + ":", telefonoActual);

        if (nuevoTel != null && !nuevoTel.trim().isEmpty()) {
            try {
                agenda.modificarTelefono(nombre, apellido, nuevoTel);
                actualizarTabla();
                mostrarModal("Modificar telefono", "Telefono modificado.", EXITO);
            } catch (Exception ex) {
                mostrarModal("Modificar telefono", ex.getMessage(), ERROR);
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
            agenda.añadirContacto(new Contacto("Juan", "Perez", "300 1234567"));
            agenda.añadirContacto(new Contacto("Maria", "Gomez", "300 2345678"));
            agenda.añadirContacto(new Contacto("Carlos", "Rodriguez", "300 3456789"));
            agenda.añadirContacto(new Contacto("Ana", "Martinez", "300 4567890"));
            agenda.añadirContacto(new Contacto("Luis", "Hernandez", "300 5678901"));
            agenda.añadirContacto(new Contacto("Laura", "Diaz", "300 6789012"));
            agenda.añadirContacto(new Contacto("Diego", "Torres", "300 7890123"));
            agenda.añadirContacto(new Contacto("Sofia", "Flores", "300 8901234"));
            agenda.añadirContacto(new Contacto("Javier", "Ruiz", "300 9012345"));
        } catch (Exception e) {
        }
        actualizarTabla();
    }

    private class AgregarListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            agregarContacto();
        }
    }

    private class EliminarListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            eliminarContacto();
        }
    }

    private class ModificarListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            modificarTelefono();
        }
    }

    private class EspaciosListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int libres = agenda.espacioLibres();
            if (agenda.agendaLlena()) {
                mostrarModal("Espacios disponibles", "La agenda esta LLENA.", ADVERTENCIA);
            } else {
                mostrarModal("Espacios disponibles", "Quedan " + libres + " espacios libres.", EXITO);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal();
            ventana.setVisible(true);
        });
    }
}
