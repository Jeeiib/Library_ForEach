package cda.library.controller;

import cda.library.model.Editor;
import cda.library.dao.EditorDAO;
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

public class EditorController {

    @FXML
    private TableView<Editor> editorsTable;

    @FXML
    private TableColumn<Editor, Integer> colId;

    @FXML
    private TableColumn<Editor, String> colLabel;

    @FXML
    private TableColumn<Editor, LocalDate> colCreatedAt;

    @FXML
    private TableColumn<Editor, Void> colActions;

    @FXML
    private Button addEditorButton;

    private final ObservableList<Editor> editorList = FXCollections.observableArrayList();
    private final EditorDAO editorDAO = new EditorDAO();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(cell -> new SimpleObjectProperty<Integer>(cell.getValue().getId()));
        colLabel.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getLabel()));
        colCreatedAt.setCellValueFactory(cell -> new SimpleObjectProperty<LocalDate>(cell.getValue().getCreated_at()));

        colActions.setCellFactory(cell -> new TableCell<Editor, Void>(){
            private final Button buttonEdit = new Button("Edit");
            private final Button buttonDelete = new Button("Delete");
            private final HBox box = new HBox(10, buttonEdit, buttonDelete);
            {
                buttonEdit.setOnAction(event -> {
                    int index = getIndex();
                    Editor editorToEdit = editorsTable.getItems().get(index);
                    try {
                         FXMLLoader loader = new FXMLLoader(App.class.getResource("/cda/library/edit-editor.fxml"));
                        Parent parent = loader.load();

                        EditEditorController editEditorController = loader.getController();
                        editEditorController.setEditor(editorToEdit);
                        Node node = (Node) event.getSource();
                        Stage stage = (Stage) node.getScene().getWindow();
                        stage.setScene(new Scene(parent));
                        stage.show();
                    } catch (IOException e) {
                        System.err.println("Error while creating the edit button" + e.getMessage());
                    }
                });

                buttonDelete.setOnAction(event -> {
                    int index = getIndex();
                    Editor editorToDelete = editorsTable.getItems().get(index);
                    editorDAO.deleteEditor(editorToDelete.getId());
                    loadEditors();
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
        
        loadEditors();
    }

    private void loadEditors(){
        editorList.setAll(editorDAO.getAllEditors());
        editorsTable.setItems(editorList);
    }

        @FXML
        private void switchToCreate() throws IOException {
            App.setRoot("create-editor");
        }

        @FXML
        private void goBackToMenu() throws IOException {
            App.setRoot("primary");
        }

}
