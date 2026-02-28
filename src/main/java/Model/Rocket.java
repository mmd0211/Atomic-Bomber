package Model;

import Animations.FlightExplosion;
import Animations.RocketMovingAnimation;
import Controller.FlightController;
import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;

public class Rocket extends Rectangle {
    public static double Height = 10;
    public static double Width = 40;
    public RocketMovingAnimation rocketMovingAnimation;
    public double speed = 2.5;
    public Game game;
    private double angle;
    public boolean iceMode = false;
    private boolean isBurning = false;

    public double getAngle() {
        return angle;
    }

    public Rocket(double x, double y, Game game, double angle) {
        super(x, y, Width, Height);
        this.angle = angle;
        this.game = game;
        game.rockets.getChildren().add(this);
        setback();
    }

    private void setback() {
        this.setFill(new ImagePattern(new Image(getClass().getResource("/PNG/assets/rocket3.png").toExternalForm())));
    }

    public void move(double vx, double vy) {
        if (iceMode) return;

        if (hasCollisionWithFlight()) {
            removeRocket();
            FlightController.getInstance().explodeTheFlight();
            game.flight.isBurning = true;
            return;
        }
        if (stillInStage()) {
            this.setX(this.getX() + vx);
            this.setY(this.getY() + vy);
        }


    }


    private boolean hasCollisionWithFlight() {
        return this.getBoundsInParent().intersects(game.flight.getBoundsInParent());
    }


    public boolean stillInStage() {
        if (getX() < 0 || getX() > Game.WIDTH || getY() < 0 || getY() > Game.HEIGHT) return false;
        return true;
    }

    public int getTheAngleArea() {
        if (this.getAngle() > 0 && this.getAngle() <= 90) return 1;
        if (this.getAngle() > 90 && this.getAngle() <= 180) return 2;
        if (this.getAngle() >= 180 && this.getAngle() < 270) return 3;
        if (this.getAngle() >= 270 && this.getAngle() <= 360) return 4;
        return 1;
    }

    public void setAngle(double angle) {
        this.angle = angle;
    }

    public void removeRocket() {
        this.rocketMovingAnimation.stop();
        game.rockets.getChildren().remove(this);
    }

    public double getRocketAngle() {
        if (angle == 360.0) return 0.00;
        while (angle < 0.00) angle += 360.0;
        return angle;
    }
}
