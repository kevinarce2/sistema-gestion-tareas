package model;

import model.enums.EstadoTarea;
import model.enums.Prioridad;
import java.time.LocalDate;
import java.util.UUID;

public class Tarea {
    private String id;
    private String titulo;
    private String descripcion;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private Prioridad prioridad;
    private EstadoTarea estado;
    private Usuario usuarioAsignado;

    public Tarea(String titulo, String descripcion, LocalDate fechaInicio,
                 LocalDate fechaFin, Prioridad prioridad) {
        this.id = UUID.randomUUID().toString();
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.prioridad = prioridad;
        this.estado = EstadoTarea.PENDIENTE;
    }

    public String getId()                     { return id; }
    public String getTitulo()                 { return titulo; }
    public void setTitulo(String titulo)      { this.titulo = titulo; }
    public String getDescripcion()            { return descripcion; }
    public void setDescripcion(String d)      { this.descripcion = d; }
    public LocalDate getFechaInicio()         { return fechaInicio; }
    public LocalDate getFechaFin()            { return fechaFin; }
    public void setFechaFin(LocalDate f)      { this.fechaFin = f; }
    public Prioridad getPrioridad()           { return prioridad; }
    public void setPrioridad(Prioridad p)     { this.prioridad = p; }
    public EstadoTarea getEstado()            { return estado; }
    public void setEstado(EstadoTarea e)      { this.estado = e; }
    public Usuario getUsuarioAsignado()       { return usuarioAsignado; }
    public void setUsuarioAsignado(Usuario u) { this.usuarioAsignado = u; }

    @Override
    public String toString() {
        return String.format("%-10s | %-25s | %-12s | %-6s | %s",
                id.substring(0, 8), titulo, estado, prioridad,
                usuarioAsignado != null ? usuarioAsignado.getNombre() : "Sin asignar");
    }
}
