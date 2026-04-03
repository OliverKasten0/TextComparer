package UI;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Rectangle2D;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Screen;
import javafx.stage.Stage;
import java.io.IOException;

public class MainApp extends Application {

    int sceneMaxWidth = 800;
    int sceneMaxHeight = 512;

    public void start(Stage primaryStage) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("mainwindow.fxml"));
        primaryStage.setTitle("TextComparer V_0.1");
        Scene mainScene = new Scene(root, 800, 512);
        System.out.println(mainScene.getWidth());
        primaryStage.setScene(mainScene);
        primaryStage.setResizable(false);
        primaryStage.getIcons().add(
                new Image(
                        MainApp.class.getResourceAsStream("resources/micky.jpg")));
        primaryStage.show();
        Rectangle2D boundary = Screen.getPrimary().getBounds();
        double x = boundary.getMinX() + (boundary.getWidth() - mainScene.getWidth()) * 0.5;
        double y = boundary.getMinY() + (boundary.getHeight() - mainScene.getHeight()) * 0.5;
        primaryStage.setX(x);
        primaryStage.setY(y);
    }
}
