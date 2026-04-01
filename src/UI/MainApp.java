package UI;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApp extends Application {
    public void start(Stage PrimaryStage) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("mainwindow.fxml"));
        PrimaryStage.setTitle("Test!");
        Scene mainScene = new Scene(root);
        PrimaryStage.setScene(mainScene);
        PrimaryStage.show();

    }
}
