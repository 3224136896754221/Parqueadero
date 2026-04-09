package config;

import model.TipoVehiculo;

/**
 * Controla la capacidad máxima por tipo de vehículo.
 * (de ParqueaderoV)
 */
public class ConfiguracionParqueadero {

    private int capacidadCarros     = 10;
    private int capacidadMotos      = 10;
    private int capacidadBicicletas = 5;

    private int ocupadosCarros      = 0;
    private int ocupadosMotos       = 0;
    private int ocupadosBicicletas  = 0;

    /** Verifica si hay cupo disponible para el tipo dado. */
    public boolean hayCupo(TipoVehiculo tipo) {
        switch (tipo) {
            case CARRO:     return ocupadosCarros     < capacidadCarros;
            case MOTO:      return ocupadosMotos      < capacidadMotos;
            case BICICLETA: return ocupadosBicicletas < capacidadBicicletas;
            default:        return false;
        }
    }

    /** Ocupa un cupo al registrar el ingreso. */
    public void ocuparCupo(TipoVehiculo tipo) {
        switch (tipo) {
            case CARRO:     ocupadosCarros++;     break;
            case MOTO:      ocupadosMotos++;      break;
            case BICICLETA: ocupadosBicicletas++; break;
        }
    }

    /** Libera un cupo al registrar la salida. */
    public void liberarCupo(TipoVehiculo tipo) {
        switch (tipo) {
            case CARRO:     if (ocupadosCarros > 0)     ocupadosCarros--;     break;
            case MOTO:      if (ocupadosMotos > 0)      ocupadosMotos--;      break;
            case BICICLETA: if (ocupadosBicicletas > 0) ocupadosBicicletas--; break;
        }
    }

    // ── Getters de estado ─────────────────────────────────────────────────────

    public int getOcupadosCarros()      { return ocupadosCarros; }
    public int getOcupadosMotos()       { return ocupadosMotos; }
    public int getOcupadosBicicletas()  { return ocupadosBicicletas; }

    public int getCapacidadCarros()     { return capacidadCarros; }
    public int getCapacidadMotos()      { return capacidadMotos; }
    public int getCapacidadBicicletas() { return capacidadBicicletas; }

    /** Resumen de ocupación para mostrar en pantalla. */
    public String getResumen() {
        return String.format(
            "Carros: %d/%d  |  Motos: %d/%d  |  Bicicletas: %d/%d",
            ocupadosCarros, capacidadCarros,
            ocupadosMotos,  capacidadMotos,
            ocupadosBicicletas, capacidadBicicletas
        );
    }
}
