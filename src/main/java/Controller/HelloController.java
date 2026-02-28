package Controller;

import Model.Guest;
import Model.Profile;
import Model.User;
import View.HelloMenu;
import View.LoginMenu;
import View.ProfileMenu;
import View.RegisterMenu;
import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;

import static View.HelloMenu.stage;

public class HelloController {
    public static HelloController instance = null;

    public HelloController getInstance() {
        if (instance == null) return new HelloController();
        return instance;
    }

//    @FXML
//    public void initialize() {
//        setBack();
//    }

//    private void setBack() {
//        Rectangle rectangle = new Rectangle();
//        rectangle.setFill(new ImagePattern(new Image(getClass().getResource("/PNG/WelcomeBack.png").toExternalForm())));
//        rectangle.maxHeight(300);
//        rectangle.minHeight(300);
//        rectangle.maxWidth(300);
//        rectangle.minWidth(300);
//        HelloMenu.getInstance().getRoot().getChildren().add(rectangle);
//    }


    public void registerClicked(MouseEvent mouseEvent) {
        try {
            RegisterMenu.getInstance().start(stage);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void loginClicked(MouseEvent mouseEvent) {
        try {
            LoginMenu.getInstance().start(stage);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void loginAsGuest(MouseEvent mouseEvent) {
        Guest guest = new Guest("", "");
        Profile newProfile = new Profile(guest);
        Profile.setCurrentProfile(newProfile);
        User.setLoggedInUser(guest);
        try {
            ProfileMenu.getInstance().start(stage);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
