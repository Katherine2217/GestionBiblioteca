package com.biblioteca.ui;

import javax.swing.*;

public class Miembros extends JFrame{
    private JTextArea txtDireccion;
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtDni;
    private JTextField txtTelefono;
    private JButton btnNuevo;
    private JButton btnGuardar;
    private JButton btnEliminar;
    private JButton btnEditar;
    private JTable tablaMiembros;
    private JLabel nombre;
    private JLabel apellido;
    private JLabel dni;
    private JLabel telefono;
    private JLabel direccion;
    private JPanel panelMiembros;

    public Miembros() {
        setTitle("Gestión de Miembros");
        setContentPane(panelMiembros);
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setVisible(true);

        btnNuevo.addActionListener(e -> limpiarCampos());

        btnGuardar.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Miembro guardado");
        });

        btnEditar.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Editar miembro");
        });

        btnEliminar.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Eliminar miembro");
        });
    }

    private void limpiarCampos() {
        txtNombre.setText("");
        txtApellido.setText("");
        txtDni.setText("");
        txtTelefono.setText("");
        txtDireccion.setText("");

        }
}
