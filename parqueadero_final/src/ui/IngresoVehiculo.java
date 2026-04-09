package ui;

import model.Espacio;
import model.TipoVehiculo;
import service.SistemaParqueadero;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Ventana modal para registrar el ingreso de un vehículo.
 * Fusión: agrega selección explícita de espacio (parqueadero_ejemplo)
 * sobre el formulario de Parqueadero-main.
 */
public class IngresoVehiculo extends JDialog {

    private JTextField        placaField;
    private JComboBox<String> tipoBox;
    private JComboBox<Espacio> espacioBox;   // NUEVO: selector de espacio

    private final String             usuarioRegistro;
    private final Dashboard          dashboard;
    private final SistemaParqueadero sistema = SistemaParqueadero.getInstance();

    public IngresoVehiculo(String usuarioRegistro, Dashboard dashboard) {
        super(dashboard, "Registrar Ingreso de Vehículo", true);
        this.usuarioRegistro = usuarioRegistro;
        this.dashboard       = dashboard;

        setSize(430, 250);
        setLocationRelativeTo(dashboard);
        setResizable(false);

        buildUI();
    }

    private void buildUI() {
        JPanel panel = new JPanel(new GridLayout(5, 2, 12, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 25, 10, 25));

        panel.add(new JLabel("Placa:"));
        placaField = new JTextField();
        panel.add(placaField);

        panel.add(new JLabel("Tipo de vehículo:"));
        tipoBox = new JComboBox<>(new String[]{"CARRO", "MOTO", "BICICLETA"});
        panel.add(tipoBox);

        panel.add(new JLabel("Espacio disponible:"));
        espacioBox = new JComboBox<>();
        cargarEspacios();
        panel.add(espacioBox);

        JButton cancelarButton  = new JButton("Cancelar");
        JButton registrarButton = new JButton("Registrar");

        panel.add(cancelarButton);
        panel.add(registrarButton);

        add(panel);

        registrarButton.addActionListener(e -> registrar());
        cancelarButton.addActionListener(e  -> dispose());
        placaField.addActionListener(e      -> registrar());
    }

    private void cargarEspacios() {
        espacioBox.removeAllItems();
        List<Espacio> libres = sistema.getEspaciosDisponibles();
        for (Espacio e : libres) {
            espacioBox.addItem(e);
        }
        if (libres.isEmpty()) {
            espacioBox.setEnabled(false);
        }
    }

    private void registrar() {
        String placa = placaField.getText().trim().toUpperCase();

        if (placa.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Ingrese la placa del vehículo.", "Campo vacío",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Espacio espacioElegido = (Espacio) espacioBox.getSelectedItem();
        if (espacioElegido == null) {
            JOptionPane.showMessageDialog(this,
                    "No hay espacios disponibles.", "Sin espacios",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        TipoVehiculo tipo = TipoVehiculo.desde((String) tipoBox.getSelectedItem());
        String resultado  = sistema.registrarIngreso(placa, tipo, espacioElegido, usuarioRegistro);

        JOptionPane.showMessageDialog(this, resultado,
                resultado.startsWith("ERROR") ? "Error" : "Ingreso Exitoso",
                resultado.startsWith("ERROR") ? JOptionPane.ERROR_MESSAGE
                                              : JOptionPane.INFORMATION_MESSAGE);

        if (!resultado.startsWith("ERROR")) {
            placaField.setText("");
            dashboard.actualizarVista();
            dispose();
        }
    }
}
