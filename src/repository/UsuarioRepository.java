package repository;

import model.Usuario;
import java.util.LinkedHashMap;
import java.util.Map;

public class UsuarioRepository {

    private static UsuarioRepository instancia;

    // LinkedHashMap para mantener orden de inserción
    private final Map<String, Usuario> usuarios = new LinkedHashMap<>();

    private UsuarioRepository() {
        // Usuarios iniciales
        usuarios.put("admin",   new Usuario("admin",   "admin123",  "Administrador", true));
        usuarios.put("cajero",  new Usuario("cajero",  "cajero123", "Cajero",        true));
        usuarios.put("usuario", new Usuario("usuario", "1234",      "Cajero",        false)); // inactivo
    }

    public static UsuarioRepository getInstancia() {
        if (instancia == null) instancia = new UsuarioRepository();
        return instancia;
    }

    public Map<String, Usuario> getUsuarios() { return usuarios; }

    public Usuario buscar(String username) {
        return usuarios.get(username);
    }

    public String guardar(String username, String password, String rol, boolean activo) {
        if (username == null || username.trim().isEmpty()) return "Error: nombre de usuario inválido.";
        if (usuarios.containsKey(username)) {
            Usuario u = usuarios.get(username);
            u.setRol(rol);
            u.setActivo(activo);
            if (password != null && !password.isEmpty()) u.setPassword(password);
            return "Usuario actualizado: " + username;
        }
        if (password == null || password.isEmpty()) return "Error: la contraseña no puede estar vacía.";
        usuarios.put(username, new Usuario(username, password, rol, activo));
        return "Usuario creado: " + username;
    }
}
