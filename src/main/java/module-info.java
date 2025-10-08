module cda.library {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens cda.library.controller to javafx.fxml;
    exports cda.library;
}
