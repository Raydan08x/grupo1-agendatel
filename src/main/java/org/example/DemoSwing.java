package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DemoSwing extends JFrame {

    private JTextField txtNombre;
    private JLabel lblResultado;

    public DemoSwing() {
        setTitle("Demo Swing");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JLabel lblInstruccion = new JLabel("Escribe tu nombre:");
        panel.add(lblInstruccion);
        txtNombre = new JTextField();
        panel.add(txtNombre);
        JButton btnSaludar = new JButton("Saludar");
        panel.add(btnSaludar);
        lblResultado = new JLabel("", SwingConstants.CENTER);
        lblResultado.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(lblResultado);
        btnSaludar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombre = txtNombre.getText().trim();
                if (nombre.isEmpty()) {
                    lblResultado.setText("⚠ Escribe un nombre primero");
                    lblResultado.setForeground(Color.RED);
                } else {
                    lblResultado.setText("¡Hola, " + nombre + "! 👋");
                    lblResultado.setForeground(new Color(0, 128, 0));
                }
            }
        });
        add(panel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                DemoSwing ventana = new DemoSwing();
                ventana.setVisible(true);
            }
        });
    }
}
