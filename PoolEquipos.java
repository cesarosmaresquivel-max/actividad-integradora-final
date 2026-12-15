package com.sigeslab.patron;

import com.sigeslab.modelo.Equipo;
import com.sigeslab.modelo.Equipo.EstadoEquipo;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PoolEquipos {
    private final List<Equipo> inventario = new ArrayList<>();

    public void registrarEquipo(Equipo equipo) {
        boolean existe = inventario.stream().anyMatch(e -> e.getId().equalsIgnoreCase(equipo.getId()));
        if (existe) {
            throw new IllegalStateException("Ya existe un equipo registrado con el ID: " + equipo.getId());
        }
        inventario.add(equipo);
    }

    public Optional<Equipo> adquirirEquipo(String idEquipo) {
        return inventario.stream()
                .filter(e -> e.getId().equalsIgnoreCase(idEquipo) && e.getEstado() == EstadoEquipo.DISPONIBLE)
                .findFirst()
                .map(e -> {
                    e.setEstado(EstadoEquipo.PRESTADO);
                    return e;
                });
    }

    public boolean liberarEquipo(String idEquipo) {
        return inventario.stream()
                .filter(e -> e.getId().equalsIgnoreCase(idEquipo) && e.getEstado() == EstadoEquipo.PRESTADO)
                .findFirst()
                .map(e -> {
                    e.setEstado(EstadoEquipo.DISPONIBLE);
                    return true;
                })
                .orElse(false);
    }

    public List<Equipo> obtenerTodos() {
        return new ArrayList<>(inventario);
    }
}
