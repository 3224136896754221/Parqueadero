package service;

import model.Usuario;
import repository.UsuarioRepository;

public class AuthService {

    private final UsuarioRepository repo = UsuarioRepository.getInstancia();

    public Usuario login(String username, String password) {
        Usuario u = repo.buscar(username);
        if (u == null)        return null; // no existe
        if (!u.isActivo())    return null; // inactivo
        if (!u.getPassword().equals(password)) return null; // contraseña incorrecta
        return u;
    }
}
