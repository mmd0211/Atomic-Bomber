package View;

import Controller.MainController;
import Model.Profile;
import Model.User;
import javafx.application.Application;
import javafx.collections.ObservableArray;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.Comparator;

import static View.HelloMenu.stage;

public class MainMenu extends Application {
    public static MainMenu instance = null;
    public Scene scene;
    @FXML
    private VBox centerVbox = new VBox(7.0);
    private VBox topRightVbox = new VBox(7.0);
    public static int buttonHeight = 100;
    public static int buttonWidth = 100;

    public static int avatarWidth = 200;
    public static int avatarHeight = 200;

    public static MainMenu getInstance() {
        if (instance == null) return new MainMenu();
        return instance;
    }

    public AnchorPane board;

    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/FXML/Main.fxml"));
        scene = new Scene(root, 700, 700);
        stage.setScene(scene);
        stage.setTitle("Main Menu");
        stage.centerOnScreen();
        stage.show();
    }

    public void initialize() {
        loadBoard();
    }

    private void loadBoard() {
        createCenterVbox();
        createTopRightVbox();
        creatBackButton();
        createUseranmeBox();
        createShowAvatarBox();
        createSettingMenu();
        createContinueAndStart();
        createScoreTable();
    }

    private void createScoreTable() {
        Button scoreBoardButton = new Button("scoreBoard");
        topRightVbox.getChildren().add(scoreBoardButton);
        scoreBoardButton.setOnMouseClicked(mouseEvent -> {
            try {
                ScoreBoard.getInstance().start(stage);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
    }

    private void createContinueAndStart() {

        Button continueButton = new Button("continue Game");
        continueButton.setOnMouseClicked(mouseEvent -> {
            continueGame();
        });


        Button startGameButton = new Button("start NewGame");
        startGameButton.setOnMouseClicked(mouseEvent -> {
            startNewGame();
        });

        centerVbox.getChildren().add(startGameButton);
        centerVbox.getChildren().add(continueButton);
        board.getChildren().add(centerVbox);
    }

    private void createCenterVbox() {
        centerVbox = new VBox();
        AnchorPane.setTopAnchor(centerVbox, stage.getHeight() / 2);
        AnchorPane.setRightAnchor(centerVbox, stage.getWidth() / 2);
    }

    private void createTopRightVbox() {
        topRightVbox = new VBox();
        AnchorPane.setTopAnchor(topRightVbox, 30.0);
        AnchorPane.setRightAnchor(topRightVbox, 30.0);
        board.getChildren().add(topRightVbox);

    }

    private void continueGame() {
        startNewGame();
    }


    private void startNewGame() {
        GameLauncher.isGameStarted = true;
        GameLauncher.getInstance();
        try {
            GameLauncher.getInstance().start(stage);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    private void goToSetting() {
        try {
            SettingMenu.getInstance().start(stage);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void createSettingMenu() {
        Button settingButton = new Button("setting");
        topRightVbox.getChildren().add(settingButton);
        settingButton.setOnMouseClicked(mouseEvent -> {
            goToSetting();
        });
    }


    private void createShowAvatarBox() {
        Image image = Profile.getCurrentProfile().getAvatar().getImage();
        Rectangle rectangle = new Rectangle(200.0, 200.0);
        rectangle.setFill(new ImagePattern(image));
        AnchorPane.setTopAnchor(rectangle, 20.0);
        AnchorPane.setLeftAnchor(rectangle, 20.0);
        board.getChildren().add(rectangle);
    }

    private void createUseranmeBox() {
        Label usernameLabel = new Label(Profile.getCurrentProfile().getUser().getUsername());
        usernameLabel.setLayoutY(avatarHeight + 20 + 20);
        usernameLabel.setLayoutX(avatarWidth / 2.0);
        board.getChildren().add(usernameLabel);
    }

    private void creatBackButton() {
        Button backToProfileButton = new Button("back to Profile Menu");
        AnchorPane.setBottomAnchor(backToProfileButton, 10.0);
        AnchorPane.setRightAnchor(backToProfileButton, 10.0);
        backToProfileButton.setOnMouseClicked(mouseEvent -> {
            MainController.goToProfileMenu();
        });
        board.getChildren().add(backToProfileButton);

    }
}
