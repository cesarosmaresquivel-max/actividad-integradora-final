package com.sigeslab.servicio;

import com.sigeslab.modelo.*;
import com.sigeslab.patron.*;
import com.sigeslab.persistencia.RepositorioCSV;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class GestorLaboratorioService {
    private final PoolEquipos poolEquipos;
    private final RepositorioCSV repositorio;
    private final List<Prestamo> prestamos = new ArrayList<>();
    private final List<TicketSoporte> tickets = new ArrayList<>();

    public GestorLaboratorioService(RepositorioCSV repositorio) {
        this.poolEquipos = new PoolEquipos();
        this.repositorio = repositorio;
        inicializarDatos();
    }

    private void inicializarDatos() {
        try {
            List<Equipo> cargados = repositorio.cargarEquipos();
            if (cargados.isEmpty()) {
                poolEquipos.registrarEquipo(new Equipo("EQ-01", "Laptop ASUS TUF Lab-A", "Cómputo", Equipo.EstadoEquipo.DISPONIBLE));
                poolEquipos.registrarEquipo(new Equipo("EQ-02", "Proyector Epson X49", "Audiovisual", Equipo.EstadoEquipo.DISPONIBLE));
                poolEquipos.registrarEquipo(new Equipo("EQ-03", "Switch Cisco 24P", "Redes", Equipo.EstadoEquipo.DISPONIBLE));
                poolEquipos.registrarEquipo(new Equipo("EQ-04", "Kit Arduino Mega", "Electrónica", Equipo.EstadoEquipo.MANTENIMIENTO));
                guardarCambios();
            } else {
                cargados.forEach(poolEquipos::registrarEquipo);
            }
        } catch (IOException e) {
            throw new RuntimeException("Error al inicializar persistencia: " + e.getMessage(), e);
        }
    }

    public void altaEquipo(String id, String nombre, String categoria) {
        poolEquipos.registrarEquipo(new Equipo(id, nombre, categoria, Equipo.EstadoEquipo.DISPONIBLE));
        guardarCambios();
    }

    public Prestamo registrarPrestamo(String idEquipo, String matricula, String nombreAlumno) {
        Equipo equipo = poolEquipos.adquirirEquipo(idEquipo)
                .orElseThrow(() -> new IllegalStateException("El equipo " + idEquipo + " no está disponible o no existe."));
        String folio = "PR-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        Prestamo prestamo = new Prestamo(folio, equipo.getId(), matricula, nombreAlumno);
        prestamos.add(prestamo);
        guardarCambios();
        return prestamo;
    }

    public void devolverEquipo(String folioPrestamo) {
        Prestamo prestamo = prestamos.stream()
                .filter(p -> p.getFolio().equalsIgnoreCase(folioPrestamo) && p.isActivo())
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Folio de préstamo activo no encontrado."));
        poolEquipos.liberarEquipo(prestamo.getIdEquipo());
        prestamo.cerrarPrestamo();
        guardarCambios();
    }

    public TicketSoporte levantarTicket(String tipo, String laboratorio, String descripcion) {
        TicketSoporte ticket = TicketFactory.crearTicket(tipo, laboratorio, descripcion);
        tickets.add(ticket);
        return ticket;
    }

    public void avanzarTicket(String idTicket) {
        tickets.stream()
                .filter(t -> t.getIdTicket().equalsIgnoreCase(idTicket))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Ticket no encontrado."))
                .avanzarEstado();
    }

    public List<Equipo> listarEquipos() { return poolEquipos.obtenerTodos(); }
    public List<Prestamo> listarPrestamos() { return new ArrayList<>(prestamos); }
    public List<TicketSoporte> listarTickets() { return new ArrayList<>(tickets); }

    private void guardarCambios() {
        try {
            repositorio.guardarEquipos(poolEquipos.obtenerTodos());
        } catch (IOException e) {
            throw new RuntimeException("Error guardando datos en CSV", e);
        }
    }
}
