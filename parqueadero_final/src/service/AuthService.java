package service;

import model.Usuario;
import util.DatosPrueba;
import java.util.List;

/**
 * Lógica de autenticación de usuarios.
 * (de parqueadero base)
 */
public class AuthService {

    private List<Usuario> usuarios;

    public AuthService() {
        usuarios = DatosPrueba.obtenerUsuarios();
    }

    /**
     * Intenta iniciar sesión.
     * @return Usuario autenticado, o null si falla.
     */
    public Usuario login(String username, String password) {
        for (Usuario u : usuarios) {
            if (u.getUsername().equals(username)) {
                if (!u.isActivo()) {
                    return null; // usuario inactivo
                }
                if (u.getPassword().equals(password)) {
                    return u;   // login exitoso
                }
                return null;    // contraseña incorrecta
            }
        }
        return null; // usuario no encontrado
    }
}
