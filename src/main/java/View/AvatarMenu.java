package View;

import Controller.AvatarController;
import Model.Avatar;
import Model.Profile;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.util.ArrayList;

import static Model.Avatar.getAvatarAddressByNumber;

public class AvatarMenu extends Application {
    public static AvatarMenu instance = null;
    public GridPane gridPane;
    public static double imageHeight = 80;
    public static double imagWidth = 100;
    private static ArrayList<Button> setterButtons = new ArrayList<>();

    public static AvatarMenu getInstance() {
        if (instance == null) {
            return new AvatarMenu();
        }
        return instance;
    }

    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/FXML/Avatar.fxml"));
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("Avatar menu");
        stage.centerOnScreen();
        stage.show();
    }


    public void initialize() {
        loadBoard();
    }


    private void loadBoard() {

        for (int i = 1; i <= Avatar.numberOfAvatars; i++) {
            Image image = new Image(getAvatarAddressByNumber(i));
            ImageView imageView = new ImageView(image);
            setSize(imageView);
            gridPane.add(imageView, 0, i);
            Button setButton = new Button("setThis");
            gridPane.add(setButton, 1, i);
            setterButtons.add((Button) gridPane.getChildren().get(2 * i - 1));
            int finalI = i;
            setButton.setPrefSize(100, 20);

            setButton.setOnMouseClicked(mouseEvent -> {
                AvatarController.setNewAvatar(finalI);
            });
        }
        addURLTextField();
        setSpacingForImages();
        createBackButton();
        loadCurrentImage();

    }

    private void addURLTextField() {
        TextField urlTextField = new TextField();
        urlTextField.setPromptText("ImageURL");
        urlTextField.setStyle(".text-field");
        gridPane.add(urlTextField, 2, 7);
        Button doneButton = new Button("done");
        gridPane.add(doneButton, 2, 8);

        doneButton.setOnMouseClicked(mouseEvent -> {
            AvatarController.setNewAvatar(doneButton.getText());
        });

    }

    private void loadCurrentImage() {
        ImageView currentAvatarImage = new ImageView(Profile.getCurrentProfile().getAvatar().getImage());
        currentAvatarImage.setFitWidth(2 * imagWidth);
        currentAvatarImage.setFitHeight(2 * imageHeight);
        currentAvatarImage.setAccessibleText("currentProfile");
        gridPane.add((ImageView) currentAvatarImage, 3, 1);
    }

    private void setSpacingForImages() {
        gridPane.setVgap(5);
        gridPane.setHgap(5);
    }

    private void createBackButton() {
        Button backButton = new Button("back ProfileMenu");
        backButton.setPrefSize(190, 30);
        backButton.setOnMouseClicked(mouseEvent -> {
            AvatarController.goToProfileMenu();
        });
        gridPane.add(backButton, 3, 7);
    }

    private static void setSize(ImageView imageView) {
        imageView.setFitHeight(imageHeight);
        imageView.setFitWidth(imagWidth);
    }


    public static void main(String[] args) {
        launch(args);
    }
}
