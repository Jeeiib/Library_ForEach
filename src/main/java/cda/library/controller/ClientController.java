package cda.library.controller;

import cda.library.model.Client;
import cda.library.dao.ClientDAO;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import java.time.LocalDate;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.io.IOException;
import cda.library.App;
import javafx.scene.control.TableCell;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.scene.Scene;


public class ClientController {


    @FXML
    private TableView<Client> clientsTable;

    @FXML
    private TableColumn<Client, Integer> colId;

    @FXML
    private TableColumn<Client, String> colFirstname;

    @FXML
    private TableColumn<Client, String> colLastname;

    @FXML
    private TableColumn<Client, String> colEmail;

    @FXML
    private TableColumn<Client, String> colPhone;

    @FXML
    private TableColumn<Client, LocalDate> colCreatedAt;

    @FXML
    private TableColumn<Client, Void> colActions;

    @FXML
    private Button addClientButton;

    private final ObservableList<Client> clientList = FXCollections.observableArrayList();
    private final ClientDAO clientDAO = new ClientDAO();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(cell -> new SimpleObjectProperty<Integer>(cell.getValue().getId()));
        colFirstname.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getFirstname()));
        colLastname.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getLastname()));
        colEmail.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getEmail()));
        colEmail.setCellFactory(col -> new TableCell<Client, String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setTooltip(null);
                } else {
                    String full = item;
                    String shown = full;
                    if (cda.library.App.isSmall() && full.length() > 26) {
                        shown = full.substring(0, 23) + "…";
                    }
                    setText(shown);
                    if (!shown.equals(full)) {
                        javafx.scene.control.Tooltip tip = new javafx.scene.control.Tooltip(full);
                        setTooltip(tip);
                    } else {
                        setTooltip(null);
                    }
                }
            }
        });
        colPhone.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getPhone()));
        colCreatedAt.setCellValueFactory(cell -> new SimpleObjectProperty<LocalDate>(cell.getValue().getCreated_at()));

        colActions.setCellFactory(cell -> new TableCell<Client, Void>(){
            private final Button buttonEdit = new Button("Edit");
            private final Button buttonDelete = new Button("Delete");
            private final HBox box = new HBox(10, buttonEdit, buttonDelete);
            {
                buttonEdit.getStyleClass().add("action-button");
                buttonDelete.getStyleClass().addAll("action-button", "action-button-delete");
                buttonEdit.setOnAction(event -> {
                    int index = getIndex();
                    Client clientToEdit = clientsTable.getItems().get(index);
                    try {
                        FXMLLoader loader = App.setRootWithController("edit-client");
                        EditClientController editClientController = loader.getController();
                        editClientController.setClient(clientToEdit);
                    } catch (IOException e) {
                        System.err.println("Error while creating the edit button" + e.getMessage());
                    }
                });

                buttonDelete.setOnAction(event -> {
                    int index = getIndex();
                    Client clientToDelete = clientsTable.getItems().get(index);
                    clientDAO.deleteClient(clientToDelete.getId());
                    loadClients();
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty){
                super.updateItem(item, empty);
                if (empty){
                    setGraphic(null);
                } else {
                    setGraphic(box);
                }
        }
    });
        
        loadClients();
    }

    private void loadClients(){
        clientList.setAll(clientDAO.getAllClients());
        clientsTable.setItems(clientList);
    }

        @FXML
        private void switchToCreate() throws IOException {
            App.setRoot("create-client");
        }

        @FXML
        private void goBackToMenu() throws IOException {
            App.setRoot("primary");
        }

        @FXML
        private void toggleTheme() {
            App.toggleTheme();
        }
}
