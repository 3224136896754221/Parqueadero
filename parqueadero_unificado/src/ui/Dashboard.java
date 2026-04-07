package ui;

import model.Espacio;
import model.TipoVehiculo;
import model.Usuario;
import model.Vehiculo;
import service.SistemaParqueadero;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Pantalla principal tras el login.
 * Muestra estado del parqueadero y permite registrar ingresos/salidas.
 * Al cerrar sesión, regresa a la ventana Login.
 *
 * Integra:
 *  - Dashboard de "cierre de sesion" (botón logout, bienvenida con rol)
 *  - Dashboard de "registro vehiculo" (formulario de ingreso)
 *  - Espacios de ParqueaderoA
 *  - Cupos de ParqueaderoV
 */
public class Dashboard extends JFrame {

    private final Usuario              usuario;
    private final Login                loginWindow;
    private final SistemaParqueadero   sistema = SistemaParqueadero.getInstance();

    // ── Componentes ───────────────────────────────────────────────────────────
    private JLabel        resumenLabel;
    private JTable        tablaVehiculos;
    private DefaultTableModel modeloTabla;

    public Dashboard(Usuario usuario, Login loginWindow) {
        this.usuario     = usuario;
        this.loginWindow = loginWindow;

        setTitle("Parqueadero - " + usuario.getRol() + " [" + usuario.getUsername() + "]");
        setSize(750, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        buildUI();
        actualizarVista();
    }

    // ── Construcción de la UI ─────────────────────────────────────────────────

    private void buildUI() {
        setLayout(new BorderLayout(10, 10));

        // ── Panel superior: bienvenida + cerrar sesión ──────────────────────
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 5, 15));

        JLabel welcomeLabel = new JLabel("Bienvenido, " + usuario.getUsername()
                + "  |  Rol: " + usuario.getRol());
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 14));

        JButton logoutButton = new JButton("Cerrar Sesión");
        logoutButton.addActionListener(e -> cerrarSesion());

        topPanel.add(welcomeLabel, BorderLayout.WEST);
        topPanel.add(logoutButton, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        // ── Panel central: tabla de vehículos activos ─────────────────────
        String[] columnas = {"Placa", "Tipo", "Hora Ingreso", "Registrado por"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tablaVehiculos = new JTable(modeloTabla);
        tablaVehiculos.setRowHeight(22);
        JScrollPane scroll = new JScrollPane(tablaVehiculos);
        scroll.setBorder(BorderFactory.createTitledBorder("Vehículos dentro del parqueadero"));
        add(scroll, BorderLayout.CENTER);

        // ── Panel inferior: resumen + botones ─────────────────────────────
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 5));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(5, 15, 10, 15));

        resumenLabel = new JLabel();
        resumenLabel.setFont(new Font("Monospaced", Font.PLAIN, 12));
        bottomPanel.add(resumenLabel, BorderLayout.NORTH);

        JPanel botonesPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));

        JButton btnIngreso = new JButton("Registrar Ingreso");
        JButton btnSalida  = new JButton("Registrar Salida");
        JButton btnEspacios = new JButton("Ver Espacios");
        JButton btnActualizar = new JButton("Actualizar");

        btnIngreso.addActionListener(e -> abrirVentanaIngreso());
        btnSalida.addActionListener(e  -> registrarSalida());
        btnEspacios.addActionListener(e -> verEspacios());
        btnActualizar.addActionListener(e -> actualizarVista());

        botonesPanel.add(btnIngreso);
        botonesPanel.add(btnSalida);
        botonesPanel.add(btnEspacios);
        botonesPanel.add(btnActualizar);

        bottomPanel.add(botonesPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    // ── Acciones ──────────────────────────────────────────────────────────────

    /** Abre la ventana de ingreso de vehículo. */
    private void abrirVentanaIngreso() {
        IngresoVehiculo ventana = new IngresoVehiculo(usuario.getUsername(), this);
        ventana.setVisible(true);
    }

    /** Solicita la placa y registra la salida. */
    private void registrarSalida() {
        String placa = JOptionPane.showInputDialog(this,
                "Ingrese la placa del vehículo que sale:",
                "Registrar Salida", JOptionPane.QUESTION_MESSAGE);

        if (placa == null || placa.trim().isEmpty()) return;

        String resultado = sistema.registrarSalida(placa.trim());
        JOptionPane.showMessageDialog(this, resultado,
                resultado.startsWith("ERROR") ? "Error" : "Salida Registrada",
                resultado.startsWith("ERROR") ? JOptionPane.ERROR_MESSAGE
                                              : JOptionPane.INFORMATION_MESSAGE);
        actualizarVista();
    }

    /** Muestra los espacios del parqueadero en un diálogo. */
    private void verEspacios() {
        List<Espacio> espacios = sistema.getEspacios();
        StringBuilder sb = new StringBuilder("Estado de espacios:\n\n");
        for (Espacio e : espacios) {
            sb.append("  ").append(e).append("\n");
        }
        JTextArea area = new JTextArea(sb.toString());
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JOptionPane.showMessageDialog(this, new JScrollPane(area),
                "Espacios del Parqueadero", JOptionPane.PLAIN_MESSAGE);
    }

    /** Cierra sesión: limpia datos sensibles y regresa al Login. */
    private void cerrarSesion() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "¿Desea cerrar sesión?", "Cerrar Sesión",
                JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        // Limpiar tabla (datos sensibles)
        modeloTabla.setRowCount(0);

        loginWindow.setVisible(true);
        dispose();
    }

    // ── Actualización de vista ────────────────────────────────────────────────

    /** Recarga la tabla y el resumen desde el sistema. */
    public void actualizarVista() {
        // Tabla
        modeloTabla.setRowCount(0);
        for (Vehiculo v : sistema.getVehiculosActivos()) {
            modeloTabla.addRow(new Object[]{
                    v.getPlaca(),
                    v.getTipo(),
                    v.getHoraIngresoFormateada(),
                    v.getUsuarioRegistro()
            });
        }
        // Resumen de cupos
        resumenLabel.setText("Ocupación → " + sistema.getResumenOcupacion());
    }
}
