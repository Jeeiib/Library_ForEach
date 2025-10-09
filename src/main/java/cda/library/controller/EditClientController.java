package cda.library.controller;

import cda.library.model.Client;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.beans.property.ObjectProperty;
import javafx.event.ActionEvent;
import javafx.beans.property.SimpleObjectProperty;
import cda.library.dao.ClientDAO;
import cda.library.App;
import java.io.IOException;

public class EditClientController {

    private ObjectProperty<Client> client = new SimpleObjectProperty<>();
    private final ClientDAO clientDAO = new ClientDAO();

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

    @FXML
    void goBack(ActionEvent event) throws IOException {
        App.setRoot("clients");
    }

    @FXML
    void submit(ActionEvent event) throws IOException {
        Client updatedClient = client.get();
        updatedClient.setFirstname(inputFirstname.getText());
        updatedClient.setLastname(inputLastname.getText());
        updatedClient.setEmail(inputEmail.getText());
        updatedClient.setPhone(inputPhone.getText());
        updatedClient.setCreated_at(inputCreatedAt.getValue());

        clientDAO.updateClient(client.get());

        App.setRoot("clients");
    }

    @FXML
    public void initialize(){
       client.addListener((observable, oldValue, newClient) -> {
        if (newClient != null){
            inputFirstname.setText(newClient.getFirstname());
            inputLastname.setText(newClient.getLastname());
            inputEmail.setText(newClient.getEmail());
            inputPhone.setText(newClient.getPhone());
            inputCreatedAt.setValue(newClient.getCreated_at());
        }
       });
    }

    public void setClient(Client client){
        this.client.set(client);
    }

    @FXML
    private void toggleTheme() {
        App.toggleTheme();
    }
}
