package UI;

import javafx.animation.Animation;
import javafx.animation.RotateTransition;
import javafx.beans.binding.Bindings;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.transform.Rotate;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.stage.Window;
import javafx.util.Duration;
import UI.MainApp;

import javax.swing.*;
import javax.swing.filechooser.FileSystemView;
import java.beans.EventHandler;
import java.io.File;
import java.util.List;


public class MainController {
    @FXML
    private Button spinButton;
    @FXML
    private VBox timmy;
    @FXML
    private VBox micky;
    @FXML
    private Label filenameMain;
    @FXML
    private Label filenameCom;
    @FXML
    private Button compare;

    FileChooser dia = new FileChooser();
    File fMain;
    File fCom;

    public void initialize() {
        dia.getExtensionFilters().add(new FileChooser.ExtensionFilter("Nur (*.pdf)-Dateien werden unterstützt.", "*.pdf"));
    }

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
    public void chooseFileMain() {
        dia.setTitle("Wähle die Haupt-PDF aus:");
        fMain = dia.showOpenDialog(filenameMain.getScene().getWindow());
        if(fMain == null) return;
        //file was chosen, continue
        filenameMain.setText(fMain.getName());
        updateButton();
    }
    public void chooseFileCompare() {
        dia.setTitle("Wähle die zu vergleichende PDF aus:");
        fCom = dia.showOpenDialog(filenameCom.getScene().getWindow());
        if(fCom == null) return;
        //file was chosen, continue
        filenameCom.setText(fCom.getName());
        updateButton();
    }
    public void updateButton() {
        if(fMain != null && fCom != null) compare.setDisable(false);
    }

    public void compareLoader(File fMain, File fCom) {

    }
}
