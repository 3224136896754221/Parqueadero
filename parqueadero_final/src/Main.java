import ui.Login;
import javax.swing.SwingUtilities;

/**
 * Punto de entrada del Sistema de Parqueadero Unificado.
 *
 * Flujo:
 *   Main → Login → Dashboard → IngresoVehiculo (con selector de espacio)
 *                            → BuscarVehiculo
 *                            → Salida (por placa)
 *                            → Ver Espacios
 *                ↑___________ (cerrar sesión regresa aquí)
 *
 * Credenciales de prueba:
 *   admin  / admin123   (Administrador)
 *   cajero / cajero123  (Cajero)
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Login().setVisible(true));
    }
}
