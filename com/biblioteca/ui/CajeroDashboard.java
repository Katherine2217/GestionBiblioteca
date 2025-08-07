package com.biblioteca.ui;

import javax.swing.*;

public class CajeroDashboard extends JFrame{
    private JPanel panelCajero;
    private JButton btnPrestamo;
    private JButton btnDevolucion;
    private JButton btnMiembros;
    private JButton btnRecibo;
    private JButton btnCerrarSesion;
    private JLabel cajero;

    public CajeroDashboard() {
        setTitle("Panel Cajero");
        setContentPane(panelCajero);
        setSize(400, 300);
        setLocationRelativeTo(null);
        setVisible(true);

        btnPrestamo.addActionListener(e -> new Prestamo());
        btnDevolucion.addActionListener(e -> new Devolucion());
        btnMiembros.addActionListener(e -> new Miembros());
        btnRecibo.addActionListener(e -> JOptionPane.showMessageDialog(this, "Generando Recibo..."));
        btnCerrarSesion.addActionListener(e -> {
            dispose();
            new Login();
        });
    }
}

