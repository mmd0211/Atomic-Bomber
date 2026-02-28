package View;

import View.RegisterMenu;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.net.URL;

public class RegisterMenu extends Application {
    public static RegisterMenu instance;

    public static RegisterMenu getInstance() {
        if (instance == null)
            return new RegisterMenu();
        return instance;
    }
    public static Stage stage;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        RegisterMenu.stage = stage;
        URL url = getClass().getResource("/FXML/Register.fxml");
        BorderPane root = FXMLLoader.load(url);
        Scene scene = new Scene(root);
        stage.centerOnScreen();
        stage.setTitle("Register Menu");
        stage.setScene(scene);
        stage.show();
    }
}