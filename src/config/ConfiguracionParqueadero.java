package config;

import model.TipoVehiculo;

public class ConfiguracionParqueadero {

    private int capacidadCarros     = 10;
    private int capacidadMotos      = 10;
    private int capacidadBicicletas = 5;

    private int ocupadosCarros      = 0;
    private int ocupadosMotos       = 0;
    private int ocupadosBicicletas  = 0;

    private double tarifaCarro     = 3000.0;
    private double tarifaMoto      = 1500.0;
    private double tarifaBicicleta = 500.0;

    public boolean hayCupo(TipoVehiculo tipo) {
        switch (tipo) {
            case CARRO:     return ocupadosCarros     < capacidadCarros;
            case MOTO:      return ocupadosMotos      < capacidadMotos;
            case BICICLETA: return ocupadosBicicletas < capacidadBicicletas;
            default:        return false;
        }
    }

    public void ocuparCupo(TipoVehiculo tipo) {
        switch (tipo) {
            case CARRO:     ocupadosCarros++;     break;
            case MOTO:      ocupadosMotos++;      break;
            case BICICLETA: ocupadosBicicletas++; break;
        }
    }

    public void liberarCupo(TipoVehiculo tipo) {
        switch (tipo) {
            case CARRO:     if (ocupadosCarros > 0)     ocupadosCarros--;     break;
            case MOTO:      if (ocupadosMotos > 0)      ocupadosMotos--;      break;
            case BICICLETA: if (ocupadosBicicletas > 0) ocupadosBicicletas--; break;
        }
    }

    public double getTarifa(TipoVehiculo tipo) {
        switch (tipo) {
            case CARRO:     return tarifaCarro;
            case MOTO:      return tarifaMoto;
            case BICICLETA: return tarifaBicicleta;
            default:        return 0;
        }
    }

    public int    getCapacidadCarros()         { return capacidadCarros; }
    public int    getCapacidadMotos()          { return capacidadMotos; }
    public int    getCapacidadBicicletas()     { return capacidadBicicletas; }

    public double getTarifaCarro()             { return tarifaCarro; }
    public double getTarifaMoto()              { return tarifaMoto; }
    public double getTarifaBicicleta()         { return tarifaBicicleta; }

    public void setCapacidadCarros(int n)      { capacidadCarros     = n; }
    public void setCapacidadMotos(int n)       { capacidadMotos      = n; }
    public void setCapacidadBicicletas(int n)  { capacidadBicicletas = n; }

    public void setTarifaCarro(double t)       { tarifaCarro     = t; }
    public void setTarifaMoto(double t)        { tarifaMoto      = t; }
    public void setTarifaBicicleta(double t)   { tarifaBicicleta = t; }

    public String getResumen() {
        return String.format(
            "Carros: %d/%d  |  Motos: %d/%d  |  Bicicletas: %d/%d",
            ocupadosCarros, capacidadCarros,
            ocupadosMotos,  capacidadMotos,
            ocupadosBicicletas, capacidadBicicletas
        );
    }
}
