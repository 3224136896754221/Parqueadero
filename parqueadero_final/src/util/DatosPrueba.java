package util;

import model.Usuario;
import java.util.ArrayList;
import java.util.List;

/**
 * Simula una base de datos con usuarios predefinidos.
 * (de parqueadero base)
 */
public class DatosPrueba {

    public static List<Usuario> obtenerUsuarios() {
        List<Usuario> lista = new ArrayList<>();
        lista.add(new Usuario("admin",   "admin123",  "Administrador", true));
        lista.add(new Usuario("cajero",  "cajero123", "Cajero",        true));
        lista.add(new Usuario("usuario", "1234",      "Cajero",        false)); // inactivo
        return lista;
    }
}
