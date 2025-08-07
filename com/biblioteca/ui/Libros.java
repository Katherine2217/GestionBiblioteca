package com.biblioteca.ui;

import javax.swing.*;

public class Libros extends JFrame{
    private JPanel panel1;
    private JTextField txtTitulo;
    private JTextField txtAutor;
    private JTextField txtISBN;
    private JTextField txtAnio;
    private JTextField txtCategoria;
    private JButton btnNuevo;
    private JButton btnGuardar;
    private JButton btnEditar;
    private JButton btnEliminar;
    private JTable tablaLibros;
    private JLabel titulo;
    private JLabel autor;
    private JLabel isbn;
    private JLabel categoria;
    private JLabel anio;

    public Libros() {
        setTitle("Gestión de Libros");
        setContentPane(panel1);
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setVisible(true);

        btnNuevo.addActionListener(e -> limpiarCampos());
        btnGuardar.addActionListener(e -> guardarLibro());
        btnEditar.addActionListener(e -> editarLibro());
        btnEliminar.addActionListener(e -> eliminarLibro());
    }
    private void limpiarCampos() {
        txtTitulo.setText("");
        txtAutor.setText("");
        txtISBN.setText("");
        txtAnio.setText("");
        txtCategoria.setText("");
    }
    private void guardarLibro() {
        JOptionPane.showMessageDialog(this, "Libro guardado");
    }

    private void editarLibro() {
        JOptionPane.showMessageDialog(this, "Editar libro seleccionado");
    }

    private void eliminarLibro() {
        JOptionPane.showMessageDialog(this, "Eliminar libro seleccionado");
    }
}
