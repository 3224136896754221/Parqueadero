package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Vehiculo {

    private String        placa;
    private TipoVehiculo  tipo;
    private Espacio       espacio;
    private LocalDateTime horaIngreso;
    private LocalDateTime horaSalida;
    private String        usuarioRegistro;
    private boolean       activo;

    public Vehiculo(String placa, TipoVehiculo tipo, Espacio espacio, String usuarioRegistro) {
        this.placa           = placa.toUpperCase().trim();
        this.tipo            = tipo;
        this.espacio         = espacio;
        this.horaIngreso     = LocalDateTime.now();
        this.usuarioRegistro = usuarioRegistro;
        this.activo          = true;
    }

    public String        getPlaca()          { return placa; }
    public TipoVehiculo  getTipo()           { return tipo; }
    public Espacio       getEspacio()        { return espacio; }
    public LocalDateTime getHoraIngreso()    { return horaIngreso; }
    public LocalDateTime getHoraSalida()     { return horaSalida; }
    public String        getUsuarioRegistro(){ return usuarioRegistro; }
    public boolean       isActivo()          { return activo; }

    public void registrarSalida() {
        this.horaSalida = LocalDateTime.now();
        this.activo     = false;
    }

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
        return String.format("[%s | %s | Espacio: %s | Ingreso: %s | %s]",
                placa, tipo,
                espacio != null ? espacio.getNumero() : "-",
                getHoraIngresoFormateada(),
                activo ? "DENTRO" : "SALIÓ");
    }
}
