package com.biblioteca.ui;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class Login extends JFrame {
    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JLabel usuario;
    private JLabel contrasena;
    private JPanel panelMain;
    private JLabel lblError;

    public Login() {
        setTitle("Inicio de Sesión");
        setContentPane(panelMain);
        setSize(350, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);

        lblError.setText("");

        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String usuario = txtUsuario.getText();
                String contrasena = String.valueOf(txtPassword.getPassword());

                // Simular autenticación (cambiar por conexión a BD)
                if (usuario.equals("admin") && contrasena.equals("1234")) {
                    JOptionPane.showMessageDialog(null, "Inicio como ADMINISTRADOR");
                    dispose();
                    new AdminDashboard();
                } else if (usuario.equals("cajero") && contrasena.equals("1234")) {
                    JOptionPane.showMessageDialog(null, "Inicio como CAJERO");
                    dispose();
                    new CajeroDashboard();
                } else {
                    lblError.setText("Credenciales incorrectas.");
                }
            }
        });
    }

    public static void main(String[] args) {
        new Login();
    }
}
