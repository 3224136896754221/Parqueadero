package ui;

import model.Vehiculo;
import service.SistemaParqueadero;

import javax.swing.*;
import java.awt.*;

/**
 * Ventana para buscar un vehículo por placa.
 * Tomada de parqueadero_ejemplo e integrada al sistema principal.
 */
public class BuscarVehiculo extends JDialog {

    private JTextField placaField;
    private JTextArea  areaResultado;
    private final SistemaParqueadero sistema = SistemaParqueadero.getInstance();

    public BuscarVehiculo(JFrame parent) {
        super(parent, "Buscar Vehículo", true);
        setSize(420, 300);
        setLocationRelativeTo(parent);
        setResizable(false);
        buildUI();
    }

    private void buildUI() {
        setLayout(new BorderLayout(8, 8));

        // Panel superior: campo + botón
        JPanel top = new JPanel(new GridLayout(2, 2, 8, 6));
        top.setBorder(BorderFactory.createEmptyBorder(12, 15, 6, 15));

        top.add(new JLabel("Placa:"));
        placaField = new JTextField();
        top.add(placaField);

        JButton btnBuscar = new JButton("Buscar");
        top.add(new JLabel());
        top.add(btnBuscar);

        add(top, BorderLayout.NORTH);

        // Área de resultado
        areaResultado = new JTextArea();
        areaResultado.setEditable(false);
        areaResultado.setFont(new Font("Monospaced", Font.PLAIN, 13));
        areaResultado.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        add(new JScrollPane(areaResultado), BorderLayout.CENTER);

        btnBuscar.addActionListener(e -> buscar());
        placaField.addActionListener(e -> buscar());
    }

    private void buscar() {
        String placa = placaField.getText().trim();
        if (placa.isEmpty()) {
            areaResultado.setText("Ingrese una placa para buscar.");
            return;
        }

        Vehiculo v = sistema.buscarVehiculo(placa);

        if (v != null) {
            String estado = v.isActivo() ? "DENTRO del parqueadero" : "YA SALIÓ";
            String espacio = v.getEspacio() != null ? v.getEspacio().getNumero() : "-";
            areaResultado.setText(
                    "Placa:          " + v.getPlaca() + "\n" +
                    "Tipo:           " + v.getTipo() + "\n" +
                    "Espacio:        " + espacio + "\n" +
                    "Ingresó:        " + v.getHoraIngresoFormateada() + "\n" +
                    "Salida:         " + v.getHoraSalidaFormateada() + "\n" +
                    "Registrado por: " + v.getUsuarioRegistro() + "\n" +
                    "Estado:         " + estado
            );
        } else {
            areaResultado.setText("Vehículo no encontrado: " + placa.toUpperCase());
        }
    }
}
