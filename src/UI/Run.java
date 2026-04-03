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

public class Run extends Application {

    int sceneMaxWidth = 800;
    int sceneMaxHeight = 512;

    public void start(Stage mainStage) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("mainwindow.fxml"));
        //config
        mainStage.setTitle("TextComparer V_0.1");
        mainStage.setScene(new Scene(root, sceneMaxWidth, sceneMaxHeight));
        mainStage.setResizable(false);
        mainStage.getIcons().add(
                new Image(
                        Run.class.getResourceAsStream("resources/micky.jpg")));

        mainStage.show();
        Rectangle2D boundary = Screen.getPrimary().getBounds();
        double x = boundary.getMinX() + (boundary.getWidth() - sceneMaxWidth) * 0.5;
        double y = boundary.getMinY() + (boundary.getHeight() - sceneMaxHeight) * 0.5;
        mainStage.setX(x);
        mainStage.setY(y);
    }
}
