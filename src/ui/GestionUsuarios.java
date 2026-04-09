package ui;

import model.Usuario;
import repository.UsuarioRepository;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Map;

public class GestionUsuarios extends JDialog {

    private final UsuarioRepository repo = UsuarioRepository.getInstancia();

    private JTable            tabla;
    private DefaultTableModel modelo;

    public GestionUsuarios(JFrame parent) {
        super(parent, "Gestión de Usuarios", true);
        setSize(560, 380);
        setLocationRelativeTo(parent);
        setResizable(false);
        buildUI();
        cargarTabla();
    }

    private void buildUI() {
        setLayout(new BorderLayout(8, 8));

        String[] cols = {"Usuario", "Rol", "Estado"};
        modelo = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modelo);
        tabla.setRowHeight(22);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JPanel botonesPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        JButton btnNuevo    = new JButton("Nuevo usuario");
        JButton btnEditar   = new JButton("Editar seleccionado");
        botonesPanel.add(btnNuevo);
        botonesPanel.add(btnEditar);
        add(botonesPanel, BorderLayout.SOUTH);

        btnNuevo.addActionListener(e  -> abrirFormulario(null));
        btnEditar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila < 0) {
                JOptionPane.showMessageDialog(this, "Seleccione un usuario primero.");
                return;
            }
            String username = (String) modelo.getValueAt(fila, 0);
            abrirFormulario(repo.buscar(username));
        });
    }

    private void abrirFormulario(Usuario existente) {
        JTextField  txtUser = new JTextField(existente != null ? existente.getUsername() : "");
        JTextField  txtPass = new JTextField(existente != null ? existente.getPassword() : "");
        JComboBox<String> cmbRol = new JComboBox<>(new String[]{"Cajero", "Administrador"});
        if (existente != null) cmbRol.setSelectedItem(existente.getRol());
        JCheckBox chkActivo = new JCheckBox("Activo", existente == null || existente.isActivo());

        if (existente != null) txtUser.setEditable(false); // no cambiar username existente

        JPanel form = new JPanel(new GridLayout(4, 2, 8, 8));
        form.add(new JLabel("Usuario:"));    form.add(txtUser);
        form.add(new JLabel("Contraseña:")); form.add(txtPass);
        form.add(new JLabel("Rol:"));        form.add(cmbRol);
        form.add(new JLabel("Estado:"));     form.add(chkActivo);

        int res = JOptionPane.showConfirmDialog(this, form,
                existente == null ? "Nuevo usuario" : "Editar usuario",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (res != JOptionPane.OK_OPTION) return;

        String msg = repo.guardar(
                txtUser.getText().trim(),
                txtPass.getText().trim(),
                (String) cmbRol.getSelectedItem(),
                chkActivo.isSelected()
        );
        JOptionPane.showMessageDialog(this, msg);
        cargarTabla();
    }

    private void cargarTabla() {
        modelo.setRowCount(0);
        for (Map.Entry<String, Usuario> e : repo.getUsuarios().entrySet()) {
            Usuario u = e.getValue();
            modelo.addRow(new Object[]{
                    u.getUsername(),
                    u.getRol(),
                    u.isActivo() ? "Activo" : "Inactivo"
            });
        }
    }
}
