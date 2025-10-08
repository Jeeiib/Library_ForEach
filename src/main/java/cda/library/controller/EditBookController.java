package cda.library.controller;

import cda.library.model.Book;
import cda.library.model.Author;
import cda.library.model.Editor;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.beans.property.ObjectProperty;
import javafx.event.ActionEvent;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import cda.library.dao.BookDAO;
import cda.library.dao.AuthorDAO;
import cda.library.dao.EditorDAO;
import cda.library.App;
import java.io.IOException;
import javafx.scene.Node;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

public class EditBookController {


    private ObjectProperty<Book> book = new SimpleObjectProperty<>();
    private final BookDAO bookDAO = new BookDAO();

    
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
    
        private final AuthorDAO authorDAO = new AuthorDAO();
        private final EditorDAO editorDAO = new EditorDAO();
    
        @FXML
        void goBack(ActionEvent event) throws IOException {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("/cda/library/books.fxml"));
            Parent parent = loader.load();
            Node node = (Node) event.getSource();
            Stage stage = (Stage) node.getScene().getWindow();
            stage.setScene(new Scene(parent));
            stage.show();
        }
    
        @FXML
        void submit(ActionEvent event) throws IOException {
            Book updatedBook = book.get();
            updatedBook.setTitle(inputTitle.getText());
            updatedBook.setRelease_date(inputReleaseDate.getValue());
            updatedBook.setIsAvailable(inputIsAvailable.isSelected());
            
            Author selectedAuthor = inputAuthor.getValue();
            if (selectedAuthor != null) {
                updatedBook.setAuthor(selectedAuthor.getId());
            }
            
            Editor selectedEditor = inputEditor.getValue();
            if (selectedEditor != null) {
                updatedBook.setEditor(selectedEditor.getId());
            }
            
            bookDAO.updateBook(book.get());
            
            FXMLLoader loader = new FXMLLoader(App.class.getResource("/cda/library/books.fxml"));
            Parent parent = loader.load();
            Node node = (Node) event.getSource();
            Stage stage = (Stage) node.getScene().getWindow();
            stage.setScene(new Scene(parent));
            stage.show();
        }

        @FXML
        public void initialize(){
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
            
           book.addListener((observable, oldValue, newBook) -> {
            if (newBook != null){
                inputTitle.setText(newBook.getTitle());
                inputReleaseDate.setValue(newBook.getRelease_date());
                inputIsAvailable.setSelected(newBook.getIsAvailable());
                
                for (Author author : authors) {
                    if (author.getId() == newBook.getAuthor()) {
                        inputAuthor.setValue(author);
                        break;
                    }
                }
                
                for (Editor editor : editors) {
                    if (editor.getId() == newBook.getEditor()) {
                        inputEditor.setValue(editor);
                        break;
                    }
                }
            }
           });
        }
    

    public void setBook(Book book){
        this.book.set(book);
    }
}

