package View;

import Controller.LoginController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.ImagePattern;
import javafx.stage.Stage;

import java.net.URL;

public class ProfileMenu extends Application {
    public static Stage stage;
    public static ProfileMenu instance = null;

    public static ProfileMenu getInstance() {
        if (instance == null) return new ProfileMenu();
        return instance;
    }

    @Override
    public void start(Stage stage) throws Exception {
        ProfileMenu.stage = stage;
        URL url = getClass().getResource("/FXML/Profile.fxml");
        BorderPane root = FXMLLoader.load(url);
        Scene scene = new Scene(root);
        stage.centerOnScreen();
        stage.setTitle("Profile Menu");
        stage.setScene(scene);
        stage.show();
    }
}
