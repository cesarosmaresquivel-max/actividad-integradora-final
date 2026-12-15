package com.sigeslab;

import com.sigeslab.modelo.*;
import com.sigeslab.persistencia.RepositorioCSV;
import com.sigeslab.servicio.GestorLaboratorioService;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class GestorLaboratorioTest {

    private GestorLaboratorioService servicio;

    @BeforeEach
    void setUp(@TempDir Path tempDir) {
        RepositorioCSV repo = new RepositorioCSV(tempDir.resolve("test_equipos.csv").toString());
        servicio = new GestorLaboratorioService(repo);
    }

    @Test
    @DisplayName("CP-01: Registrar préstamo válido cambia estado del equipo a PRESTADO")
    void testRegistrarPrestamoExitoso() {
        Prestamo p = servicio.registrarPrestamo("EQ-01", "20240123", "Cesar Osmar");
        assertNotNull(p.getFolio());
        assertTrue(p.isActivo());
        Equipo eq = servicio.listarEquipos().stream().filter(e -> e.getId().equals("EQ-01")).findFirst().orElseThrow();
        assertEquals(Equipo.EstadoEquipo.PRESTADO, eq.getEstado());
    }

    @Test
    @DisplayName("CP-02: No permite prestar un equipo que ya está prestado")
    void testPrestamoEquipoNoDisponible() {
        servicio.registrarPrestamo("EQ-01", "20240123", "Alumno Uno");
        assertThrows(IllegalStateException.class, () ->
            servicio.registrarPrestamo("EQ-01", "20240999", "Alumno Dos")
        );
    }

    @Test
    @DisplayName("CP-03: Devolver equipo libera el recurso en el Object Pool")
    void testDevolverEquipo() {
        Prestamo p = servicio.registrarPrestamo("EQ-02", "20240123", "Cesar Osmar");
        servicio.devolverEquipo(p.getFolio());
        assertFalse(p.isActivo());
        Equipo eq = servicio.listarEquipos().stream().filter(e -> e.getId().equals("EQ-02")).findFirst().orElseThrow();
        assertEquals(Equipo.EstadoEquipo.DISPONIBLE, eq.getEstado());
    }

    @Test
    @DisplayName("CP-04: Validación rechaza matrícula con formato inválido")
    void testMatriculaInvalida() {
        assertThrows(IllegalArgumentException.class, () ->
            servicio.registrarPrestamo("EQ-01", "ABC", "Alumno Error")
        );
    }

    @Test
    @DisplayName("CP-05: Simple Factory asigna prioridad CRITICA a incidencias de RED")
    void testCreacionTicketRed() {
        TicketSoporte t = servicio.levantarTicket("RED", "Lab-2", "Sin enlace DHCP en nodo 14");
        assertEquals("CRITICA", t.getPrioridad());
        assertEquals(TicketSoporte.EstadoTicket.ABIERTO, t.getEstado());
        servicio.avanzarTicket(t.getIdTicket());
        assertEquals(TicketSoporte.EstadoTicket.EN_PROCESO, t.getEstado());
    }

    @Test
    @DisplayName("CP-06: Alta de equipo nuevo con datos válidos")
    void testAltaEquipoValido() {
        servicio.altaEquipo("EQ-99", "Osciloscopio Digital", "Electrónica");
        assertTrue(servicio.listarEquipos().stream().anyMatch(e -> e.getId().equals("EQ-99")));
    }

    @Test
    @DisplayName("CP-07: Rechaza alta de equipo con ID duplicado")
    void testAltaEquipoDuplicado() {
        assertThrows(IllegalStateException.class, () ->
            servicio.altaEquipo("EQ-01", "Laptop Duplicada", "Cómputo")
        );
    }

    @Test
    @DisplayName("CP-08: Rechaza ticket con descripción menor a 5 caracteres")
    void testTicketDescripcionCorta() {
        assertThrows(IllegalArgumentException.class, () ->
            servicio.levantarTicket("HARDWARE", "Lab-1", "mal")
        );
    }

    @Test
    @DisplayName("CP-09: Flujo completo de ticket hasta estado RESUELTO")
    void testCicloCompletoTicket() {
        TicketSoporte t = servicio.levantarTicket("SOFTWARE", "Lab-3", "Actualizar JDK 17 en equipo 05");
        servicio.avanzarTicket(t.getIdTicket());
        servicio.avanzarTicket(t.getIdTicket());
        assertEquals(TicketSoporte.EstadoTicket.RESUELTO, t.getEstado());
    }

    @Test
    @DisplayName("CP-10: Rechaza devolución de folio inexistente")
    void testDevolucionFolioInexistente() {
        assertThrows(IllegalArgumentException.class, () ->
            servicio.devolverEquipo("PR-000000")
        );
    }
}
