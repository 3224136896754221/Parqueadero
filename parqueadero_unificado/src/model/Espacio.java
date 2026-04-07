package model;

/**
 * Representa un espacio físico dentro del parqueadero.
 * (de ParqueaderoA)
 */
public class Espacio {

    private int id;
    private String zona;       // Ej: "A", "B", "Nivel 1"
    private boolean ocupado;
    private Vehiculo vehiculo; // Vehículo actualmente asignado

    public Espacio(int id, String zona) {
        this.id      = id;
        this.zona    = zona;
        this.ocupado = false;
    }

    /** Asigna un vehículo al espacio si está libre. Retorna true si tuvo éxito. */
    public boolean asignarVehiculo(Vehiculo vehiculo) {
        if (!ocupado) {
            this.vehiculo = vehiculo;
            this.ocupado  = true;
            return true;
        }
        return false;
    }

    /** Libera el espacio al registrar la salida del vehículo. */
    public void liberarEspacio() {
        this.vehiculo = null;
        this.ocupado  = false;
    }

    // ── Getters ──────────────────────────────────────────────────────────────

    public int getId()             { return id; }
    public String getZona()        { return zona; }
    public boolean isOcupado()     { return ocupado; }
    public Vehiculo getVehiculo()  { return vehiculo; }

    @Override
    public String toString() {
        return String.format("Espacio %d (Zona %s) - %s",
                id, zona, ocupado ? "OCUPADO [" + vehiculo.getPlaca() + "]" : "LIBRE");
    }
}
