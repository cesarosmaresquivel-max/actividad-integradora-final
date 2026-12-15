package com.sigeslab.modelo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Prestamo {
    private final String folio;
    private final String idEquipo;
    private final String matriculaUsuario;
    private final String nombreUsuario;
    private final String fechaPrestamo;
    private boolean activo;

    public Prestamo(String folio, String idEquipo, String matriculaUsuario, String nombreUsuario) {
        if (matriculaUsuario == null || !matriculaUsuario.matches("\\d{6,10}")) {
            throw new IllegalArgumentException("La matrícula debe contener entre 6 y 10 dígitos numéricos.");
        }
        if (nombreUsuario == null || nombreUsuario.isBlank()) {
            throw new IllegalArgumentException("El nombre del solicitante es obligatorio.");
        }
        this.folio = folio;
        this.idEquipo = idEquipo;
        this.matriculaUsuario = matriculaUsuario;
        this.nombreUsuario = nombreUsuario.trim();
        this.fechaPrestamo = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        this.activo = true;
    }

    public String getFolio() { return folio; }
    public String getIdEquipo() { return idEquipo; }
    public String getMatriculaUsuario() { return matriculaUsuario; }
    public String getNombreUsuario() { return nombreUsuario; }
    public String getFechaPrestamo() { return fechaPrestamo; }
    public boolean isActivo() { return activo; }
    public void cerrarPrestamo() { this.activo = false; }
}
