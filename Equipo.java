package com.sigeslab.modelo;

public class Equipo {
    private final String id;
    private String nombre;
    private String categoria;
    private EstadoEquipo estado;

    public enum EstadoEquipo { DISPONIBLE, PRESTADO, MANTENIMIENTO }

    public Equipo(String id, String nombre, String categoria, EstadoEquipo estado) {
        if (id == null || id.isBlank() || nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El ID y el nombre del equipo son obligatorios.");
        }
        this.id = id.trim().toUpperCase();
        this.nombre = nombre.trim();
        this.categoria = categoria.trim();
        this.estado = estado;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getCategoria() { return categoria; }
    public EstadoEquipo getEstado() { return estado; }
    public void setEstado(EstadoEquipo estado) { this.estado = estado; }

    @Override
    public String toString() {
        return id + " - " + nombre + " [" + estado + "]";
    }
}
