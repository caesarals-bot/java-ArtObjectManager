package cl.iacc.artmanager.controller;

import cl.iacc.artmanager.model.ArtObject;
import cl.iacc.artmanager.model.ArtObjectDAO;
import cl.iacc.artmanager.view.MainFrame;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/**
 * Controlador que gestiona la interacción entre la Vista (MainFrame) y el Modelo (ArtObjectDAO).
 * Implementa ActionListener para manejar los eventos de los botones.
 */
public class ArtController implements ActionListener {

    private final MainFrame view;
    private final ArtObjectDAO dao;
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

    public ArtController(MainFrame view, ArtObjectDAO dao) {
        this.view = view;
        this.dao = dao;

        // Asignar listeners a los botones
        this.view.getBtnAgregar().addActionListener(this);
        this.view.getBtnActualizar().addActionListener(this);
        this.view.getBtnEliminar().addActionListener(this);
        this.view.getBtnLimpiar().addActionListener(this);

        // Listener para la tabla (seleccionar fila al hacer clic)
        this.view.getTable().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                seleccionarFila();
            }
        });

        // Cargar datos iniciales
        cargarTabla();
    }

    /**
     * Método principal para iniciar la aplicación.
     */
    public void iniciar() {
        view.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == view.getBtnAgregar()) {
            agregarArte();
        } else if (e.getSource() == view.getBtnActualizar()) {
            actualizarArte();
        } else if (e.getSource() == view.getBtnEliminar()) {
            eliminarArte();
        } else if (e.getSource() == view.getBtnLimpiar()) {
            limpiarFormulario();
        }
    }

    private void cargarTabla() {
        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0); // Limpiar tabla actual

        List<ArtObject> lista = dao.getAll();
        for (ArtObject art : lista) {
            Object[] fila = {
                    art.getId(),
                    art.getNombre(),
                    art.getAutor(),
                    dateFormat.format(art.getFechaCreacion()),
                    art.getEstiloArtistico()
            };
            model.addRow(fila);
        }
    }

    private void agregarArte() {
        try {
            ArtObject art = leerFormulario();
            if (dao.add(art)) {
                JOptionPane.showMessageDialog(view, "Obra agregada correctamente.");
                cargarTabla();
                limpiarFormulario();
            } else {
                JOptionPane.showMessageDialog(view, "Error al agregar la obra.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Datos inválidos: " + e.getMessage(), "Advertencia", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void actualizarArte() {
        try {
            String idStr = view.getTxtId().getText();
            if (idStr.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Seleccione una obra de la tabla para editar.");
                return;
            }

            ArtObject art = leerFormulario();
            art.setId(Integer.parseInt(idStr)); // Asignar el ID existente

            if (dao.update(art)) {
                JOptionPane.showMessageDialog(view, "Obra actualizada correctamente.");
                cargarTabla();
                limpiarFormulario();
            } else {
                JOptionPane.showMessageDialog(view, "Error al actualizar.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Error en los datos: " + e.getMessage());
        }
    }

    private void eliminarArte() {
        String idStr = view.getTxtId().getText();
        if (idStr.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Seleccione una obra para eliminar.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(view, "¿Está seguro de eliminar esta obra?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            int id = Integer.parseInt(idStr);
            if (dao.delete(id)) {
                JOptionPane.showMessageDialog(view, "Obra eliminada.");
                cargarTabla();
                limpiarFormulario();
            } else {
                JOptionPane.showMessageDialog(view, "Error al eliminar.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void seleccionarFila() {
        int fila = view.getTable().getSelectedRow();
        if (fila >= 0) {
            view.getTxtId().setText(view.getTable().getValueAt(fila, 0).toString());
            view.getTxtNombre().setText(view.getTable().getValueAt(fila, 1).toString());
            view.getTxtAutor().setText(view.getTable().getValueAt(fila, 2).toString());
            view.getTxtFecha().setText(view.getTable().getValueAt(fila, 3).toString());
            view.getTxtEstilo().setText(view.getTable().getValueAt(fila, 4).toString());
        }
    }

    private void limpiarFormulario() {
        view.getTxtId().setText("");
        view.getTxtNombre().setText("");
        view.getTxtAutor().setText("");
        view.getTxtFecha().setText("");
        view.getTxtEstilo().setText("");
        view.getTable().clearSelection();
    }

    private ArtObject leerFormulario() throws ParseException {
        String nombre = view.getTxtNombre().getText();
        String autor = view.getTxtAutor().getText();
        String fechaStr = view.getTxtFecha().getText();
        String estilo = view.getTxtEstilo().getText();

        if (nombre.isEmpty() || autor.isEmpty() || fechaStr.isEmpty()) {
            throw new IllegalArgumentException("Todos los campos son obligatorios.");
        }

        Date fecha = dateFormat.parse(fechaStr);
        return new ArtObject(nombre, autor, fecha, estilo);
    }
}