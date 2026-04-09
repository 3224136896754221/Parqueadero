package ui;

import model.Espacio;
import model.Recibo;
import model.Usuario;
import model.Vehiculo;
import service.SistemaParqueadero;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class Dashboard extends JFrame {

    private final Usuario            usuario;
    private final Login              loginWindow;
    private final SistemaParqueadero sistema = SistemaParqueadero.getInstance();

    private JLabel            resumenLabel;
    private JTable            tablaVehiculos;
    private DefaultTableModel modeloTabla;

    public Dashboard(Usuario usuario, Login loginWindow) {
        this.usuario     = usuario;
        this.loginWindow = loginWindow;

        setTitle("Parqueadero - " + usuario.getRol() + " [" + usuario.getUsername() + "]");
        setSize(860, 540);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        buildUI();
        actualizarVista();
    }

    private void buildUI() {
        setLayout(new BorderLayout(10, 10));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 5, 15));

        JLabel welcomeLabel = new JLabel(
                "Bienvenido, " + usuario.getUsername() + "  |  Rol: " + usuario.getRol());
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 14));

        JButton logoutButton = new JButton("Cerrar Sesión");
        logoutButton.addActionListener(e -> cerrarSesion());

        topPanel.add(welcomeLabel, BorderLayout.WEST);
        topPanel.add(logoutButton, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        String[] columnas = {"Placa", "Tipo", "Espacio", "Hora Ingreso", "Registrado por"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tablaVehiculos = new JTable(modeloTabla);
        tablaVehiculos.setRowHeight(22);
        JScrollPane scroll = new JScrollPane(tablaVehiculos);
        scroll.setBorder(BorderFactory.createTitledBorder("Vehículos dentro del parqueadero"));
        add(scroll, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout(10, 5));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(5, 15, 10, 15));

        resumenLabel = new JLabel();
        resumenLabel.setFont(new Font("Monospaced", Font.PLAIN, 12));
        bottomPanel.add(resumenLabel, BorderLayout.NORTH);

        JPanel botonesPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));

        // Botones siempre visibles
        JButton btnIngreso    = new JButton("Registrar Ingreso");
        JButton btnSalida     = new JButton("Registrar Salida");
        JButton btnBuscar     = new JButton("Buscar Vehículo");
        JButton btnEspacios   = new JButton("Ver Espacios");
        JButton btnActualizar = new JButton("Actualizar");

        btnIngreso.addActionListener(e    -> abrirVentanaIngreso());
        btnSalida.addActionListener(e     -> registrarSalida());
        btnBuscar.addActionListener(e     -> abrirBuscarVehiculo());
        btnEspacios.addActionListener(e   -> verEspacios());
        btnActualizar.addActionListener(e -> actualizarVista());

        botonesPanel.add(btnIngreso);
        botonesPanel.add(btnSalida);
        botonesPanel.add(btnBuscar);
        botonesPanel.add(btnEspacios);
        botonesPanel.add(btnActualizar);

        // Botones solo para Administradores
        if ("Administrador".equals(usuario.getRol())) {
            JButton btnConfig   = new JButton("Configuración");
            JButton btnUsuarios = new JButton("Gestionar Usuarios");

            btnConfig.addActionListener(e   -> new ConfiguracionPanel(this).setVisible(true));
            btnUsuarios.addActionListener(e -> new GestionUsuarios(this).setVisible(true));

            botonesPanel.add(btnConfig);
            botonesPanel.add(btnUsuarios);
        }

        bottomPanel.add(botonesPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void abrirVentanaIngreso() {
        new IngresoVehiculo(usuario.getUsername(), this).setVisible(true);
    }

    private void abrirBuscarVehiculo() {
        new BuscarVehiculo(this).setVisible(true);
    }

    private void registrarSalida() {
        String placa = JOptionPane.showInputDialog(this,
                "Ingrese la placa del vehículo que sale:",
                "Registrar Salida", JOptionPane.QUESTION_MESSAGE);
        if (placa == null || placa.trim().isEmpty()) return;

        Recibo recibo = sistema.registrarSalida(placa.trim(), usuario.getUsername());

        if (recibo != null) {
            // Mostrar ticket con cobro (integración Proyecto 1)
            JTextArea area = new JTextArea(recibo.toString());
            area.setEditable(false);
            area.setFont(new Font("Monospaced", Font.PLAIN, 13));
            JOptionPane.showMessageDialog(this, new JScrollPane(area),
                    "TICKET DE SALIDA", JOptionPane.INFORMATION_MESSAGE);
            actualizarVista();
        } else {
            JOptionPane.showMessageDialog(this,
                    "ERROR: Vehículo " + placa.toUpperCase() + " no encontrado o ya salió.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void verEspacios() {
        List<Espacio> espacios = sistema.getEspacios();
        StringBuilder sb = new StringBuilder("Estado de espacios:\n\n");
        for (Espacio e : espacios) {
            sb.append(String.format("  %-4s (Zona %s) → %s\n",
                    e.getNumero(), e.getZona(),
                    e.isOcupado()
                        ? "OCUPADO [" + e.getVehiculo().getPlaca() + "]"
                        : "LIBRE"));
        }
        JTextArea area = new JTextArea(sb.toString());
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JOptionPane.showMessageDialog(this, new JScrollPane(area),
                "Espacios del Parqueadero", JOptionPane.PLAIN_MESSAGE);
    }

    private void cerrarSesion() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "¿Desea cerrar sesión?", "Cerrar Sesión", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;
        modeloTabla.setRowCount(0);
        loginWindow.setVisible(true);
        dispose();
    }

    public void actualizarVista() {
        modeloTabla.setRowCount(0);
        for (Vehiculo v : sistema.getVehiculosActivos()) {
            modeloTabla.addRow(new Object[]{
                    v.getPlaca(),
                    v.getTipo(),
                    v.getEspacio() != null ? v.getEspacio().getNumero() : "-",
                    v.getHoraIngresoFormateada(),
                    v.getUsuarioRegistro()
            });
        }
        resumenLabel.setText("Ocupación → " + sistema.getResumenOcupacion()
                + "   |   Espacios libres: " + sistema.getEspaciosDisponibles().size());
    }
}
