package model;

/**
 * Representa un espacio físico dentro del parqueadero.
 * Fusiona Parqueadero-main (zona, id) con parqueadero_ejemplo (numero visible como "A1", "B2").
 */
public class Espacio {

    private int id;
    private String numero;   // Ej: "A1", "B2" (visible al usuario)
    private String zona;     // Ej: "A", "B", "C"
    private boolean ocupado;
    private Vehiculo vehiculo;

    public Espacio(int id, String numero, String zona) {
        this.id      = id;
        this.numero  = numero;
        this.zona    = zona;
        this.ocupado = false;
    }

    /** Asigna un vehículo al espacio si está libre. */
    public boolean asignarVehiculo(Vehiculo vehiculo) {
        if (!ocupado) {
            this.vehiculo = vehiculo;
            this.ocupado  = true;
            return true;
        }
        return false;
    }

    /** Libera el espacio al registrar la salida. */
    public void liberarEspacio() {
        this.vehiculo = null;
        this.ocupado  = false;
    }

    // ── Getters ──────────────────────────────────────────────────────────────

    public int getId()            { return id; }
    public String getNumero()     { return numero; }
    public String getZona()       { return zona; }
    public boolean isOcupado()    { return ocupado; }
    public Vehiculo getVehiculo() { return vehiculo; }

    @Override
    public String toString() {
        return numero + (ocupado ? " [OCUPADO]" : " [LIBRE]");
    }
}
