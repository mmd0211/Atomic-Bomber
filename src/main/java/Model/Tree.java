package Model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;

public class Tree extends Enemy {

    public Tree(double x, double y, double width, double height, Game game, int image) {
        super(x, y, width, height, game , "tree");
        setFill(new ImagePattern(new Image(getClass().getResource("/PNG/assets/tree" + image + ".png").toExternalForm())));
    }
}
