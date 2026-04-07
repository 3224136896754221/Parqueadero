
import ui.Login;
import javax.swing.SwingUtilities;

/**
 * Punto de entrada del Sistema de Parqueadero.
 *
 * Flujo general:
 *   Main → Login → Dashboard → IngresoVehiculo / Salida / Espacios
 *                ↑___________ (cerrar sesión regresa aquí)
 *
 * Clases y su origen:
 *   model.Usuario              ← parqueadero base
 *   model.TipoVehiculo         ← ParqueaderoV
 *   model.Vehiculo             ← ParqueaderoA + registro vehiculo
 *   model.Espacio              ← ParqueaderoA
 *   config.ConfiguracionParqueadero ← ParqueaderoV
 *   service.AuthService        ← parqueadero base
 *   service.SistemaParqueadero ← ParqueaderoA + ParqueaderoV + registro vehiculo
 *   util.DatosPrueba           ← parqueadero base
 *   ui.Login                   ← cierre de sesion + registro vehiculo
 *   ui.Dashboard               ← cierre de sesion + registro vehiculo
 *   ui.IngresoVehiculo         ← registro vehiculo
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Login().setVisible(true));
    }
}
