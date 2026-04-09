package service;

import config.ConfiguracionParqueadero;
import model.Espacio;
import model.TipoVehiculo;
import model.Vehiculo;

import java.util.ArrayList;
import java.util.List;

/**
 * Núcleo del sistema: gestiona vehículos y espacios.
 * Fusiona Parqueadero-main (singleton, config por tipo, historial)
 * con parqueadero_ejemplo (selección explícita de espacio por número).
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
        // Zona A: carros/motos
        espacios.add(new Espacio(1,  "A1", "A"));
        espacios.add(new Espacio(2,  "A2", "A"));
        espacios.add(new Espacio(3,  "A3", "A"));
        espacios.add(new Espacio(4,  "A4", "A"));
        espacios.add(new Espacio(5,  "A5", "A"));
        // Zona B: carros/motos
        espacios.add(new Espacio(6,  "B1", "B"));
        espacios.add(new Espacio(7,  "B2", "B"));
        espacios.add(new Espacio(8,  "B3", "B"));
        espacios.add(new Espacio(9,  "B4", "B"));
        espacios.add(new Espacio(10, "B5", "B"));
        // Zona C: bicicletas
        espacios.add(new Espacio(11, "C1", "C"));
        espacios.add(new Espacio(12, "C2", "C"));
        espacios.add(new Espacio(13, "C3", "C"));
        espacios.add(new Espacio(14, "C4", "C"));
        espacios.add(new Espacio(15, "C5", "C"));
    }

    // ── Ingreso de vehículo ───────────────────────────────────────────────────

    /**
     * Registra el ingreso de un vehículo en un espacio específico elegido por el usuario.
     * @return Mensaje de resultado.
     */
    public String registrarIngreso(String placa, TipoVehiculo tipo, Espacio espacioElegido, String usuarioRegistro) {

        // 1. Validar duplicado activo
        for (Vehiculo v : vehiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa) && v.isActivo()) {
                return "ERROR: El vehículo " + placa + " ya está dentro del parqueadero.";
            }
        }

        // 2. Validar cupo por tipo de vehículo
        if (!config.hayCupo(tipo)) {
            return "ERROR: No hay cupos disponibles para " + tipo + ".";
        }

        // 3. Verificar que el espacio elegido esté libre
        if (espacioElegido == null || espacioElegido.isOcupado()) {
            return "ERROR: El espacio seleccionado no está disponible.";
        }

        // 4. Crear vehículo y registrar
        Vehiculo nuevo = new Vehiculo(placa, tipo, espacioElegido, usuarioRegistro);
        vehiculos.add(nuevo);

        // 5. Asignar espacio y ocupar cupo
        espacioElegido.asignarVehiculo(nuevo);
        config.ocuparCupo(tipo);

        return String.format("✔ Ingreso registrado: %s (%s) → Espacio %s (Zona %s)",
                placa, tipo, espacioElegido.getNumero(), espacioElegido.getZona());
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
                if (v.getEspacio() != null) {
                    v.getEspacio().liberarEspacio();
                }

                // Registrar salida y liberar cupo
                v.registrarSalida();
                config.liberarCupo(v.getTipo());

                return String.format("✔ Salida registrada: %s | Espacio %s liberado | Ingresó: %s | Salió: %s",
                        v.getPlaca(),
                        v.getEspacio() != null ? v.getEspacio().getNumero() : "-",
                        v.getHoraIngresoFormateada(),
                        v.getHoraSalidaFormateada());
            }
        }
        return "ERROR: Vehículo " + placa + " no encontrado o ya salió.";
    }

    // ── Búsqueda ──────────────────────────────────────────────────────────────

    /** Busca un vehículo por placa (activo o no). */
    public Vehiculo buscarVehiculo(String placa) {
        for (Vehiculo v : vehiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa)) return v;
        }
        return null;
    }

    // ── Consultas ─────────────────────────────────────────────────────────────

    /** Espacios libres (para mostrar en el combo de ingreso). */
    public List<Espacio> getEspaciosDisponibles() {
        List<Espacio> libres = new ArrayList<>();
        for (Espacio e : espacios) if (!e.isOcupado()) libres.add(e);
        return libres;
    }

    /** Todos los espacios. */
    public List<Espacio> getEspacios() { return espacios; }

    /** Vehículos actualmente dentro. */
    public List<Vehiculo> getVehiculosActivos() {
        List<Vehiculo> activos = new ArrayList<>();
        for (Vehiculo v : vehiculos) if (v.isActivo()) activos.add(v);
        return activos;
    }

    /** Historial completo. */
    public List<Vehiculo> getTodosLosVehiculos() { return vehiculos; }

    /** Resumen de ocupación por tipo. */
    public String getResumenOcupacion() { return config.getResumen(); }

    public ConfiguracionParqueadero getConfig() { return config; }
}
