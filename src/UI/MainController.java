package UI;

import javafx.animation.Animation;
import javafx.animation.RotateTransition;
import javafx.beans.binding.Bindings;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.transform.Rotate;
import javafx.util.Duration;

import java.beans.EventHandler;


public class MainController {
    @FXML
    private Button spinButton;
    @FXML
    private VBox timmy;
    @FXML
    private VBox micky;

    public void makeThemSpin(){
        spinButton.setDisable(true);
        RotateTransition r = new RotateTransition(Duration.seconds(10), micky);
        r.setFromAngle(0);
        r.setToAngle(360);
        spinButton.disableProperty().bind(Bindings.equal(r.statusProperty(), Animation.Status.RUNNING));

        RotateTransition r2 = new RotateTransition(Duration.seconds(10), timmy);
        r2.setFromAngle(0);
        r2.setToAngle(360);

        r.play();
        r2.play();

    }
}
