package Animations;

import Model.Rocket;
import Model.Rocket;
import View.GameLauncher;
import javafx.animation.Transition;
import javafx.scene.layout.AnchorPane;
import javafx.util.Duration;

public class RocketMovingAnimation extends Transition {
    public Rocket rocket;
    public AnchorPane anchorPane;

    public RocketMovingAnimation(Rocket rocket, AnchorPane anchorPane) {
        this.rocket = rocket;
        this.anchorPane = anchorPane;
        setCycleDuration(Duration.millis(1000));
        setCycleCount(-1);
    }

    @Override
    protected void interpolate(double frac) {
        if (GameLauncher.isPaused)
            return;
        double vx = rocket.speed * Math.cos(Math.toRadians(rocket.getAngle()));
        double vy = (-1) * rocket.speed * Math.sin(Math.toRadians(rocket.getAngle()));
//        System.out.println("vx: " + vx + " vy: " + vy + " deg: " + rocket.getAngle());
        if (rocket.stillInStage()) {
            rocket.move(vx, vy);
            rocket.setRotate(360 - rocket.getRocketAngle());
        } else {
            stop();
            rocket.removeRocket();
        }
    }


}
