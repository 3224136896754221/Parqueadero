package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Recibo {

    private String        placa;
    private TipoVehiculo  tipo;
    private LocalDateTime entrada;
    private LocalDateTime salida;
    private long          minutos;
    private double        total;
    private String        operario;
    private String        espacio;

    public Recibo(String placa, TipoVehiculo tipo, LocalDateTime entrada,
                  LocalDateTime salida, long minutos, double total,
                  String operario, String espacio) {
        this.placa    = placa;
        this.tipo     = tipo;
        this.entrada  = entrada;
        this.salida   = salida;
        this.minutos  = minutos;
        this.total    = total;
        this.operario = operario;
        this.espacio  = espacio;
    }

    @Override
    public String toString() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return String.format(
            "========== TICKET DE SALIDA ==========\n" +
            "PLACA:      %s\n" +
            "TIPO:       %s\n" +
            "ESPACIO:    %s\n" +
            "ENTRADA:    %s\n" +
            "SALIDA:     %s\n" +
            "TIEMPO:     %d min\n" +
            "--------------------------------------\n" +
            "TOTAL:      $%.2f\n" +
            "ATENDIÓ:    %s\n" +
            "======================================",
            placa, tipo, espacio,
            entrada.format(f), salida.format(f),
            minutos, total, operario
        );
    }
}
