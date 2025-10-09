package cda.library.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import cda.library.model.Loan;

public class LoanDAO {
    private final Connection connection;

    public LoanDAO() {
        this.connection = DatabaseConnection.getConnection();
    }

    public List<Loan> getAllLoans() {
        List<Loan> loans = new ArrayList<>();
        String sql = "SELECT id, book_id, client_id, borrowed_at, due_at, returned_at FROM loan ORDER BY id DESC";
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                loans.add(new Loan(
                    rs.getInt("id"),
                    rs.getInt("book_id"),
                    rs.getInt("client_id"),
                    rs.getDate("borrowed_at").toLocalDate(),
                    rs.getDate("due_at") != null ? rs.getDate("due_at").toLocalDate() : null,
                    rs.getDate("returned_at") != null ? rs.getDate("returned_at").toLocalDate() : null
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving loans: " + e.getMessage());
        }
        return loans;
    }

    public void createLoan(Loan loan) {
        // Basic guard: ensure book is currently available and not already loaned out
        if (!isBookAvailable(loan.getBookId())) {
            System.err.println("Book is not available for loan: id=" + loan.getBookId());
            return;
        }

        String insertSql = "INSERT INTO loan (book_id, client_id, borrowed_at, due_at, returned_at) VALUES (?, ?, ?, ?, NULL)";
        String updateBookSql = "UPDATE books SET isAvailable = 0 WHERE id = ?";
        try (PreparedStatement insert = connection.prepareStatement(insertSql); PreparedStatement updateBook = connection.prepareStatement(updateBookSql)) {
            insert.setInt(1, loan.getBookId());
            insert.setInt(2, loan.getClientId());
            insert.setDate(3, loan.getBorrowedAtDate());
            if (loan.getDueAt() != null) insert.setDate(4, loan.getDueAtDate()); else insert.setNull(4, java.sql.Types.DATE);
            insert.executeUpdate();

            updateBook.setInt(1, loan.getBookId());
            updateBook.executeUpdate();
            System.out.println("Loan created and book marked unavailable");
        } catch (SQLException e) {
            System.err.println("Error creating loan: " + e.getMessage());
        }
    }

    public void returnLoan(int loanId) {
        Integer bookId = getBookIdForLoan(loanId);
        if (bookId == null) {
            System.err.println("No loan found with id: " + loanId);
            return;
        }
        String updateLoanSql = "UPDATE loan SET returned_at = ? WHERE id = ? AND returned_at IS NULL";
        String updateBookSql = "UPDATE books SET isAvailable = 1 WHERE id = ?";
        try (PreparedStatement updateLoan = connection.prepareStatement(updateLoanSql); PreparedStatement updateBook = connection.prepareStatement(updateBookSql)) {
            updateLoan.setDate(1, java.sql.Date.valueOf(LocalDate.now()));
            updateLoan.setInt(2, loanId);
            int rows = updateLoan.executeUpdate();
            if (rows > 0) {
                updateBook.setInt(1, bookId);
                updateBook.executeUpdate();
                System.out.println("Loan returned and book marked available");
            } else {
                System.out.println("Loan already returned or not found");
            }
        } catch (SQLException e) {
            System.err.println("Error returning loan: " + e.getMessage());
        }
    }

    public void deleteLoan(int loanId) {
        // Only allow delete if returned (to avoid desync of book availability)
        String checkSql = "SELECT returned_at FROM loan WHERE id = ?";
        try (PreparedStatement check = connection.prepareStatement(checkSql)) {
            check.setInt(1, loanId);
            try (ResultSet rs = check.executeQuery()) {
                if (rs.next()) {
                    java.sql.Date ret = rs.getDate("returned_at");
                    if (ret == null) {
                        System.err.println("Cannot delete an active loan. Return it first.");
                        return;
                    }
                } else {
                    System.err.println("No loan found with id: " + loanId);
                    return;
                }
            }
        } catch (SQLException e) {
            System.err.println("Error validating loan before delete: " + e.getMessage());
            return;
        }

        String deleteSql = "DELETE FROM loan WHERE id = ?";
        try (PreparedStatement del = connection.prepareStatement(deleteSql)) {
            del.setInt(1, loanId);
            del.executeUpdate();
            System.out.println("Loan deleted");
        } catch (SQLException e) {
            System.err.println("Error deleting loan: " + e.getMessage());
        }
    }

    private boolean isBookAvailable(int bookId) {
        String sql = "SELECT isAvailable FROM books WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getBoolean(1);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error checking book availability: " + e.getMessage());
        }
        return false;
    }

    private Integer getBookIdForLoan(int loanId) {
        String sql = "SELECT book_id FROM loan WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, loanId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error querying book for loan: " + e.getMessage());
        }
        return null;
    }
}

