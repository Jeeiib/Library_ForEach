package cda.library.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import cda.library.model.Editor;
import java.util.ArrayList;
import java.sql.Statement;
import java.sql.SQLException;

public class EditorDAO {
    private Connection connection;

    public EditorDAO() {
        this.connection = DatabaseConnection.getConnection();
    }

    public List<Editor> getAllEditors() {
        List<Editor> editors = new ArrayList<>();
        String sql = "SELECT id, label, created_at FROM editor;";
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                editors.add(new Editor(
                        rs.getInt("id"),
                        rs.getString("label"),
                        rs.getDate("created_at") != null ? rs.getDate("created_at").toLocalDate() : null));
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving editors: " + e.getMessage());
        }
        return editors;
    }

    public void addEditor(Editor editor) {
        String sql = "INSERT INTO editor (label, created_at) VALUES (?, ?);";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, editor.getLabel());
            if (editor.getCreated_at() != null) {
                pstmt.setDate(2, editor.getCreated_at_date());
            } else {
                pstmt.setNull(2, java.sql.Types.DATE);
            }
            pstmt.executeUpdate();
            System.out.println("Editor added successfully");
        } catch (SQLException e) {
            System.err.println("Error adding editor: " + e.getMessage());
        }
    }

    public void createEditor(Editor editor) {
        addEditor(editor);
    }

    public void updateEditor(Editor editor) {
        String sql = "UPDATE editor SET label = ?, created_at = ? WHERE id = ?;";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, editor.getLabel());
            if (editor.getCreated_at() != null) {
                pstmt.setDate(2, editor.getCreated_at_date());
            } else {
                pstmt.setNull(2, java.sql.Types.DATE);
            }
            pstmt.setInt(3, editor.getId());
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Editor updated successfully");
            } else {
                System.out.println("No editor found with id: " + editor.getId());
            }
        } catch (SQLException e) {
            System.err.println("Error updating editor: " + e.getMessage());
        }
    }

    public void deleteEditor(int id) {
        String sql = "DELETE FROM editor WHERE id = ?;";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Editor deleted successfully");
            } else {
                System.out.println("No editor found with id: " + id);
            }
        } catch (SQLException e) {
            System.err.println("Error deleting editor: " + e.getMessage());
        }
    }
}
