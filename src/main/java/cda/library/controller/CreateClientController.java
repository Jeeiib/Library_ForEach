package cda.library.controller;

import cda.library.model.Client;
import cda.library.dao.ClientDAO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import java.io.IOException;
import cda.library.App;

public class CreateClientController {

    @FXML
    private TextField inputFirstname;

    @FXML
    private TextField inputLastname;

    @FXML
    private TextField inputEmail;

    @FXML
    private TextField inputPhone;

    @FXML
    private DatePicker inputCreatedAt;

    private final ClientDAO clientDAO = new ClientDAO();

    @FXML
    void submit(ActionEvent event) {
        String firstname = inputFirstname.getText().trim();
        String lastname = inputLastname.getText().trim();
        String email = inputEmail.getText().trim();
        String phone = inputPhone.getText().trim();
        
        if (firstname.isEmpty() || lastname.isEmpty()) {
            System.out.println("Veuillez remplir tous les champs obligatoires");
            return;
        }
        
        Client newClient = new Client();
        newClient.setFirstname(firstname);
        newClient.setLastname(lastname);
        newClient.setEmail(email);
        newClient.setPhone(phone);
        
        if (inputCreatedAt.getValue() != null) {
            newClient.setCreated_at(inputCreatedAt.getValue());
        }
        
        try {
            clientDAO.createClient(newClient);
            App.setRoot("clients");
        } catch (Exception e) {
            System.out.println("Erreur lors de la création du client: " + e.getMessage());
        }
    }

    @FXML
    private void goBack() throws IOException {
        App.setRoot("clients");
    }

    @FXML
    private void toggleTheme() {
        App.toggleTheme();
    }
}
