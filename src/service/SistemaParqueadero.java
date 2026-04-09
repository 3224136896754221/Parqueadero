package service;

import config.ConfiguracionParqueadero;
import model.Espacio;
import model.Recibo;
import model.TipoVehiculo;
import model.Vehiculo;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class SistemaParqueadero {

    private static SistemaParqueadero instancia;

    private final ConfiguracionParqueadero config;
    private final List<Vehiculo>           vehiculos;
    private final List<Espacio>            espacios;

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

    private void inicializarEspacios() {
        // Zona A: carros/motos (10 espacios)
        for (int i = 1; i <= 5; i++) espacios.add(new Espacio(i,      "A" + i, "A"));
        for (int i = 1; i <= 5; i++) espacios.add(new Espacio(i + 5,  "B" + i, "B"));
        // Zona C: bicicletas (5 espacios)
        for (int i = 1; i <= 5; i++) espacios.add(new Espacio(i + 10, "C" + i, "C"));
    }

    public String registrarIngreso(String placa, TipoVehiculo tipo,
                                   Espacio espacioElegido, String usuarioRegistro) {
        // 1. Validar duplicado activo
        for (Vehiculo v : vehiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa) && v.isActivo()) {
                return "ERROR: El vehículo " + placa + " ya está dentro del parqueadero.";
            }
        }

        // 2. Validar cupo por tipo
        if (!config.hayCupo(tipo)) {
            return "ERROR: No hay cupos disponibles para " + tipo + ".";
        }

        // 3. Verificar espacio disponible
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

    public Recibo registrarSalida(String placa, String operario) {
        for (Vehiculo v : vehiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa) && v.isActivo()) {

                LocalDateTime ahora   = LocalDateTime.now();
                long minutos = Duration.between(v.getHoraIngreso(), ahora).toMinutes();
                if (minutos < 1) minutos = 1; // cobro mínimo 1 minuto

                double tarifaHora = config.getTarifa(v.getTipo());
                double total      = Math.ceil((minutos / 60.0) * tarifaHora);

                String numEspacio = v.getEspacio() != null ? v.getEspacio().getNumero() : "-";

                // Liberar espacio físico
                if (v.getEspacio() != null) v.getEspacio().liberarEspacio();

                // Marcar salida y liberar cupo
                v.registrarSalida();
                config.liberarCupo(v.getTipo());

                return new Recibo(v.getPlaca(), v.getTipo(),
                                  v.getHoraIngreso(), ahora,
                                  minutos, total, operario, numEspacio);
            }
        }
        return null; // no encontrado
    }

    public Vehiculo buscarVehiculo(String placa) {
        for (Vehiculo v : vehiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa)) return v;
        }
        return null;
    }

    public List<Espacio> getEspaciosDisponibles() {
        List<Espacio> libres = new ArrayList<>();
        for (Espacio e : espacios) if (!e.isOcupado()) libres.add(e);
        return libres;
    }

    public List<Espacio>  getEspacios()           { return espacios; }
    public List<Vehiculo> getVehiculosActivos() {
        List<Vehiculo> activos = new ArrayList<>();
        for (Vehiculo v : vehiculos) if (v.isActivo()) activos.add(v);
        return activos;
    }
    public String                  getResumenOcupacion() { return config.getResumen(); }
    public ConfiguracionParqueadero getConfig()          { return config; }
}
