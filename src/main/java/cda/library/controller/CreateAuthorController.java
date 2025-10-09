package cda.library.controller;

import cda.library.model.Author;
import cda.library.dao.AuthorDAO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import java.io.IOException;
import cda.library.App;

public class CreateAuthorController {

    @FXML
    private DatePicker inputBornAt;

    @FXML
    private TextField inputFirstName;

    @FXML
    private TextField inputLastName;

    private final AuthorDAO authorDAO = new AuthorDAO();

    @FXML
    void submit(ActionEvent event) {
        // Récupérer les valeurs des champs
        String firstName = inputFirstName.getText().trim();
        String lastName = inputLastName.getText().trim();
        
        // Vérifier que les champs ne sont pas vides
        if (firstName.isEmpty() || lastName.isEmpty()) {
            // TODO: Afficher un message d'erreur à l'utilisateur
            System.out.println("Veuillez remplir tous les champs");
            return;
        }
        
        // Créer un nouvel auteur
        Author newAuthor = new Author();
        newAuthor.setFirstname(firstName);
        newAuthor.setLastname(lastName);
        
        // Ajouter la date de naissance si sélectionnée
        if (inputBornAt.getValue() != null) {
            newAuthor.setBorn_at(inputBornAt.getValue());
        }
        
        try {
            // Sauvegarder l'auteur dans la base de données
            authorDAO.createAuthor(newAuthor);
            
            // Retourner à la liste des auteurs
            App.setRoot("authors");
            
        } catch (Exception e) {
            System.out.println("Erreur lors de la création de l'auteur: " + e.getMessage());
        }
    }

    @FXML
    private void goBack() throws IOException {
        App.setRoot("authors");
    }

    @FXML
    private void toggleTheme() {
        App.toggleTheme();
    }
}
