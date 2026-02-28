package Model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;

public class Bulding extends Enemy {

    public Bulding(double x, double y, double width, double height, Game game, String type) {
        super(x, y, width, height, game, type);
        this.setFill(new ImagePattern(new Image(getClass().getResource("/PNG/assets/building.png").toExternalForm())));
    }
}
