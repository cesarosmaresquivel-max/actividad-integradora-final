package com.sigeslab.persistencia;

import com.sigeslab.modelo.Equipo;
import com.sigeslab.modelo.Equipo.EstadoEquipo;
import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class RepositorioCSV {
    private final Path rutaArchivo;

    public RepositorioCSV(String ruta) {
        this.rutaArchivo = Paths.get(ruta);
    }

    public void guardarEquipos(List<Equipo> equipos) throws IOException {
        if (rutaArchivo.getParent() != null) {
            Files.createDirectories(rutaArchivo.getParent());
        }
        try (BufferedWriter writer = Files.newBufferedWriter(rutaArchivo)) {
            writer.write("ID,NOMBRE,CATEGORIA,ESTADO\n");
            for (Equipo e : equipos) {
                writer.write(String.format("%s,%s,%s,%s\n",
                        e.getId(), e.getNombre().replace(",", " "), e.getCategoria(), e.getEstado()));
            }
        }
    }

    public List<Equipo> cargarEquipos() throws IOException {
        List<Equipo> lista = new ArrayList<>();
        if (!Files.exists(rutaArchivo)) {
            return lista;
        }
        List<String> lineas = Files.readAllLines(rutaArchivo);
        for (int i = 1; i < lineas.size(); i++) {
            String[] p = lineas.get(i).split(",");
            if (p.length == 4) {
                lista.add(new Equipo(p[0], p[1], p[2], EstadoEquipo.valueOf(p[3])));
            }
        }
        return lista;
    }
}
