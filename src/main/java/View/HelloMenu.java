package View;

import View.HelloMenu;
import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

import java.net.URL;

public class HelloMenu extends Application {
    BorderPane root;

    public BorderPane getRoot() {
        return root;
    }

    public static HelloMenu instance = null;

    public static HelloMenu getInstance() {
        if (instance == null) return new HelloMenu();
        return instance;
    }

    public static Stage stage;

    @Override
    public void start(Stage stage) throws Exception {
        System.out.println("salam");
        HelloMenu.stage = stage;
        URL url = getClass().getResource("/FXML/Hello.fxml");
        FXMLLoader fxmlLoader = new FXMLLoader();
        root = fxmlLoader.load(url);

        Scene scene = new Scene(root);
        stage.setTitle("Hello menu");
        stage.centerOnScreen();
        stage.setScene(scene);
        scene.getRoot();
        stage.show();
    }
}
