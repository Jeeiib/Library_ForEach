package cda.library.controller;

import cda.library.model.Author;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.beans.property.ObjectProperty;
import javafx.event.ActionEvent;
import javafx.beans.property.SimpleObjectProperty;
import cda.library.dao.AuthorDAO;
import cda.library.App;
import java.io.IOException;

public class EditAuthorController {


    private ObjectProperty<Author> author = new SimpleObjectProperty<>();
    private final AuthorDAO authorDAO = new AuthorDAO();

    
        @FXML
        private DatePicker inputBornAt;
    
        @FXML
        private TextField inputFirstName;
    
        @FXML
        private TextField inputLastName;
    
        @FXML
        void goBack(ActionEvent event) throws IOException {
            App.setRoot("authors");
        }
    
        @FXML
        void submit(ActionEvent event) throws IOException {
            Author newAuthor = author.get();
            newAuthor.setFirstname(inputFirstName.getText());
            newAuthor.setLastname(inputLastName.getText());
            newAuthor.setBorn_at(inputBornAt.getValue());
            authorDAO.updateAuthor(author.get());

            App.setRoot("authors");
        }

        @FXML
        public void initialize(){
           author.addListener((observable, oldValue, newAuthor) -> {
            if (newAuthor != null){
                inputFirstName.setText(newAuthor.getFirstname());
                inputLastName.setText(newAuthor.getLastname());
                inputBornAt.setValue(newAuthor.getBorn_at());
            }
           });
        }
    

    public void setAuthor(Author author){
        this.author.set(author);
    }

    @FXML
    private void toggleTheme() {
        App.toggleTheme();
    }
}
