package com.biblioteca.ui;

import javax.swing.*;

public class AdminDashboard extends JFrame{
    private JPanel panelAdmin;
    private JButton btnLibros;
    private JButton btnMiembros;
    private JButton btnUsuarios;
    private JButton btnReportes;
    private JButton btnCerrarSesion;
    private JLabel txtbienvenida;

    public AdminDashboard() {
        setTitle("Panel Administrador");
        setContentPane(panelAdmin);
        setSize(400, 300);
        setLocationRelativeTo(null);
        setVisible(true);

        btnLibros.addActionListener(e -> new Libros());
        btnMiembros.addActionListener(e -> new Miembros());
        btnUsuarios.addActionListener(e -> JOptionPane.showMessageDialog(this, "Formulario de usuarios no implementado"));
        btnReportes.addActionListener(e -> {
            dispose();
            new Login();
        });
    }
}
