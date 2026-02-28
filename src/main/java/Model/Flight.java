package Model;

import Animations.FlightMovingAnimation;
import View.GameLauncher;
import javafx.beans.property.StringProperty;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;

import java.util.ArrayList;


public class Flight extends Rectangle {
    //    public ArrayList<FlightMovingAnimation> flightMovingAnimations = new ArrayList<>();
    public static Flight instance;

    public static Flight getInstance() {
        if (instance == null)
            instance = new Flight(Flight.x, Flight.y, Flight.WIDTH, Flight.HEIGHT, GameLauncher.getInstance().game);
        return instance;
    }

    public FlightMovingAnimation flightMovingAnimation;
    public KeyCode rotateUp = KeyCode.W;
    public KeyCode rotateRight = KeyCode.D;
    public KeyCode rotateDown = KeyCode.S;
    public KeyCode rotateLeft = KeyCode.A;
    public KeyCode shootBomb = KeyCode.SPACE;

    public final double speed = 2;
    public Game game;
    public static final double WIDTH = 30;
    public static final double HEIGHT = 10;
    public final double width = 100;
    public final double height = 100;
    public final static double x = 20;
    public final static double y = 20;
    public KeyCode shootRadioActiveBomb = KeyCode.R;
    public KeyCode shootClusterBomb = KeyCode.C;
    public int remainingRespawns = 3;
    public KeyCode getExtraRadioActive = KeyCode.G;
    public KeyCode getExtraCluster = KeyCode.CONTROL;
    public KeyCode getRandomTank = KeyCode.T;
    private double angle = 0;
    public boolean isBurning = false;

    public double getAngle() {
        if (angle == 360.0) return 0.00;
        while (angle < 0.00) angle += 360.0;
        return (angle);
    }

    public Flight(double x, double y, double width, double height, Game game) {
        super(x, y, width, height);
        this.game = game;
        Image flightImage = new Image(getClass().getResource("/PNG/assets/plane2.png").toExternalForm());
        this.setFill(new ImagePattern(flightImage));
    }

    public void setAngle(double angle) {
        this.angle = angle;
    }

    public int getTheAngleArea() {
        if (this.getAngle() > 0 && this.getAngle() <= 90) return 1;
        if (this.getAngle() > 90 && this.getAngle() <= 180) return 2;
        if (this.getAngle() >= 180 && this.getAngle() < 270) return 3;
        if (this.getAngle() >= 270 && this.getAngle() <= 360) return 4;
        return 1;
//
//        if (this.getAngle() > 0 && this.getAngle() <= 90) return 3;
//        if (this.getAngle() > 90 && this.getAngle() <= 180) return 4;
//        if (this.getAngle() > 180 && this.getAngle() < 270) return 1;
//        if (this.getAngle() >= 270 && this.getAngle() <= 360) return 2;
//        return 3;
    }

    public double getFlightWidth() {
        return WIDTH;
    }

    public double getFlightHeight() {
        return HEIGHT;
    }
}
