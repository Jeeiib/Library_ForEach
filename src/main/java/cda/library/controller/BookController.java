package cda.library.controller;

import cda.library.model.Book;
import cda.library.dao.BookDAO;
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




public class BookController {

    @FXML
    private TableView<Book> booksTable;

    @FXML
    private TableColumn<Book, Integer> colId;

    @FXML
    private TableColumn<Book, String> colTitle;

    @FXML
    private TableColumn<Book, LocalDate> colReleaseDate;

    @FXML
    private TableColumn<Book, String> colIsAvailable;

    @FXML
    private TableColumn<Book, Integer> colAuthor;

    @FXML
    private TableColumn<Book, Integer> colEditor;

    @FXML
    private TableColumn<Book, Void> colActions;

    
    @FXML
    private Button addBookButton;

    private final ObservableList<Book> bookList = FXCollections.observableArrayList();
    private final BookDAO bookDAO = new BookDAO();

    @FXML
    public void initialize() {
        System.out.println("BookController initialized");
        System.out.println("addBookButton: " + (addBookButton != null ? "Found" : "NULL"));
        
        colId.setCellValueFactory(cell -> new SimpleObjectProperty<Integer>(cell.getValue().getId()));
        colTitle.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getTitle()));
        colTitle.setCellFactory(col -> new TableCell<Book, String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setTooltip(null);
                } else {
                    String full = item;
                    String shown = full;
                    if (cda.library.App.isSmall() && full.length() > 24) {
                        shown = full.substring(0, 21) + "…";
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
        colReleaseDate.setCellValueFactory(cell -> new SimpleObjectProperty<LocalDate>(cell.getValue().getRelease_date()));
        colIsAvailable.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getIsAvailable() ? "Oui" : "Non"));
        // Badge style for availability
        colIsAvailable.setCellFactory(col -> new TableCell<Book, String>() {
            private final javafx.scene.control.Label badge = new javafx.scene.control.Label();
            { badge.getStyleClass().add("badge"); }
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    Book b = getTableView().getItems().get(getIndex());
                    boolean available = b.getIsAvailable();
                    badge.setText(available ? "Disponible" : "Indisponible");
                    badge.getStyleClass().removeAll("badge-success", "badge-danger");
                    badge.getStyleClass().add(available ? "badge-success" : "badge-danger");
                    setGraphic(badge);
                }
            }
        });
        colAuthor.setCellValueFactory(cell -> new SimpleObjectProperty<Integer>(cell.getValue().getAuthor()));
        colEditor.setCellValueFactory(cell -> new SimpleObjectProperty<Integer>(cell.getValue().getEditor()));

        colActions.setCellFactory(cell -> new TableCell<Book, Void>(){
            private final Button buttonEdit = new Button("Edit");
            private final Button buttonDelete = new Button("Delete");
            private final HBox box = new HBox(10, buttonEdit, buttonDelete);
            {
                buttonEdit.getStyleClass().add("action-button");
                buttonDelete.getStyleClass().addAll("action-button", "action-button-delete");
                buttonEdit.setOnAction(event -> {
                    int index = getIndex();
                    Book bookToEdit = booksTable.getItems().get(index);
                    try {
                        FXMLLoader loader = App.setRootWithController("edit-book");
                        EditBookController editBookController = loader.getController();
                        editBookController.setBook(bookToEdit);
                    } catch (IOException e) {
                        System.out.println(e.getCause());
                        System.err.println("Error while creating the edit button" + e.getMessage());
                    }
                });

                buttonDelete.setOnAction(event -> {
                    int index = getIndex();
                    Book bookToDelete = booksTable.getItems().get(index);
                    bookDAO.deleteBook(bookToDelete.getId());
                    loadBooks();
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
        
        loadBooks();
    }

    private void loadBooks(){
        bookList.setAll(bookDAO.getAllBooks());
        booksTable.setItems(bookList);
    }

        @FXML
        private void switchToCreate() throws IOException {
            System.out.println("switchToCreate called!");
            App.setRoot("create-book");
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

