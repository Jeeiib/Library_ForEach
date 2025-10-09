package cda.library.controller;

import java.io.IOException;

import cda.library.App;
import javafx.fxml.FXML;

public class PrimaryController {

    @FXML
    private void switchToSecondary() throws IOException {
        App.setRoot("authors");
    }

    @FXML
    private void switchToBooks() throws IOException {
        App.setRoot("books");
    }

    @FXML
    private void switchToEditors() throws IOException {
        App.setRoot("editors");
    }

    @FXML
    private void switchToClients() throws IOException {
        App.setRoot("clients");
    }

    @FXML
    private void switchToLoans() throws IOException {
        App.setRoot("loans");
    }

    @FXML
    private void toggleTheme() {
        App.toggleTheme();
    }
}
