package isc;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Entry point for a JavaFX application.
 *
 * Add controls and event handlers inside {@link #start(Stage)}.
 */
public class App extends Application {

    /**
     * Builds and shows the primary JavaFX window.
     *
     * @param stage primary stage provided by JavaFX
     */
    @Override
    public void start(Stage stage) {
        // TODO: add your controls here
        Label label = new Label("Hello, JavaFX!");

        VBox root = new VBox(10, label);
        root.setPadding(new Insets(15));

        Scene scene = new Scene(root, 400, 300);
        stage.setTitle("My JavaFX App");
        stage.setScene(scene);
        stage.show();
    }
}