package model;

public class Espacio {

    private String   numero;
    private String   zona;
    private boolean  ocupado;
    private Vehiculo vehiculo;

    public Espacio(int id, String numero, String zona) {
        this.numero  = numero;
        this.zona    = zona;
        this.ocupado = false;
    }

    public boolean asignarVehiculo(Vehiculo vehiculo) {
        if (!ocupado) {
            this.vehiculo = vehiculo;
            this.ocupado  = true;
            return true;
        }
        return false;
    }

    public void liberarEspacio() {
        this.vehiculo = null;
        this.ocupado  = false;
    }

    public String   getNumero()    { return numero; }
    public String   getZona()      { return zona; }
    public boolean  isOcupado()    { return ocupado; }
    public Vehiculo getVehiculo()  { return vehiculo; }

    @Override
    public String toString() {
        return numero + (ocupado ? " [OCUPADO]" : " [LIBRE]");
    }
}
