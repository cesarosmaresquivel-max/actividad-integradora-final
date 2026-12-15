package com.sigeslab.patron;

import com.sigeslab.modelo.TicketSoporte;
import java.util.concurrent.atomic.AtomicInteger;

public class TicketFactory {
    private static final AtomicInteger contador = new AtomicInteger(100);

    public static TicketSoporte crearTicket(String tipo, String laboratorio, String descripcion) {
        String id = "TCK-" + contador.incrementAndGet();
        return switch (tipo.toUpperCase()) {
            case "HARDWARE" -> new TicketSoporte(id, laboratorio, "Falla de Hardware", "ALTA", descripcion);
            case "RED" -> new TicketSoporte(id, laboratorio, "Conectividad / Red", "CRITICA", descripcion);
            default -> new TicketSoporte(id, laboratorio, "Software / Configuración", "MEDIA", descripcion);
        };
    }
}
