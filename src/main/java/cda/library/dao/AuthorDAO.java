package cda.library.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import cda.library.model.Author;
import java.util.ArrayList;
import java.sql.Statement;
import java.sql.SQLException;

public class AuthorDAO {
    private Connection connection;

    public AuthorDAO() {
        this.connection = DatabaseConnection.getConnection();
    }

    public List<Author> getAllAuthors() {
        List<Author> authors = new ArrayList<>();
        String sql = "SELECT id, lastname, firstname, born_at FROM author;";
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                authors.add(new Author(
                        rs.getInt("id"),
                        rs.getString("lastname"),
                        rs.getString("firstname"),
                        rs.getDate("born_at").toLocalDate()));
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving authors: " + e.getMessage());
        }
        return authors;
    }

    public void addAuthor(Author author) {
        String sql = "INSERT INTO author (lastname, firstname, born_at) VALUES (?, ?, ?);";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, author.getLastname());
            pstmt.setString(2, author.getFirstname());
            pstmt.setDate(3, author.getBorn_at_date());
            pstmt.executeUpdate();
            System.out.println("Author added successfully");
        } catch (SQLException e) {
            System.err.println("Error adding author: " + e.getMessage());
            // TODO: handle exception
        }
    }

    public void createAuthor(Author author) {
        addAuthor(author); // Utilise la méthode existante addAuthor
    }

    public void updateAuthor(Author author) {
        String sql = "UPDATE author SET lastname = ?, firstname = ?, born_at = ? WHERE id = ?;";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, author.getLastname());
            pstmt.setString(2, author.getFirstname());
            pstmt.setDate(3, author.getBorn_at_date());
            pstmt.setInt(4, author.getId());
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Author updated successfully");
            } else {
                System.out.println("No author found with id: " + author.getId());
            }
        } catch (SQLException e) {
            System.err.println("Error updating author: " + e.getMessage());
              // TODO: handle exception
        }
    }

    public void deleteAuthor(int id) {
        String sql = "DELETE FROM author WHERE id = ?;";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Author deleted successfully");
            } else {
                System.out.println("No author found with id: " + id);
            }
        } catch (SQLException e) {
            System.err.println("Error deleting author: " + e.getMessage());
        }
    }
}
