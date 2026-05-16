package model.enums;

public enum EstadoTarea {
    PENDIENTE("Pendiente"),
    EN_PROGRESO("En Progreso"),
    COMPLETADA("Completada"),
    CANCELADA("Cancelada");

    private final String descripcion;

    EstadoTarea(String descripcion) { this.descripcion = descripcion; }

    @Override
    public String toString() { return descripcion; }
}
