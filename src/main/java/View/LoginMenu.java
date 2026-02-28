package View;

import View.LoginMenu;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.net.URL;

public class LoginMenu extends Application {
    public static LoginMenu instance = null;

    public static LoginMenu getInstance() {
        if (instance == null) return new LoginMenu();
        return instance;
    }

    public static Stage stage;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        LoginMenu.stage = stage;
        URL url = getClass().getResource("/FXML/Login.fxml");
        BorderPane root = FXMLLoader.load(url);
        Scene scene = new Scene(root);
        stage.centerOnScreen();
        stage.setTitle("Login menu");
        stage.setScene(scene);
        stage.show();
    }
}
