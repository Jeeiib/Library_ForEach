package cda.library;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;
    private static boolean darkMode = false;

    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("primary"), 800, 600);
        scene.getStylesheets().add(getClass().getResource("styles.css").toExternalForm());
        stage.setTitle("Library Management System");
        stage.setScene(scene);
        
        // Rendre la fenêtre redimensionnable et définir des limites
        stage.setResizable(true);
        stage.setMinWidth(600);
        stage.setMinHeight(500);
        stage.setMaximized(false);
        
        // Responsive: toggle size classes based on width
        applyResponsiveBehavior();

        // Apply theme (default: light)
        applyTheme();
        
        stage.show();
    }

    public static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
        // Reapply responsive class on new root
        updateResponsiveClass(scene.getWidth());
        applyTheme();
    }

    public static FXMLLoader setRootWithController(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        scene.setRoot(fxmlLoader.load());
        // Reapply responsive class on new root
        updateResponsiveClass(scene.getWidth());
        applyTheme();
        return fxmlLoader;
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

    // --- Responsive helpers ---
    private static void applyResponsiveBehavior() {
        if (scene == null) return;
        updateResponsiveClass(scene.getWidth());
        scene.widthProperty().addListener((obs, oldV, newV) -> updateResponsiveClass(newV.doubleValue()));
    }

    private static void updateResponsiveClass(double width) {
        if (scene == null || scene.getRoot() == null) return;
        var classes = scene.getRoot().getStyleClass();
        classes.removeAll("is-small", "is-medium", "is-large");
        if (width < 760) {
            classes.add("is-small");
        } else if (width < 1100) {
            classes.add("is-medium");
        } else {
            classes.add("is-large");
        }
    }

    // --- Theme helpers ---
    public static void toggleTheme() {
        darkMode = !darkMode;
        applyTheme();
    }

    private static void applyTheme() {
        if (scene == null || scene.getRoot() == null) return;
        var classes = scene.getRoot().getStyleClass();
        classes.remove("dark");
        if (darkMode) classes.add("dark");
    }

    public static boolean isSmall() {
        if (scene == null || scene.getRoot() == null) return false;
        return scene.getRoot().getStyleClass().contains("is-small");
    }
}
