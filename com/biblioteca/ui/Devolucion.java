package com.biblioteca.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;

public class Devolucion extends JFrame {
    private JTextField txtIdPrestamo;
    private JTextField txtFechaDevolucion;
    private JTextField txtMulta;
    private JButton btnRegistrar;
    private JButton btnModificar;
    private JButton btnEliminar;
    private JButton btnLimpiar;
    private JTable tablaDevoluciones;
    private JPanel panelDevolucion;

    private DefaultTableModel modelo;

    public Devolucion() {
        setTitle("Gestión de Devoluciones");
        setContentPane(panelDevolucion);
        setSize(600, 400);
        setLocationRelativeTo(null);
        setVisible(true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        modelo = new DefaultTableModel();
        modelo.addColumn("ID Préstamo");
        modelo.addColumn("Fecha Devolución");
        modelo.addColumn("Multa");

        tablaDevoluciones.setModel(modelo);

        // Eventos
        btnRegistrar.addActionListener(e -> registrarDevolucion());
        btnModificar.addActionListener(e -> modificarDevolucion());
        btnEliminar.addActionListener(e -> eliminarDevolucion());
        btnLimpiar.addActionListener(e -> limpiarCampos());

        tablaDevoluciones.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int fila = tablaDevoluciones.getSelectedRow();
                if (fila != -1) {
                    txtIdPrestamo.setText(modelo.getValueAt(fila, 0).toString());
                    txtFechaDevolucion.setText(modelo.getValueAt(fila, 1).toString());
                    txtMulta.setText(modelo.getValueAt(fila, 2).toString());
                }
            }
        });
    }

    private void registrarDevolucion() {
        String idPrestamo = txtIdPrestamo.getText();
        String fechaDevolucion = txtFechaDevolucion.getText();
        String multa = txtMulta.getText();

        if (idPrestamo.isEmpty() || fechaDevolucion.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe llenar los campos requeridos.");
            return;
        }

        modelo.addRow(new Object[]{idPrestamo, fechaDevolucion, multa});
        limpiarCampos();
    }

    private void modificarDevolucion() {
        int fila = tablaDevoluciones.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una fila para modificar.");
            return;
        }

        modelo.setValueAt(txtIdPrestamo.getText(), fila, 0);
        modelo.setValueAt(txtFechaDevolucion.getText(), fila, 1);
        modelo.setValueAt(txtMulta.getText(), fila, 2);

        limpiarCampos();
    }

    private void eliminarDevolucion() {
        int fila = tablaDevoluciones.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una fila para eliminar.");
            return;
        }

        modelo.removeRow(fila);
        limpiarCampos();
    }

    private void limpiarCampos() {
        txtIdPrestamo.setText("");
        txtFechaDevolucion.setText("");
        txtMulta.setText("");
        tablaDevoluciones.clearSelection();
    }

    public static void main(String[] args) {
        new Devolucion(); // para pruebas
    }
}