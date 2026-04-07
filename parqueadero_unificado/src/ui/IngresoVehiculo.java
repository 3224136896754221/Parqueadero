package ui;

import model.TipoVehiculo;
import service.SistemaParqueadero;

import javax.swing.*;
import java.awt.*;

/**
 * Ventana modal para registrar el ingreso de un vehículo.
 * (de "parqueadero registro vehiculo" - IngresoVehiculo.java)
 * Al confirmar, notifica al Dashboard para que actualice la vista.
 */
public class IngresoVehiculo extends JDialog {

    private JTextField        placaField;
    private JComboBox<String> tipoBox;
    private JButton           registrarButton;
    private JButton           cancelarButton;

    private final String    usuarioRegistro;
    private final Dashboard dashboard;
    private final SistemaParqueadero sistema = SistemaParqueadero.getInstance();

    public IngresoVehiculo(String usuarioRegistro, Dashboard dashboard) {
        super(dashboard, "Registrar Ingreso de Vehículo", true); // modal
        this.usuarioRegistro = usuarioRegistro;
        this.dashboard       = dashboard;

        setSize(400, 220);
        setLocationRelativeTo(dashboard);
        setResizable(false);

        buildUI();
    }

    private void buildUI() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 12, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 25, 10, 25));

        JLabel placaLabel = new JLabel("Placa:");
        placaField = new JTextField();

        JLabel tipoLabel = new JLabel("Tipo de vehículo:");
        tipoBox = new JComboBox<>(new String[]{"CARRO", "MOTO", "BICICLETA"});

        registrarButton = new JButton("Registrar");
        cancelarButton  = new JButton("Cancelar");

        panel.add(placaLabel);     panel.add(placaField);
        panel.add(tipoLabel);      panel.add(tipoBox);
        panel.add(cancelarButton); panel.add(registrarButton);

        add(panel);

        registrarButton.addActionListener(e -> registrar());
        cancelarButton.addActionListener(e  -> dispose());
        placaField.addActionListener(e      -> registrar());
    }

    private void registrar() {
        String placa = placaField.getText().trim().toUpperCase();

        if (placa.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Ingrese la placa del vehículo.", "Campo vacío",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        TipoVehiculo tipo = TipoVehiculo.desde((String) tipoBox.getSelectedItem());
        String resultado  = sistema.registrarIngreso(placa, tipo, usuarioRegistro);

        JOptionPane.showMessageDialog(this, resultado,
                resultado.startsWith("ERROR") ? "Error" : "Ingreso Exitoso",
                resultado.startsWith("ERROR") ? JOptionPane.ERROR_MESSAGE
                                              : JOptionPane.INFORMATION_MESSAGE);

        if (!resultado.startsWith("ERROR")) {
            placaField.setText("");
            dashboard.actualizarVista(); // actualizar tabla en el Dashboard
            dispose();
        }
    }
}
