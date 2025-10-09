package cda.library.controller;

import cda.library.model.Editor;
import cda.library.dao.EditorDAO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import java.io.IOException;
import cda.library.App;

public class CreateEditorController {

    @FXML
    private TextField inputLabel;

    @FXML
    private DatePicker inputCreatedAt;

    private final EditorDAO editorDAO = new EditorDAO();

    @FXML
    void submit(ActionEvent event) {
        String label = inputLabel.getText().trim();
        
        if (label.isEmpty()) {
            System.out.println("Veuillez remplir tous les champs obligatoires");
            return;
        }
        
        Editor newEditor = new Editor();
        newEditor.setLabel(label);
        
        if (inputCreatedAt.getValue() != null) {
            newEditor.setCreated_at(inputCreatedAt.getValue());
        }
        
        try {
            editorDAO.createEditor(newEditor);
            App.setRoot("editors");
        } catch (Exception e) {
            System.out.println("Erreur lors de la création de l'éditeur: " + e.getMessage());
        }
    }

    @FXML
    private void goBack() throws IOException {
        App.setRoot("editors");
    }

    @FXML
    private void toggleTheme() {
        App.toggleTheme();
    }
}
