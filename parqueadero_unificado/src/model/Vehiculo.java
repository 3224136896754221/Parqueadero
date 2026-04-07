package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Representa un vehículo registrado en el parqueadero.
 * Combina los atributos de ParqueaderoA (placa, zona) y
 * "registro vehiculo" (horaIngreso, usuario, activo).
 */
public class Vehiculo {

    private String placa;
    private TipoVehiculo tipo;
    private LocalDateTime horaIngreso;
    private LocalDateTime horaSalida;
    private String usuarioRegistro;  // cajero o admin que lo ingresó
    private boolean activo;          // true = está dentro del parqueadero

    public Vehiculo(String placa, TipoVehiculo tipo, String usuarioRegistro) {
        this.placa           = placa.toUpperCase().trim();
        this.tipo            = tipo;
        this.horaIngreso     = LocalDateTime.now();
        this.usuarioRegistro = usuarioRegistro;
        this.activo          = true;
    }

    // ── Getters ──────────────────────────────────────────────────────────────

    public String getPlaca()              { return placa; }
    public TipoVehiculo getTipo()         { return tipo; }
    public LocalDateTime getHoraIngreso() { return horaIngreso; }
    public LocalDateTime getHoraSalida()  { return horaSalida; }
    public String getUsuarioRegistro()    { return usuarioRegistro; }
    public boolean isActivo()             { return activo; }

    // ── Setter para salida ────────────────────────────────────────────────────

    public void registrarSalida() {
        this.horaSalida = LocalDateTime.now();
        this.activo     = false;
    }

    // ── Utilidad ──────────────────────────────────────────────────────────────

    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public String getHoraIngresoFormateada() {
        return horaIngreso != null ? horaIngreso.format(FMT) : "-";
    }

    public String getHoraSalidaFormateada() {
        return horaSalida != null ? horaSalida.format(FMT) : "En parqueadero";
    }

    @Override
    public String toString() {
        return String.format("[%s | %s | Ingreso: %s | %s]",
                placa, tipo, getHoraIngresoFormateada(),
                activo ? "DENTRO" : "SALIÓ");
    }
}
