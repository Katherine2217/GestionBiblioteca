package com.biblioteca.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;

public class Reportes extends JFrame{
    private JPanel panelReportes;
    private JComboBox cmbTipoReporte;
    private JButton btnGenerar;
    private JTable tablaReporte;

    private DefaultTableModel modelo;

    public Reportes() {
        setTitle("Reportes del Sistema");
        setContentPane(panelReportes);
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setVisible(true);

        cmbTipoReporte.addItem("Préstamos activos");
        cmbTipoReporte.addItem("Libros más prestados");
        cmbTipoReporte.addItem("Multas cobradas");
        cmbTipoReporte.addItem("Devoluciones recientes");
        cmbTipoReporte.addItem("Usuarios registrados");

        btnGenerar.addActionListener(e -> generarReporte());
    }

    private void generarReporte() {
        String tipo = (String) cmbTipoReporte.getSelectedItem();

        modelo = new DefaultTableModel();

        switch (tipo) {
            case "Préstamos activos":
                modelo.addColumn("ID Préstamo");
                modelo.addColumn("Usuario");
                modelo.addColumn("Libro");
                modelo.addColumn("Fecha Préstamo");

                modelo.addRow(new Object[]{"1", "Juan", "El Quijote", "2025-08-01"});
                modelo.addRow(new Object[]{"2", "Ana", "1984", "2025-08-03"});
                break;

            case "Libros más prestados":
                modelo.addColumn("Libro");
                modelo.addColumn("Cantidad de Préstamos");

                modelo.addRow(new Object[]{"El Quijote", 15});
                modelo.addRow(new Object[]{"1984", 12});
                break;

            case "Multas cobradas":
                modelo.addColumn("ID Usuario");
                modelo.addColumn("Nombre");
                modelo.addColumn("Monto Multa");
                modelo.addColumn("Fecha Pago");

                modelo.addRow(new Object[]{"U001", "Pedro", "$2.50", "2025-07-29"});
                break;

            case "Devoluciones recientes":
                modelo.addColumn("ID Devolución");
                modelo.addColumn("Libro");
                modelo.addColumn("Fecha Devolución");

                modelo.addRow(new Object[]{"D001", "1984", "2025-08-05"});
                break;

            case "Usuarios registrados":
                modelo.addColumn("ID Usuario");
                modelo.addColumn("Nombre");
                modelo.addColumn("Rol");

                modelo.addRow(new Object[]{"U001", "Pedro", "Cajero"});
                modelo.addRow(new Object[]{"U002", "María", "Administrador"});
                break;

            default:
                JOptionPane.showMessageDialog(this, "Seleccione un reporte válido.");
        }

        tablaReporte.setModel(modelo);
    }

    public static void main(String[] args) {
        new Reportes();
    }
}

