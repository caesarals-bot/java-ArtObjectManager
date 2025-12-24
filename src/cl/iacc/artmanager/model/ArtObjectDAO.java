package cl.iacc.artmanager.model;

import cl.iacc.artmanager.utils.DatabaseConnector;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO (Data Access Object) para la entidad ArtObject.
 * Esta clase maneja todas las operaciones SQL (CRUD).
 */
public class ArtObjectDAO {

    /**
     * Obtiene todos los objetos de arte de la base de datos.
     * @return Lista de objetos ArtObject
     */
    public List<ArtObject> getAll() {
        List<ArtObject> artList = new ArrayList<>();
        String query = "SELECT * FROM ObjetosArte";

        try (Connection conn = DatabaseConnector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                ArtObject art = new ArtObject(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("autor"),
                        rs.getDate("fecha_creacion"),
                        rs.getString("estilo_artistico")
                );
                artList.add(art);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener lista de arte: " + e.getMessage());
        }
        return artList;
    }

    /**
     * Inserta un nuevo objeto de arte en la base de datos.
     * @param art Objeto ArtObject a insertar
     * @return true si la inserción fue exitosa
     */
    public boolean add(ArtObject art) {
        String query = "INSERT INTO ObjetosArte (nombre, autor, fecha_creacion, estilo_artistico) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, art.getNombre());
            pstmt.setString(2, art.getAutor());
            // Convertimos java.util.Date a java.sql.Date
            pstmt.setDate(3, new java.sql.Date(art.getFechaCreacion().getTime()));
            pstmt.setString(4, art.getEstiloArtistico());

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Error al agregar arte: " + e.getMessage());
            return false;
        }
    }

    /**
     * Actualiza un objeto de arte existente.
     * @param art Objeto con los nuevos datos (debe incluir ID)
     * @return true si la actualización fue exitosa
     */
    public boolean update(ArtObject art) {
        String query = "UPDATE ObjetosArte SET nombre=?, autor=?, fecha_creacion=?, estilo_artistico=? WHERE id=?";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, art.getNombre());
            pstmt.setString(2, art.getAutor());
            pstmt.setDate(3, new java.sql.Date(art.getFechaCreacion().getTime()));
            pstmt.setString(4, art.getEstiloArtistico());
            pstmt.setInt(5, art.getId());

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar arte: " + e.getMessage());
            return false;
        }
    }

    /**
     * Elimina un objeto de arte por su ID.
     * @param id ID del objeto a eliminar
     * @return true si la eliminación fue exitosa
     */
    public boolean delete(int id) {
        String query = "DELETE FROM ObjetosArte WHERE id=?";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, id);

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Error al eliminar arte: " + e.getMessage());
            return false;
        }
    }
}