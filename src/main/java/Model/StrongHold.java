package Model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;

public class StrongHold extends Enemy {
    public StrongHold(double x, double y, double width, double height, Game game, String type) {
        super(x, y, width, height, game, type);
        this.setFill(new ImagePattern(new Image(getClass().getResource("/PNG/assets/stronghold.png").toExternalForm())));
    }
}
