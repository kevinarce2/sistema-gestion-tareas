package model.enums;

public enum Rol {
    ADMIN("Administrador"),
    USUARIO("Usuario");

    private final String descripcion;

    Rol(String descripcion) { this.descripcion = descripcion; }

    @Override
    public String toString() { return descripcion; }
}
