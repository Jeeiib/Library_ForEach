package cda.library.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import cda.library.model.Book;
import java.util.ArrayList;
import java.sql.Statement;
import java.sql.SQLException;

public class BookDAO {
    private Connection connection;

    public BookDAO() {
        this.connection = DatabaseConnection.getConnection();
    }

    public List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT id, title, release_date, isAvailable, author, editor FROM books;";
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                books.add(new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getDate("release_date").toLocalDate(),
                        rs.getBoolean("isAvailable"),
                        rs.getInt("author"),
                        rs.getInt("editor")));
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving books: " + e.getMessage());
        }
        return books;
    }

    public List<Book> getAvailableBooks() {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT id, title, release_date, isAvailable, author, editor FROM books WHERE isAvailable = 1;";
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                books.add(new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getDate("release_date") != null ? rs.getDate("release_date").toLocalDate() : null,
                        rs.getBoolean("isAvailable"),
                        rs.getInt("author"),
                        rs.getInt("editor")));
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving available books: " + e.getMessage());
        }
        return books;
    }

    public void addBook(Book book) {
        String sql = "INSERT INTO books (title, release_date, isAvailable, author, editor) VALUES (?, ?, ?, ?, ?);";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, book.getTitle());
            pstmt.setDate(2, book.getRelease_date_date());
            pstmt.setBoolean(3, book.getIsAvailable());
            pstmt.setInt(4, book.getAuthor());
            pstmt.setInt(5, book.getEditor());
            pstmt.executeUpdate();
            System.out.println("Book added successfully");
        } catch (SQLException e) {
            System.err.println("Error adding book: " + e.getMessage());
        }
    }

    public void createBook(Book book) {
        addBook(book);
    }

    public void updateBook(Book book) {
        String sql = "UPDATE books SET title = ?, release_date = ?, isAvailable = ?, author = ?, editor = ? WHERE id = ?;";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, book.getTitle());
            pstmt.setDate(2, book.getRelease_date_date());
            pstmt.setBoolean(3, book.getIsAvailable());
            pstmt.setInt(4, book.getAuthor());
            pstmt.setInt(5, book.getEditor());
            pstmt.setInt(6, book.getId());
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Book updated successfully");
            } else {
                System.out.println("No book found with id: " + book.getId());
            }
        } catch (SQLException e) {
            System.err.println("Error updating book: " + e.getMessage());
        }
    }

    public void deleteBook(int id) {
        String sql = "DELETE FROM books WHERE id = ?;";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Book deleted successfully");
            } else {
                System.out.println("No book found with id: " + id);
            }
        } catch (SQLException e) {
            System.err.println("Error deleting book: " + e.getMessage());
        }
    }
}
