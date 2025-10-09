package cda.library.controller;

import cda.library.dao.LoanDAO;
import cda.library.model.Loan;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.HBox;
import java.io.IOException;
import java.time.LocalDate;
import cda.library.App;

public class LoanController {

    @FXML
    private TableView<Loan> loansTable;

    @FXML
    private TableColumn<Loan, Integer> colId;

    @FXML
    private TableColumn<Loan, Integer> colBookId;

    @FXML
    private TableColumn<Loan, Integer> colClientId;

    @FXML
    private TableColumn<Loan, LocalDate> colBorrowedAt;

    @FXML
    private TableColumn<Loan, LocalDate> colDueAt;

    @FXML
    private TableColumn<Loan, String> colReturnedAt;

    @FXML
    private TableColumn<Loan, String> colStatus;

    @FXML
    private TableColumn<Loan, Void> colActions;

    @FXML
    private Button addLoanButton;

    private final ObservableList<Loan> loanList = FXCollections.observableArrayList();
    private final LoanDAO loanDAO = new LoanDAO();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(cell -> new SimpleObjectProperty<>(cell.getValue().getId()));
        colBookId.setCellValueFactory(cell -> new SimpleObjectProperty<>(cell.getValue().getBookId()));
        colClientId.setCellValueFactory(cell -> new SimpleObjectProperty<>(cell.getValue().getClientId()));
        colBorrowedAt.setCellValueFactory(cell -> new SimpleObjectProperty<>(cell.getValue().getBorrowedAt()));
        colDueAt.setCellValueFactory(cell -> new SimpleObjectProperty<>(cell.getValue().getDueAt()));
        colReturnedAt.setCellValueFactory(cell -> new SimpleStringProperty(
            cell.getValue().getReturnedAt() == null ? "—" : cell.getValue().getReturnedAt().toString()
        ));

        // Status badge: En cours, En retard, Retourné
        colStatus.setCellValueFactory(cell -> new SimpleStringProperty(""));
        colStatus.setCellFactory(col -> new TableCell<Loan, String>() {
            private final javafx.scene.control.Label badge = new javafx.scene.control.Label();
            { badge.getStyleClass().add("badge"); }
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    Loan loan = getTableView().getItems().get(getIndex());
                    String text;
                    String style;
                    if (loan.getReturnedAt() != null) {
                        text = "Retourné";
                        style = "badge-success";
                    } else if (loan.getDueAt() != null && loan.getDueAt().isBefore(LocalDate.now())) {
                        text = "En retard";
                        style = "badge-warning";
                    } else {
                        text = "En cours";
                        style = "badge"; // default style, keep base
                    }
                    badge.setText(text);
                    badge.getStyleClass().removeAll("badge-success", "badge-danger", "badge-warning");
                    if (!style.equals("badge")) badge.getStyleClass().add(style);
                    setGraphic(badge);
                }
            }
        });

        colActions.setCellFactory(cell -> new TableCell<Loan, Void>() {
            private final Button buttonReturn = new Button("Retourner");
            private final Button buttonDelete = new Button("Supprimer");
            private final HBox box = new HBox(10, buttonReturn, buttonDelete);
            {
                buttonReturn.getStyleClass().add("action-button");
                buttonDelete.getStyleClass().addAll("action-button", "action-button-delete");

                buttonReturn.setOnAction(event -> {
                    int index = getIndex();
                    Loan loan = loansTable.getItems().get(index);
                    if (loan.getReturnedAt() == null) {
                        loanDAO.returnLoan(loan.getId());
                        loadLoans();
                    }
                });

                buttonDelete.setOnAction(event -> {
                    int index = getIndex();
                    Loan loan = loansTable.getItems().get(index);
                    loanDAO.deleteLoan(loan.getId());
                    loadLoans();
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    Loan loan = getTableView().getItems().get(getIndex());
                    buttonReturn.setDisable(loan.getReturnedAt() != null);
                    setGraphic(box);
                }
            }
        });

        loadLoans();
    }

    private void loadLoans() {
        loanList.setAll(loanDAO.getAllLoans());
        loansTable.setItems(loanList);
    }

    @FXML
    private void switchToCreate() throws IOException {
        App.setRoot("create-loan");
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
