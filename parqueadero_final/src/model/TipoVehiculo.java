package model;

/**
 * Tipos de vehículo permitidos en el parqueadero.
 */
public enum TipoVehiculo {
    CARRO,
    MOTO,
    BICICLETA;

    /** Convierte un String a TipoVehiculo (sin importar mayúsculas). */
    public static TipoVehiculo desde(String texto) {
        switch (texto.trim().toUpperCase()) {
            case "CARRO":     return CARRO;
            case "MOTO":      return MOTO;
            case "BICICLETA": return BICICLETA;
            default: throw new IllegalArgumentException("Tipo desconocido: " + texto);
        }
    }
}
