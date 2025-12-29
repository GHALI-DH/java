package Application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage stage) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/view/projet.fxml"));
            stage.setScene(new Scene(root));
            stage.setTitle("Gestion des Employés");
            stage.show();
            System.out.println("Stage shown successfully.");
        } catch (Exception e) {
            System.err.println("Failed to start JavaFX app:");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}