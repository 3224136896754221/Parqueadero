package ui;

import service.AuthService;
import model.Usuario;

import javax.swing.*;
import java.awt.*;

public class Login extends JFrame {

    private JTextField     userField;
    private JPasswordField passField;

    private final AuthService authService = new AuthService();

    public Login() {
        setTitle("Sistema Parqueadero - Iniciar Sesión");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridLayout(3, 2, 12, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(25, 35, 20, 35));

        userField = new JTextField();
        passField = new JPasswordField();
        JButton loginButton = new JButton("Iniciar Sesión");

        panel.add(new JLabel("Usuario:"));      panel.add(userField);
        panel.add(new JLabel("Contraseña:"));   panel.add(passField);
        panel.add(new JLabel());                panel.add(loginButton);

        add(panel);

        loginButton.addActionListener(e -> intentarLogin());
        passField.addActionListener(e   -> intentarLogin());
    }

    private void intentarLogin() {
        String usuario  = userField.getText().trim();
        String password = new String(passField.getPassword());

        userField.setText("");
        passField.setText("");

        if (usuario.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Por favor ingrese usuario y contraseña.",
                    "Campos vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Usuario u = authService.login(usuario, password);

        if (u != null) {
            Dashboard dashboard = new Dashboard(u, this);
            dashboard.setVisible(true);
            setVisible(false);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Usuario o contraseña incorrectos, o usuario inactivo.",
                    "Error de acceso", JOptionPane.ERROR_MESSAGE);
        }
    }
}
