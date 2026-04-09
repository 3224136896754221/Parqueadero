package ui;

import config.ConfiguracionParqueadero;
import service.SistemaParqueadero;

import javax.swing.*;
import java.awt.*;

public class ConfiguracionPanel extends JDialog {

    private final ConfiguracionParqueadero config =
            SistemaParqueadero.getInstance().getConfig();

    public ConfiguracionPanel(JFrame parent) {
        super(parent, "Configuración del Parqueadero", true);
        setSize(420, 320);
        setLocationRelativeTo(parent);
        setResizable(false);
        buildUI();
    }

    private void buildUI() {
        JPanel panel = new JPanel(new GridLayout(7, 2, 10, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 10, 30));

        // Tarifas
        JTextField tfTarifaCarro     = new JTextField(String.valueOf(config.getTarifaCarro()));
        JTextField tfTarifaMoto      = new JTextField(String.valueOf(config.getTarifaMoto()));
        JTextField tfTarifaBicicleta = new JTextField(String.valueOf(config.getTarifaBicicleta()));

        // Capacidades
        JTextField tfCapCarro     = new JTextField(String.valueOf(config.getCapacidadCarros()));
        JTextField tfCapMoto      = new JTextField(String.valueOf(config.getCapacidadMotos()));
        JTextField tfCapBicicleta = new JTextField(String.valueOf(config.getCapacidadBicicletas()));

        panel.add(new JLabel("Tarifa Carro ($/hora):"));      panel.add(tfTarifaCarro);
        panel.add(new JLabel("Tarifa Moto ($/hora):"));       panel.add(tfTarifaMoto);
        panel.add(new JLabel("Tarifa Bicicleta ($/hora):"));  panel.add(tfTarifaBicicleta);
        panel.add(new JLabel("Capacidad Carros:"));           panel.add(tfCapCarro);
        panel.add(new JLabel("Capacidad Motos:"));            panel.add(tfCapMoto);
        panel.add(new JLabel("Capacidad Bicicletas:"));       panel.add(tfCapBicicleta);

        JButton cancelar = new JButton("Cancelar");
        JButton guardar  = new JButton("Guardar");
        panel.add(cancelar);
        panel.add(guardar);

        add(panel);

        cancelar.addActionListener(e -> dispose());
        guardar.addActionListener(e -> {
            try {
                config.setTarifaCarro(Double.parseDouble(tfTarifaCarro.getText().trim()));
                config.setTarifaMoto(Double.parseDouble(tfTarifaMoto.getText().trim()));
                config.setTarifaBicicleta(Double.parseDouble(tfTarifaBicicleta.getText().trim()));
                config.setCapacidadCarros(Integer.parseInt(tfCapCarro.getText().trim()));
                config.setCapacidadMotos(Integer.parseInt(tfCapMoto.getText().trim()));
                config.setCapacidadBicicletas(Integer.parseInt(tfCapBicicleta.getText().trim()));
                JOptionPane.showMessageDialog(this, "Configuración guardada correctamente.");
                dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Error: verifique que todos los valores sean numéricos.",
                        "Error de formato", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
