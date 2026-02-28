package View;

import Controller.MainController;
import Model.User;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.stage.Stage;

import java.util.Comparator;

import static View.HelloMenu.stage;

public class ScoreBoard extends Application {
    public static ScoreBoard instance = null;
    public AnchorPane anchorPane;
    public Button back;

    public static ScoreBoard getInstance() {
        if (instance == null) return new ScoreBoard();
        return instance;
    }


    public VBox VBox1; // sortScoreVbox
    public VBox VBox2; // sortByKillVBox
    public VBox VBox3; // sortByAccuracyVBOx
    public VBox VBox4; // sortByKillMultipleLevelVBox

    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/FXML/ScoreBoard.fxml"));
        Scene scene = new Scene(root);
        stage.centerOnScreen();
        stage.setTitle("Score Board");
        stage.setScene(scene);
        stage.show();
    }

    public void initialize() {
        stage.centerOnScreen();
        generateVBoxes();
        creatBackButton();
        create1stVbox(false);
        create2stVbox(false);
        create3stVbox(false);
        create4stVbox(false);
        createDropDownForSortingBy();
    }





    void hideOtherVbox(int n) {
        if (n != 1) VBox1.setVisible(false);
        if (n != 2) VBox2.setVisible(false);
        if (n != 3) VBox3.setVisible(false);
        if (n != 4) VBox4.setVisible(false);
    }

    private void createDropDownForSortingBy() {
        MenuButton menuButton = new MenuButton("Choose SortBy");
        MenuItem button1 = new MenuItem("Score");
        MenuItem button2 = new MenuItem("Kills");
        MenuItem button3 = new MenuItem("Accuracy");
        MenuItem button4 = new MenuItem("KillsMultipleLevel");
        menuButton.getItems().add(button1);
        menuButton.getItems().add(button2);
        menuButton.getItems().add(button3);
        menuButton.getItems().add(button4);
        button1.setOnAction(actionEvent -> {
            create1stVbox(true);
            hideOtherVbox(1);
        });
        button2.setOnAction(actionEvent -> {
            create2stVbox(true);
            hideOtherVbox(2);
        });
        button3.setOnAction(actionEvent -> {
            create3stVbox(true);
            hideOtherVbox(3);
        });
        button4.setOnAction(actionEvent -> {
            create4stVbox(true);
            hideOtherVbox(4);
        });
        AnchorPane.setRightAnchor(menuButton, 30.0);
        AnchorPane.setTopAnchor(menuButton, 10.0);
        anchorPane.getChildren().add(menuButton);
    }

    private void generateVBoxes() {
        VBox1 = new VBox(5);
        AnchorPane.setTopAnchor(VBox1, 50.0);
        AnchorPane.setLeftAnchor(VBox1, 10.0);
        anchorPane.getChildren().add(VBox1);

        VBox2 = new VBox(5);
        AnchorPane.setTopAnchor(VBox2, 50.0);
        AnchorPane.setLeftAnchor(VBox2, 180.0);
        anchorPane.getChildren().add(VBox2);

        VBox3 = new VBox(5);
        AnchorPane.setTopAnchor(VBox3, 50.0);
        AnchorPane.setLeftAnchor(VBox3, 400.0);
        anchorPane.getChildren().add(VBox3);

        VBox4 = new VBox(5);
        AnchorPane.setTopAnchor(VBox4, 50.0);
        AnchorPane.setLeftAnchor(VBox4, 570.0);
        anchorPane.getChildren().add(VBox4);

    }

    private void create1stVbox(boolean isVisible) {
        VBox1.getChildren().clear();
        VBox1.getChildren().add(new Label("Score\n"));
        User.getAllUsers().sort(Comparator.comparing(User::getScore).reversed());
        for (User user : User.getAllUsers()) {
            Label username = new Label(user.getUsername() + " has score: " + user.getScore());
            if (User.getAllUsers().indexOf(user) < 3) username.setStyle("-fx-background-color: #cbf6a2");

            VBox1.getChildren().add(username);
        }
//        Label text1 = new Label("1");
//        Label text2 = new Label("2");
//        VBox1.getChildren().add(text1);
//        VBox1.getChildren().add(text2);

        VBox1.setVisible(isVisible);
    }

    private void create2stVbox(boolean isVisible) {
        VBox2.getChildren().clear();
        VBox2.getChildren().add(new Label("Kills"));
        User.getAllUsers().sort(Comparator.comparing(User::getKills).reversed());
        for (User user : User.getAllUsers()) {
            Label username = new Label(user.getUsername() + " has kills: " + user.getKills());
            if (User.getAllUsers().indexOf(user) < 3) username.setStyle("-fx-background-color: #cbf6a2");
            VBox2.getChildren().add(username);
        }
//        Label text1 = new Label("11");
//        Label text2 = new Label("22");
//        VBox2.getChildren().add(text1);
//        VBox2.getChildren().add(text2);

        VBox2.setVisible(isVisible);
    }


    private void create3stVbox(boolean isVisible) {
        VBox3.getChildren().clear();
        VBox3.getChildren().add(new Label("Accuracy\n"));

        User.getAllUsers().sort(Comparator.comparing(User::getAccuracy).reversed());
        for (User user : User.getAllUsers()) {
            Label username = new Label(user.getUsername() + " has accuracy: " + user.getAccuracy());
            if (User.getAllUsers().indexOf(user) < 3) username.setStyle("-fx-background-color: #cbf6a2");
            VBox3.getChildren().add(username);
        }
//        Label text1 = new Label("111");
//        Label text2 = new Label("222");
//        VBox3.getChildren().add(text1);
//        VBox3.getChildren().add(text2);

        VBox3.setVisible(isVisible);

    }

    private void create4stVbox(boolean isVisible) {
        VBox4.getChildren().clear();
        VBox4.getChildren().add(new Label("KillsMultipleLevel\n"));
        User.getAllUsers().sort(Comparator.comparing(User::getKillsMultipleLevel).reversed());
        for (User user : User.getAllUsers()) {
            Label username = new Label(user.getUsername() + " has killMultipleLevel: " + user.getKillsMultipleLevel());
            if (User.getAllUsers().indexOf(user) < 3) username.setStyle("-fx-background-color: #cbf6a2");
            VBox4.getChildren().add(username);
        }
//        Label text1 = new Label("1111");
//        Label text2 = new Label("2222");
//        VBox4.getChildren().add(text1);
//        VBox4.getChildren().add(text2);

        VBox4.setVisible(isVisible);
    }


    private void creatBackButton() {
        Button backToProfileButton = new Button("back to Profile Menu");
        AnchorPane.setBottomAnchor(backToProfileButton, 10.0);
        AnchorPane.setRightAnchor(backToProfileButton, 10.0);
        backToProfileButton.setOnMouseClicked(mouseEvent -> {
            goToMainMenu();
        });
        anchorPane.getChildren().add(backToProfileButton);

    }

    private void goToMainMenu() {
        try {
            MainMenu.getInstance().start(stage);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}