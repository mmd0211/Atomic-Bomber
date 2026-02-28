package Animations;

import Controller.BombController;
import Model.Bomb;
import View.GameLauncher;
import javafx.animation.Transition;
import javafx.scene.layout.AnchorPane;
import javafx.util.Duration;

import static Controller.FlightController.gamelauncher;

public class BombMovingAnimation extends Transition {
    public Bomb bomb;
    public AnchorPane anchorPane;

    public BombMovingAnimation(Bomb bomb, AnchorPane anchorPane) {
        this.bomb = bomb;
        this.anchorPane = anchorPane;
        setCycleDuration(Duration.millis(1000));
        setCycleCount(-1);
    }

    @Override
    protected void interpolate(double frac) {
        if (GameLauncher.isPaused || !GameLauncher.isGameStarted)
            return;
        double sign = -1;
        if (bomb.getTheAngleArea() == 2 || bomb.getTheAngleArea() == 3) {
            sign = +1;
        }
        bomb.setAngle(bomb.getAngle() + sign * 0.4);
        double vx = bomb.speed * Math.cos(Math.toRadians(bomb.getAngle()));
        double vy = (-1) * bomb.speed * Math.sin(Math.toRadians(bomb.getAngle()));
        if (bomb.stillInStage()) {
            bomb.move(vx, vy);
            bomb.setRotate(180 - bomb.getAngle() + 90);
        } else {
            stop();
            BombController.removeBomb(bomb);
        }
    }
}
