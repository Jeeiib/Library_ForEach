package cda.library.model;

import java.time.LocalDate;
import java.sql.Date;

public class Loan {
    private int id;
    private int bookId;
    private int clientId;
    private LocalDate borrowedAt;
    private LocalDate dueAt;
    private LocalDate returnedAt; // nullable

    public Loan() {}

    public Loan(int id, int bookId, int clientId, LocalDate borrowedAt, LocalDate dueAt, LocalDate returnedAt) {
        this.id = id;
        this.bookId = bookId;
        this.clientId = clientId;
        this.borrowedAt = borrowedAt;
        this.dueAt = dueAt;
        this.returnedAt = returnedAt;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getBookId() { return bookId; }
    public void setBookId(int bookId) { this.bookId = bookId; }

    public int getClientId() { return clientId; }
    public void setClientId(int clientId) { this.clientId = clientId; }

    public LocalDate getBorrowedAt() { return borrowedAt; }
    public void setBorrowedAt(LocalDate borrowedAt) { this.borrowedAt = borrowedAt; }

    public LocalDate getDueAt() { return dueAt; }
    public void setDueAt(LocalDate dueAt) { this.dueAt = dueAt; }

    public LocalDate getReturnedAt() { return returnedAt; }
    public void setReturnedAt(LocalDate returnedAt) { this.returnedAt = returnedAt; }

    // JDBC helpers
    public Date getBorrowedAtDate() { return borrowedAt != null ? Date.valueOf(borrowedAt) : null; }
    public Date getDueAtDate() { return dueAt != null ? Date.valueOf(dueAt) : null; }
    public Date getReturnedAtDate() { return returnedAt != null ? Date.valueOf(returnedAt) : null; }
}

