package service;

import config.ConfiguracionParqueadero;
import model.Espacio;
import model.TipoVehiculo;
import model.Vehiculo;

import java.util.ArrayList;
import java.util.List;

/**
 * Núcleo del sistema: gestiona vehículos y espacios.
 * Integra ParqueaderoA (espacios), ParqueaderoV (cupos por tipo)
 * y "parqueadero registro vehiculo" (ingreso/salida con placa y usuario).
 */
public class SistemaParqueadero {

    private static SistemaParqueadero instancia;

    private final ConfiguracionParqueadero config;
    private final List<Vehiculo>           vehiculos;
    private final List<Espacio>            espacios;

    // ── Singleton ─────────────────────────────────────────────────────────────

    private SistemaParqueadero() {
        config    = new ConfiguracionParqueadero();
        vehiculos = new ArrayList<>();
        espacios  = new ArrayList<>();
        inicializarEspacios();
    }

    public static SistemaParqueadero getInstance() {
        if (instancia == null) instancia = new SistemaParqueadero();
        return instancia;
    }

    // ── Inicialización de espacios ────────────────────────────────────────────

    private void inicializarEspacios() {
        // Zona A: 5 espacios para carros/motos
        for (int i = 1; i <= 5; i++) espacios.add(new Espacio(i, "A"));
        // Zona B: 5 espacios adicionales
        for (int i = 6; i <= 10; i++) espacios.add(new Espacio(i, "B"));
        // Zona C: bicicletas
        for (int i = 11; i <= 15; i++) espacios.add(new Espacio(i, "C"));
    }

    // ── Ingreso de vehículo ───────────────────────────────────────────────────

    /**
     * Registra el ingreso de un vehículo.
     * @return Mensaje de resultado.
     */
    public String registrarIngreso(String placa, TipoVehiculo tipo, String usuarioRegistro) {

        // 1. Validar duplicado activo
        for (Vehiculo v : vehiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa) && v.isActivo()) {
                return "ERROR: El vehículo " + placa + " ya está dentro del parqueadero.";
            }
        }

        // 2. Validar cupo disponible (ConfiguracionParqueadero)
        if (!config.hayCupo(tipo)) {
            return "ERROR: No hay cupos disponibles para " + tipo + ".";
        }

        // 3. Buscar espacio físico libre
        Espacio espacioAsignado = buscarEspacioLibre();
        if (espacioAsignado == null) {
            return "ERROR: No hay espacios físicos disponibles.";
        }

        // 4. Crear vehículo y registrarlo
        Vehiculo nuevo = new Vehiculo(placa, tipo, usuarioRegistro);
        vehiculos.add(nuevo);

        // 5. Asignar espacio y ocupar cupo
        espacioAsignado.asignarVehiculo(nuevo);
        config.ocuparCupo(tipo);

        return String.format("Ingreso registrado: %s (%s) → Espacio %d (Zona %s)",
                placa, tipo, espacioAsignado.getId(), espacioAsignado.getZona());
    }

    // ── Salida de vehículo ────────────────────────────────────────────────────

    /**
     * Registra la salida de un vehículo por placa.
     * @return Mensaje de resultado.
     */
    public String registrarSalida(String placa) {

        for (Vehiculo v : vehiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa) && v.isActivo()) {

                // Liberar espacio físico
                for (Espacio e : espacios) {
                    if (e.isOcupado() && e.getVehiculo() == v) {
                        e.liberarEspacio();
                        break;
                    }
                }

                // Registrar salida y liberar cupo
                v.registrarSalida();
                config.liberarCupo(v.getTipo());

                return String.format("Salida registrada: %s | Ingresó: %s | Salió: %s",
                        v.getPlaca(),
                        v.getHoraIngresoFormateada(),
                        v.getHoraSalidaFormateada());
            }
        }
        return "ERROR: Vehículo " + placa + " no encontrado o ya salió.";
    }

    // ── Consultas ─────────────────────────────────────────────────────────────

    /** Lista de vehículos actualmente dentro. */
    public List<Vehiculo> getVehiculosActivos() {
        List<Vehiculo> activos = new ArrayList<>();
        for (Vehiculo v : vehiculos) if (v.isActivo()) activos.add(v);
        return activos;
    }

    /** Todos los vehículos (historial). */
    public List<Vehiculo> getTodosLosVehiculos() {
        return vehiculos;
    }

    /** Lista de todos los espacios con su estado. */
    public List<Espacio> getEspacios() {
        return espacios;
    }

    /** Resumen de ocupación por tipo. */
    public String getResumenOcupacion() {
        return config.getResumen();
    }

    public ConfiguracionParqueadero getConfig() {
        return config;
    }

    // ── Privado ───────────────────────────────────────────────────────────────

    private Espacio buscarEspacioLibre() {
        for (Espacio e : espacios) {
            if (!e.isOcupado()) return e;
        }
        return null;
    }
}
