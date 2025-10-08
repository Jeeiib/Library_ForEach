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
import javafx.scene.Node;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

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
        FXMLLoader loader = new FXMLLoader(App.class.getResource("/cda/library/clients.fxml"));
        Parent parent = loader.load();
        Node node = (Node) event.getSource();
        Stage stage = (Stage) node.getScene().getWindow();
        stage.setScene(new Scene(parent));
        stage.show();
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
        
        FXMLLoader loader = new FXMLLoader(App.class.getResource("/cda/library/clients.fxml"));
        Parent parent = loader.load();
        Node node = (Node) event.getSource();
        Stage stage = (Stage) node.getScene().getWindow();
        stage.setScene(new Scene(parent));
        stage.show();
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
}

