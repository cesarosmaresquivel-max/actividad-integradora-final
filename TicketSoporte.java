package com.sigeslab.modelo;

public class TicketSoporte {
    private final String idTicket;
    private final String laboratorio;
    private final String tipoIncidencia;
    private final String prioridad;
    private final String descripcion;
    private EstadoTicket estado;

    public enum EstadoTicket { ABIERTO, EN_PROCESO, RESUELTO }

    public TicketSoporte(String idTicket, String laboratorio, String tipoIncidencia, String prioridad, String descripcion) {
        if (descripcion == null || descripcion.trim().length() < 5) {
            throw new IllegalArgumentException("La descripción del problema debe tener al menos 5 caracteres.");
        }
        this.idTicket = idTicket;
        this.laboratorio = laboratorio;
        this.tipoIncidencia = tipoIncidencia;
        this.prioridad = prioridad;
        this.descripcion = descripcion.trim();
        this.estado = EstadoTicket.ABIERTO;
    }

    public String getIdTicket() { return idTicket; }
    public String getLaboratorio() { return laboratorio; }
    public String getTipoIncidencia() { return tipoIncidencia; }
    public String getPrioridad() { return prioridad; }
    public String getDescripcion() { return descripcion; }
    public EstadoTicket getEstado() { return estado; }

    public void avanzarEstado() {
        if (this.estado == EstadoTicket.ABIERTO) this.estado = EstadoTicket.EN_PROCESO;
        else if (this.estado == EstadoTicket.EN_PROCESO) this.estado = EstadoTicket.RESUELTO;
    }
}
