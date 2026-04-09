package model;

/**
 * Representa un usuario del sistema (Administrador o Cajero).
 */
public class Usuario {

    private String username;
    private String password;
    private String rol;       // "Administrador" o "Cajero"
    private boolean activo;

    public Usuario(String username, String password, String rol, boolean activo) {
        this.username = username;
        this.password = password;
        this.rol = rol;
        this.activo = activo;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getRol()      { return rol; }
    public boolean isActivo()   { return activo; }
}
