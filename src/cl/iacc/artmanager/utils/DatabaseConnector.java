package cl.iacc.artmanager.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase Singleton para gestionar la conexión a la base de datos.
 * Implementa el patrón Singleton para asegurar una única instancia de conexión.
 */
public class DatabaseConnector {

    // Configuración de la conexión
    // NOTA: Usamos localhost porque Java corre fuera del contenedor.
    private static final String URL = "jdbc:mysql://localhost:3306/art_gallery_db";
    private static final String USER = "root"; // Usamos root para simplificar permisos, idealmente usar un usuario específico
    private static final String PASSWORD = "root_password";

    private static Connection connection = null;

    // Constructor privado para evitar instanciación externa
    private DatabaseConnector() { }

    /**
     * Obtiene la instancia única de la conexión.
     * Si la conexión está cerrada o es nula, crea una nueva.
     *
     * @return Connection objeto de conexión a MySQL
     */
    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                // Cargar el driver explícitamente (opcional en versiones nuevas de Java pero recomendado)
                try {
                    Class.forName("com.mysql.cj.jdbc.Driver");
                } catch (ClassNotFoundException e) {
                    System.err.println("Error: Driver MySQL no encontrado. Asegúrate de agregar el .jar a la librería.");
                    e.printStackTrace();
                    return null;
                }

                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Conexión a base de datos exitosa.");
            }
        } catch (SQLException e) {
            System.err.println("Error al conectar con la base de datos: " + e.getMessage());
            e.printStackTrace();
        }
        return connection;
    }
}