package cda.library.controller;

import cda.library.model.Author;
import cda.library.dao.AuthorDAO;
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




public class AuthorController {

    @FXML
    private TableView<Author> authorsTable;

    @FXML
    private TableColumn<Author, Integer> colId;

    @FXML
    private TableColumn<Author, String> colLastName;

    @FXML
    private TableColumn<Author, String> colFirstName;

    @FXML
    private TableColumn<Author, LocalDate> colBornAt;

    @FXML
    private TableColumn<Author, Void> colActions;

    
    @FXML
    private Button addAuthorButton;

    private final ObservableList<Author> authorList = FXCollections.observableArrayList();
    private final AuthorDAO authorDAO = new AuthorDAO();

    @FXML
    public void initialize() {
        System.out.println("AuthorController initialized");
        System.out.println("addAuthorButton: " + (addAuthorButton != null ? "Found" : "NULL"));
        
        colId.setCellValueFactory(cell -> new SimpleObjectProperty<Integer>(cell.getValue().getId()));
        colLastName.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getLastname()));
        colFirstName.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getFirstname()));
        colBornAt.setCellValueFactory(cell -> new SimpleObjectProperty<LocalDate>(cell.getValue().getBorn_at()));

        colActions.setCellFactory(cell -> new TableCell<Author, Void>(){
            private final Button buttonEdit = new Button("Edit");
            private final Button buttonDelete = new Button("Delete");
            private final HBox box = new HBox(10, buttonEdit, buttonDelete);
            {
                buttonEdit.setOnAction(event -> {
                    int index = getIndex();
                    Author authorToEdit = authorsTable.getItems().get(index);
                    try {
                         FXMLLoader loader = new FXMLLoader(App.class.getResource("/cda/library/edit-author.fxml"));
                        Parent parent = loader.load();

                        EditAuthorController editAuthorController = loader.getController();
                        editAuthorController.setAuthor(authorToEdit);
                        Node node = (Node) event.getSource();
                        Stage stage = (Stage) node.getScene().getWindow();
                        stage.setScene(new Scene(parent));
                        stage.show();
                    } catch (IOException e) {
                        System.out.println(e.getCause());
                        System.err.println("Error while creating the edit button" + e.getMessage());
                    }
                });

                buttonDelete.setOnAction(event -> {
                    int index = getIndex();
                    Author authorToDelete = authorsTable.getItems().get(index);
                    authorDAO.deleteAuthor(authorToDelete.getId());
                    loadAuthors();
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
        
        loadAuthors();
    }

    private void loadAuthors(){
        authorList.setAll(authorDAO.getAllAuthors());
        authorsTable.setItems(authorList);
    }

        @FXML
        private void switchToCreate() throws IOException {
            System.out.println("switchToCreate called!");
            App.setRoot("create-author");
        }

        @FXML
        private void goBackToMenu() throws IOException {
            App.setRoot("primary");
        }

}


