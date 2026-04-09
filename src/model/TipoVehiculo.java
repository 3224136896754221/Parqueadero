package model;

public enum TipoVehiculo {
    CARRO,
    MOTO,
    BICICLETA;

    public static TipoVehiculo desde(String texto) {
        switch (texto.trim().toUpperCase()) {
            case "CARRO":     return CARRO;
            case "MOTO":      return MOTO;
            case "BICICLETA": return BICICLETA;
            default: throw new IllegalArgumentException("Tipo desconocido: " + texto);
        }
    }
}
