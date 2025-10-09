package cda.library.controller;

import cda.library.model.Editor;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.beans.property.ObjectProperty;
import javafx.event.ActionEvent;
import javafx.beans.property.SimpleObjectProperty;
import cda.library.dao.EditorDAO;
import cda.library.App;
import java.io.IOException;

public class EditEditorController {

    private ObjectProperty<Editor> editor = new SimpleObjectProperty<>();
    private final EditorDAO editorDAO = new EditorDAO();

    @FXML
    private TextField inputLabel;

    @FXML
    private DatePicker inputCreatedAt;

    @FXML
    void goBack(ActionEvent event) throws IOException {
        App.setRoot("editors");
    }

    @FXML
    void submit(ActionEvent event) throws IOException {
        Editor updatedEditor = editor.get();
        updatedEditor.setLabel(inputLabel.getText());
        updatedEditor.setCreated_at(inputCreatedAt.getValue());

        editorDAO.updateEditor(editor.get());

        App.setRoot("editors");
    }

    @FXML
    public void initialize(){
       editor.addListener((observable, oldValue, newEditor) -> {
        if (newEditor != null){
            inputLabel.setText(newEditor.getLabel());
            inputCreatedAt.setValue(newEditor.getCreated_at());
        }
       });
    }

    public void setEditor(Editor editor){
        this.editor.set(editor);
    }

    @FXML
    private void toggleTheme() {
        App.toggleTheme();
    }
}
