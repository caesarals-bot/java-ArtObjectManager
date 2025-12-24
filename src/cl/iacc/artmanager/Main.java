package cl.iacc.artmanager;

import cl.iacc.artmanager.controller.ArtController;
import cl.iacc.artmanager.model.ArtObjectDAO;
import cl.iacc.artmanager.view.MainFrame;

import javax.swing.*;

/**
 * Clase principal de la aplicación.
 * Punto de entrada (Entry Point).
 */
public class Main {
    public static void main(String[] args) {
        // Ejecutar en el hilo de eventos de Swing (Best Practice)
        SwingUtilities.invokeLater(() -> {
            try {
                // 1. Instanciar el Modelo (DAO)
                ArtObjectDAO dao = new ArtObjectDAO();

                // 2. Instanciar la Vista
                MainFrame view = new MainFrame();

                // 3. Instanciar el Controlador (uniendo Modelo y Vista)
                ArtController controller = new ArtController(view, dao);

                // 4. Iniciar la aplicación
                controller.iniciar();

            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error fatal al iniciar: " + e.getMessage());
            }
        });
    }
}