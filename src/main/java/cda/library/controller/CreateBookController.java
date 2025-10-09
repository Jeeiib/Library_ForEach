package cda.library.controller;

import cda.library.model.Book;
import cda.library.model.Author;
import cda.library.model.Editor;
import cda.library.dao.BookDAO;
import cda.library.dao.AuthorDAO;
import cda.library.dao.EditorDAO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.io.IOException;
import cda.library.App;

public class CreateBookController {

    @FXML
    private TextField inputTitle;

    @FXML
    private DatePicker inputReleaseDate;

    @FXML
    private CheckBox inputIsAvailable;

    @FXML
    private ComboBox<Author> inputAuthor;

    @FXML
    private ComboBox<Editor> inputEditor;

    private final BookDAO bookDAO = new BookDAO();
    private final AuthorDAO authorDAO = new AuthorDAO();
    private final EditorDAO editorDAO = new EditorDAO();

    @FXML
    public void initialize() {
        ObservableList<Author> authors = FXCollections.observableArrayList(authorDAO.getAllAuthors());
        inputAuthor.setItems(authors);
        
        inputAuthor.setCellFactory(listView -> new javafx.scene.control.ListCell<Author>() {
            @Override
            protected void updateItem(Author author, boolean empty) {
                super.updateItem(author, empty);
                if (empty || author == null) {
                    setText(null);
                } else {
                    setText(author.getFirstname() + " " + author.getLastname());
                }
            }
        });
        
        inputAuthor.setButtonCell(new javafx.scene.control.ListCell<Author>() {
            @Override
            protected void updateItem(Author author, boolean empty) {
                super.updateItem(author, empty);
                if (empty || author == null) {
                    setText(null);
                } else {
                    setText(author.getFirstname() + " " + author.getLastname());
                }
            }
        });

        ObservableList<Editor> editors = FXCollections.observableArrayList(editorDAO.getAllEditors());
        inputEditor.setItems(editors);
        
        inputEditor.setCellFactory(listView -> new javafx.scene.control.ListCell<Editor>() {
            @Override
            protected void updateItem(Editor editor, boolean empty) {
                super.updateItem(editor, empty);
                if (empty || editor == null) {
                    setText(null);
                } else {
                    setText(editor.getLabel());
                }
            }
        });
        
        inputEditor.setButtonCell(new javafx.scene.control.ListCell<Editor>() {
            @Override
            protected void updateItem(Editor editor, boolean empty) {
                super.updateItem(editor, empty);
                if (empty || editor == null) {
                    setText(null);
                } else {
                    setText(editor.getLabel());
                }
            }
        });
    }

    @FXML
    void submit(ActionEvent event) {
        String title = inputTitle.getText().trim();
        Author selectedAuthor = inputAuthor.getValue();
        Editor selectedEditor = inputEditor.getValue();
        
        if (title.isEmpty() || selectedAuthor == null || selectedEditor == null) {
            System.out.println("Veuillez remplir tous les champs obligatoires");
            return;
        }
        
        Book newBook = new Book();
        newBook.setTitle(title);
        newBook.setIsAvailable(inputIsAvailable.isSelected());
        newBook.setAuthor(selectedAuthor.getId());
        newBook.setEditor(selectedEditor.getId());
        
        if (inputReleaseDate.getValue() != null) {
            newBook.setRelease_date(inputReleaseDate.getValue());
        }
        
        try {
            bookDAO.createBook(newBook);
            App.setRoot("books");
        } catch (Exception e) {
            System.out.println("Erreur lors de la création du livre: " + e.getMessage());
        }
    }

    @FXML
    private void goBack() throws IOException {
        App.setRoot("books");
    }

    @FXML
    private void toggleTheme() {
        App.toggleTheme();
    }
}
