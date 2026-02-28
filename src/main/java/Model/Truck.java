package Model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;

public class Truck extends Enemy {
    public static double heightFromGround = 600;
    public static double speed = 1.5;

    public Truck(double x, double y, double width, double height, Game game) {
        super(x, y, width, height, game, "truck");
        this.setFill(new ImagePattern(new Image(getClass().getResource("/PNG/assets/truck.png").toExternalForm())));
    }

//    public void move(double vx, double vy) {
//        if (stillInStage()) {
//            setX(getX() + vx);
//            setY(getY() + vy);
//        }
//    }

}
