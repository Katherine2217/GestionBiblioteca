package com.biblioteca.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.util.Vector;

public class Prestamo extends JFrame {
    private JPanel panelPrestamo;
    private JLabel miembro;
    private JLabel libro;
    private JLabel fechaprestamo;
    private JLabel fechadevolucion;
    private JComboBox cbmiembro;
    private JComboBox cbLibro;
    private JTextField txtFechaPrestamo;
    private JTextField txtFechaDevolucion;
    private JButton btnNuevo;
    private JButton btnGuardar;
    private JButton btnEliminar;
    private JButton btnEditar;
    private JScrollPane srollpaneprestamos;
    private JTable tablaPrestamos;

    private DefaultTableModel modelo;
    private int filaSeleccionada = -1;

    public Prestamo() {
        setTitle("Gestión de Préstamos");
        setContentPane(panelPrestamo);
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setVisible(true);


        // Inicializar combos
        cbmiembro.addItem("Juan Pérez");
        cbmiembro.addItem("Ana Gómez");
        cbmiembro.addItem("Luis Torres");

        cbLibro.addItem("El Quijote");
        cbLibro.addItem("Cien años de soledad");
        cbLibro.addItem("1984");

        // Inicializar modelo de tabla
        modelo = new DefaultTableModel();
        modelo.addColumn("Miembro");
        modelo.addColumn("Libro");
        modelo.addColumn("Fecha Préstamo");
        modelo.addColumn("Fecha Devolución");

        tablaPrestamos.setModel(modelo);

        // Botón Nuevo
        btnNuevo.addActionListener(e -> limpiarCampos());

        // Botón Guardar
        btnGuardar.addActionListener(e -> guardarPrestamo());

        // Botón Editar
        btnEditar.addActionListener(e -> editarPrestamo());

        // Botón Eliminar
        btnEliminar.addActionListener(e -> eliminarPrestamo());

        // Detectar selección de fila en tabla
        tablaPrestamos.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                filaSeleccionada = tablaPrestamos.getSelectedRow();
                if (filaSeleccionada != -1) {
                    cbmiembro.setSelectedItem(modelo.getValueAt(filaSeleccionada, 0));
                    cbLibro.setSelectedItem(modelo.getValueAt(filaSeleccionada, 1));
                    txtFechaPrestamo.setText(modelo.getValueAt(filaSeleccionada, 2).toString());
                    txtFechaDevolucion.setText(modelo.getValueAt(filaSeleccionada, 3).toString());
                }
            }
        });
    }

    private void limpiarCampos() {
        cbmiembro.setSelectedIndex(0);
        cbLibro.setSelectedIndex(0);
        txtFechaPrestamo.setText("");
        txtFechaDevolucion.setText("");
        tablaPrestamos.clearSelection();
        filaSeleccionada = -1;
    }

    private void guardarPrestamo() {
        String miembro = (String) cbmiembro.getSelectedItem();
        String libro = (String) cbLibro.getSelectedItem();
        String fechaP = txtFechaPrestamo.getText();
        String fechaD = txtFechaDevolucion.getText();

        if (miembro.isEmpty() || libro.isEmpty() || fechaP.isEmpty() || fechaD.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos.");
            return;
        }

        modelo.addRow(new Object[]{miembro, libro, fechaP, fechaD});
        limpiarCampos();
    }

    private void editarPrestamo() {
        if (filaSeleccionada != -1) {
            modelo.setValueAt(cbmiembro.getSelectedItem(), filaSeleccionada, 0);
            modelo.setValueAt(cbLibro.getSelectedItem(), filaSeleccionada, 1);
            modelo.setValueAt(txtFechaPrestamo.getText(), filaSeleccionada, 2);
            modelo.setValueAt(txtFechaDevolucion.getText(), filaSeleccionada, 3);
            limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione una fila para editar.");
        }
    }

    private void eliminarPrestamo() {
        if (filaSeleccionada != -1) {
            modelo.removeRow(filaSeleccionada);
            limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione una fila para eliminar.");
        }
    }
    private void createUIComponents() {
        // Crear manualmente el JComboBox que fue marcado como "Custom Create"
        cbmiembro = new JComboBox<>();
        cbmiembro.addItem("Seleccione un miembro");
        cbmiembro.addItem("Juan Pérez");
        cbmiembro.addItem("Ana Torres");
        cbmiembro.addItem("Carlos Vega");

        // Aquí puedes crear otros componentes si es necesario
    }

    public static void main(String[] args) {
        new Prestamo();
    }
}

