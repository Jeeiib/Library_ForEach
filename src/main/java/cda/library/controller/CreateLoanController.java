package cda.library.controller;

import cda.library.dao.BookDAO;
import cda.library.dao.ClientDAO;
import cda.library.dao.LoanDAO;
import cda.library.model.Book;
import cda.library.model.Client;
import cda.library.model.Loan;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import java.io.IOException;
import java.time.LocalDate;
import cda.library.App;

public class CreateLoanController {

    @FXML
    private ComboBox<Client> inputClient;

    @FXML
    private ComboBox<Book> inputBook;

    @FXML
    private DatePicker inputBorrowedAt;

    @FXML
    private DatePicker inputDueAt;

    private final ClientDAO clientDAO = new ClientDAO();
    private final BookDAO bookDAO = new BookDAO();
    private final LoanDAO loanDAO = new LoanDAO();

    @FXML
    public void initialize() {
        ObservableList<Client> clients = FXCollections.observableArrayList(clientDAO.getAllClients());
        inputClient.setItems(clients);
        inputClient.setCellFactory(listView -> new javafx.scene.control.ListCell<>() {
            @Override
            protected void updateItem(Client c, boolean empty) {
                super.updateItem(c, empty);
                setText(empty || c == null ? null : (c.getFirstname() + " " + c.getLastname()));
            }
        });
        inputClient.setButtonCell(new javafx.scene.control.ListCell<>() {
            @Override
            protected void updateItem(Client c, boolean empty) {
                super.updateItem(c, empty);
                setText(empty || c == null ? null : (c.getFirstname() + " " + c.getLastname()));
            }
        });

        ObservableList<Book> books = FXCollections.observableArrayList(bookDAO.getAvailableBooks());
        inputBook.setItems(books);
        inputBook.setCellFactory(listView -> new javafx.scene.control.ListCell<>() {
            @Override
            protected void updateItem(Book b, boolean empty) {
                super.updateItem(b, empty);
                setText(empty || b == null ? null : ("#" + b.getId() + " - " + b.getTitle()));
            }
        });
        inputBook.setButtonCell(new javafx.scene.control.ListCell<>() {
            @Override
            protected void updateItem(Book b, boolean empty) {
                super.updateItem(b, empty);
                setText(empty || b == null ? null : ("#" + b.getId() + " - " + b.getTitle()));
            }
        });

        inputBorrowedAt.setValue(LocalDate.now());
    }

    @FXML
    void submit(ActionEvent event) throws IOException {
        Client client = inputClient.getValue();
        Book book = inputBook.getValue();
        if (client == null || book == null) {
            System.out.println("Veuillez sélectionner un client et un livre disponible.");
            return;
        }

        Loan loan = new Loan();
        loan.setClientId(client.getId());
        loan.setBookId(book.getId());
        loan.setBorrowedAt(inputBorrowedAt.getValue() != null ? inputBorrowedAt.getValue() : LocalDate.now());
        if (inputDueAt.getValue() != null) loan.setDueAt(inputDueAt.getValue());

        loanDAO.createLoan(loan);
        App.setRoot("loans");
    }

    @FXML
    private void goBack() throws IOException {
        App.setRoot("loans");
    }

    @FXML
    private void toggleTheme() {
        App.toggleTheme();
    }
}
