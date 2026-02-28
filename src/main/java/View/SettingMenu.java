package View;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.MenuButton;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import static Controller.GameController.gameLauncher;
import static View.HelloMenu.stage;

public class SettingMenu extends Application {

    public static SettingMenu getInstance() {
        if (instance == null) return new SettingMenu();
        return instance;
    }

    public static SettingMenu instance = null;
    public MenuButton chooseLevel;
    @FXML
    AnchorPane settingAnchorPane;
    Button muteCheckBox;
    CheckBox pintoCheckBox;

    public static String level = "hard";
    public boolean isBlackAndWhite = false;

    public static double tankSpeed = 0.6;
    public static double migSpeed = 1;
    public static double tankRadius = 300;
    public static double migRadius = 400;
    public static double tankComingDuration = 7;
    public static double migComingDuration = 9;


    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/FXML/Setting.fxml"));
        Scene scene = new Scene(root);
        stage.centerOnScreen();
        stage.setTitle("Setting menu");
        stage.setScene(scene);
        stage.show();
    }

    public void initialize() {
        alignmentDropDown();
        createBack();
        creatMuteButton();
        createBack();
        createPinto();
    }

    private void createPinto() {
        pintoCheckBox = new CheckBox("pinto");
        AnchorPane.setRightAnchor(pintoCheckBox, 20.0);
        AnchorPane.setTopAnchor(pintoCheckBox, 200.0);
//        pintoCheckBox.setStyle("@./CSS/style.css/.");
        settingAnchorPane.getChildren().add(pintoCheckBox);
    }

    private void creatMuteButton() {
        muteCheckBox = new Button("Mute Sound");
        AnchorPane.setRightAnchor(muteCheckBox, 20.0);
        AnchorPane.setTopAnchor(muteCheckBox, 110.0);
        settingAnchorPane.getChildren().add(muteCheckBox);
        muteCheckBox.setOnMouseClicked(mouseEvent -> {
            if (gameLauncher.mediaPlayer != null) {
                if (gameLauncher.mediaPlayer.isMute()) {
                    gameLauncher.mediaPlayer.play();
                    return;
                }
                gameLauncher.mediaPlayer.pause();
            }
        });
    }

    private void createBack() {
        Button backToMainMenu = new Button("back MainMenu");
        AnchorPane.setRightAnchor(backToMainMenu, 20.0);
        AnchorPane.setBottomAnchor(backToMainMenu, 20.0);
        backToMainMenu.setOnMouseClicked(mouseEvent -> {
            goToMainMenu();
        });
        settingAnchorPane.getChildren().add(backToMainMenu);
    }

    public void goToMainMenu() {
        setTheSetting();
        try {
            MainMenu.getInstance().start(stage);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void setTheSetting() {
        checkPinto();
    }


    private void checkPinto() {
        if (pintoCheckBox.isSelected()) isBlackAndWhite = true;
    }

    private void alignmentDropDown() {
        AnchorPane.setRightAnchor(chooseLevel, 30.0);
        AnchorPane.setTopAnchor(chooseLevel, 30.0);
        chooseLevel.show();
    }


    public void hard(ActionEvent actionEvent) {
        level = "hard";
    }

    public void medium(ActionEvent actionEvent) {
        level = "medium";
    }

    public void easy(ActionEvent actionEvent) {
        level = "easy";
    }
}
