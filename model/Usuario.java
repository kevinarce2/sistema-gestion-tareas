package model;

import model.enums.Rol;
import java.util.UUID;

public class Usuario {
    private String id;
    private String nombre;
    private String email;
    private String password;
    private Rol rol;

    public Usuario(String nombre, String email, String password, Rol rol) {
        this.id = UUID.randomUUID().toString();
        this.nombre = nombre;
        this.email = email;
        this.password = hashPassword(password);
        this.rol = rol;
    }

    private String hashPassword(String password) {
        return Integer.toHexString(password.hashCode());
    }

    public boolean verificarPassword(String password) {
        return this.password.equals(hashPassword(password));
    }

    public String getId()     { return id; }
    public String getNombre() { return nombre; }
    public String getEmail()  { return email; }
    public Rol getRol()       { return rol; }

    @Override
    public String toString() {
        return nombre + " <" + email + "> [" + rol + "]";
    }
}
