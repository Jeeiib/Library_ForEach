package cda.library.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import cda.library.model.Client;
import java.util.ArrayList;
import java.sql.Statement;
import java.sql.SQLException;

public class ClientDAO {
    private Connection connection;

    public ClientDAO() {
        this.connection = DatabaseConnection.getConnection();
    }

    public List<Client> getAllClients() {
        List<Client> clients = new ArrayList<>();
        String sql = "SELECT id, firstname, lastname, email, phone, created_at FROM client;";
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                clients.add(new Client(
                        rs.getInt("id"),
                        rs.getString("firstname"),
                        rs.getString("lastname"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getDate("created_at") != null ? rs.getDate("created_at").toLocalDate() : null));
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving clients: " + e.getMessage());
        }
        return clients;
    }

    public void addClient(Client client) {
        String sql = "INSERT INTO client (firstname, lastname, email, phone, created_at) VALUES (?, ?, ?, ?, ?);";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, client.getFirstname());
            pstmt.setString(2, client.getLastname());
            pstmt.setString(3, client.getEmail());
            pstmt.setString(4, client.getPhone());
            if (client.getCreated_at() != null) {
                pstmt.setDate(5, client.getCreated_at_date());
            } else {
                pstmt.setNull(5, java.sql.Types.DATE);
            }
            pstmt.executeUpdate();
            System.out.println("Client added successfully");
        } catch (SQLException e) {
            System.err.println("Error adding client: " + e.getMessage());
        }
    }

    public void createClient(Client client) {
        addClient(client);
    }

    public void updateClient(Client client) {
        String sql = "UPDATE client SET firstname = ?, lastname = ?, email = ?, phone = ?, created_at = ? WHERE id = ?;";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, client.getFirstname());
            pstmt.setString(2, client.getLastname());
            pstmt.setString(3, client.getEmail());
            pstmt.setString(4, client.getPhone());
            if (client.getCreated_at() != null) {
                pstmt.setDate(5, client.getCreated_at_date());
            } else {
                pstmt.setNull(5, java.sql.Types.DATE);
            }
            pstmt.setInt(6, client.getId());
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Client updated successfully");
            } else {
                System.out.println("No client found with id: " + client.getId());
            }
        } catch (SQLException e) {
            System.err.println("Error updating client: " + e.getMessage());
        }
    }

    public void deleteClient(int id) {
        String sql = "DELETE FROM client WHERE id = ?;";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Client deleted successfully");
            } else {
                System.out.println("No client found with id: " + id);
            }
        } catch (SQLException e) {
            System.err.println("Error deleting client: " + e.getMessage());
        }
    }
}

