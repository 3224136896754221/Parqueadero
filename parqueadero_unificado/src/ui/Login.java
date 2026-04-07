package ui;

import service.AuthService;
import model.Usuario;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Ventana de inicio de sesión.
 * Al autenticarse, abre el Dashboard y se cierra.
 * Al cerrar sesión desde el Dashboard, esta ventana vuelve a aparecer.
 * (unifica Login de "cierre de sesion" y "registro vehiculo")
 */
public class Login extends JFrame {

    private JTextField     userField;
    private JPasswordField passField;
    private JButton        loginButton;

    private final AuthService authService = new AuthService();

    public Login() {
        setTitle("Sistema Parqueadero - Iniciar Sesión");
        setSize(420, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // ── Panel ────────────────────────────────────────────────────────────
        JPanel panel = new JPanel(new GridLayout(3, 2, 12, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel userLabel = new JLabel("Usuario:");
        userField = new JTextField();

        JLabel passLabel = new JLabel("Contraseña:");
        passField = new JPasswordField();

        loginButton = new JButton("Iniciar Sesión");

        panel.add(userLabel);   panel.add(userField);
        panel.add(passLabel);   panel.add(passField);
        panel.add(new JLabel()); panel.add(loginButton);

        add(panel);

        // ── Evento login ──────────────────────────────────────────────────────
        loginButton.addActionListener(e -> intentarLogin());

        // También funciona presionando Enter en el campo de contraseña
        passField.addActionListener(e -> intentarLogin());
    }

    private void intentarLogin() {
        String usuario  = userField.getText().trim();
        String password = new String(passField.getPassword());

        // Limpiar campos inmediatamente (seguridad)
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
            // Abrir Dashboard pasando el usuario autenticado
            Dashboard dashboard = new Dashboard(u, this);
            dashboard.setVisible(true);
            setVisible(false); // ocultar login (no cerrar, para poder volver)
        } else {
            JOptionPane.showMessageDialog(this,
                    "Usuario o contraseña incorrectos.",
                    "Error de acceso", JOptionPane.ERROR_MESSAGE);
        }
    }
}
