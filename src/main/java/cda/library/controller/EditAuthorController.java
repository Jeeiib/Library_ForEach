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
import javafx.scene.Node;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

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
            FXMLLoader loader = new FXMLLoader(App.class.getResource("/cda/library/authors.fxml"));
            Parent parent = loader.load();
            Node node = (Node) event.getSource();
            Stage stage = (Stage) node.getScene().getWindow();
            stage.setScene(new Scene(parent));
            stage.show();
        }
    
        @FXML
        void submit(ActionEvent event) throws IOException {
            Author newAuthor = author.get();
            newAuthor.setFirstname(inputFirstName.getText());
            newAuthor.setLastname(inputLastName.getText());
            newAuthor.setBorn_at(inputBornAt.getValue());
            authorDAO.updateAuthor(author.get());
            
            FXMLLoader loader = new FXMLLoader(App.class.getResource("/cda/library/authors.fxml"));
            Parent parent = loader.load();
            Node node = (Node) event.getSource();
            Stage stage = (Stage) node.getScene().getWindow();
            stage.setScene(new Scene(parent));
            stage.show();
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
}