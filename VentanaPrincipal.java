package com.sigeslab.ui;

import com.sigeslab.modelo.*;
import com.sigeslab.persistencia.RepositorioCSV;
import com.sigeslab.servicio.GestorLaboratorioService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VentanaPrincipal extends JFrame {
    private final GestorLaboratorioService servicio;
    private final DefaultTableModel modeloEquipos = new DefaultTableModel(new String[]{"ID", "Nombre", "Categoría", "Estado"}, 0);
    private final DefaultTableModel modeloPrestamos = new DefaultTableModel(new String[]{"Folio", "Equipo", "Matrícula", "Solicitante", "Fecha", "Activo"}, 0);
    private final DefaultTableModel modeloTickets = new DefaultTableModel(new String[]{"ID Ticket", "Lab", "Tipo", "Prioridad", "Estado", "Descripción"}, 0);

    public VentanaPrincipal() {
        this.servicio = new GestorLaboratorioService(new RepositorioCSV("database/sigeslab_datos.csv"));
        setTitle("SIGES-LAB v1.0.0 - Gestión de Laboratorios y Soporte Técnico");
        setSize(860, 540);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("1. Inventario de Equipos", crearPanelInventario());
        tabs.addTab("2. Préstamos y Devoluciones", crearPanelPrestamos());
        tabs.addTab("3. Soporte Técnico (Tickets)", crearPanelTickets());

        add(tabs);
        refrescarTablas();
    }

    private JPanel crearPanelInventario() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField txtId = new JTextField(7);
        JTextField txtNombre = new JTextField(16);
        JComboBox<String> cmbCat = new JComboBox<>(new String[]{"Cómputo", "Redes", "Audiovisual", "Electrónica"});
        JButton btnAgregar = new JButton("Registrar Equipo");

        form.add(new JLabel("ID:")); form.add(txtId);
        form.add(new JLabel("Nombre:")); form.add(txtNombre);
        form.add(new JLabel("Categoría:")); form.add(cmbCat);
        form.add(btnAgregar);

        btnAgregar.addActionListener(e -> {
            try {
                servicio.altaEquipo(txtId.getText(), txtNombre.getText(), (String) cmbCat.getSelectedItem());
                txtId.setText(""); txtNombre.setText("");
                refrescarTablas();
                JOptionPane.showMessageDialog(this, "Equipo registrado correctamente.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
            }
        });

        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(new JTable(modeloEquipos)), BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelPrestamos() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField txtIdEq = new JTextField(7);
        JTextField txtMat = new JTextField(9);
        JTextField txtNom = new JTextField(14);
        JButton btnPrestar = new JButton("Prestar Equipo");
        JButton btnDevolver = new JButton("Devolver por Folio");

        form.add(new JLabel("ID Equipo:")); form.add(txtIdEq);
        form.add(new JLabel("Matrícula:")); form.add(txtMat);
        form.add(new JLabel("Alumno:")); form.add(txtNom);
        form.add(btnPrestar);
        form.add(btnDevolver);

        btnPrestar.addActionListener(e -> {
            try {
                Prestamo p = servicio.registrarPrestamo(txtIdEq.getText(), txtMat.getText(), txtNom.getText());
                txtIdEq.setText(""); txtMat.setText(""); txtNom.setText("");
                refrescarTablas();
                JOptionPane.showMessageDialog(this, "Préstamo autorizado. Folio: " + p.getFolio());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error en Préstamo", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnDevolver.addActionListener(e -> {
            String folio = JOptionPane.showInputDialog(this, "Ingrese el Folio de préstamo (ej. PR-XXXXXX):");
            if (folio != null && !folio.isBlank()) {
                try {
                    servicio.devolverEquipo(folio.trim());
                    refrescarTablas();
                    JOptionPane.showMessageDialog(this, "Equipo devuelto y liberado en el pool.");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(new JTable(modeloPrestamos)), BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelTickets() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JComboBox<String> cmbTipo = new JComboBox<>(new String[]{"HARDWARE", "RED", "SOFTWARE"});
        JTextField txtLab = new JTextField("Lab-Redes-1", 10);
        JTextField txtDesc = new JTextField(20);
        JButton btnCrear = new JButton("Generar Ticket");
        JButton btnAvanzar = new JButton("Avanzar Estado Ticket");

        form.add(new JLabel("Tipo:")); form.add(cmbTipo);
        form.add(new JLabel("Lab:")); form.add(txtLab);
        form.add(new JLabel("Falla:")); form.add(txtDesc);
        form.add(btnCrear);
        form.add(btnAvanzar);

        btnCrear.addActionListener(e -> {
            try {
                TicketSoporte t = servicio.levantarTicket((String) cmbTipo.getSelectedItem(), txtLab.getText(), txtDesc.getText());
                txtDesc.setText("");
                refrescarTablas();
                JOptionPane.showMessageDialog(this, "Ticket creado: " + t.getIdTicket() + " [Prioridad: " + t.getPrioridad() + "]");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
            }
        });

        btnAvanzar.addActionListener(e -> {
            String id = JOptionPane.showInputDialog(this, "Ingrese ID del Ticket (ej. TCK-101):");
            if (id != null && !id.isBlank()) {
                try {
                    servicio.avanzarTicket(id.trim());
                    refrescarTablas();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(new JTable(modeloTickets)), BorderLayout.CENTER);
        return panel;
    }

    private void refrescarTablas() {
        modeloEquipos.setRowCount(0);
        for (Equipo e : servicio.listarEquipos()) {
            modeloEquipos.addRow(new Object[]{e.getId(), e.getNombre(), e.getCategoria(), e.getEstado()});
        }
        modeloPrestamos.setRowCount(0);
        for (Prestamo p : servicio.listarPrestamos()) {
            modeloPrestamos.addRow(new Object[]{p.getFolio(), p.getIdEquipo(), p.getMatriculaUsuario(), p.getNombreUsuario(), p.getFechaPrestamo(), p.isActivo() ? "ACTIVO" : "DEVUELTO"});
        }
        modeloTickets.setRowCount(0);
        for (TicketSoporte t : servicio.listarTickets()) {
            modeloTickets.addRow(new Object[]{t.getIdTicket(), t.getLaboratorio(), t.getTipoIncidencia(), t.getPrioridad(), t.getEstado(), t.getDescripcion()});
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }
}
