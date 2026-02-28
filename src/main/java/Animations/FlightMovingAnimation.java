package Animations;

import Controller.FlightController;
import Model.Enemy;
import Model.Flight;
import View.GameLauncher;
import javafx.animation.Transition;
import javafx.scene.layout.AnchorPane;
import javafx.util.Duration;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

import static Controller.FlightController.gamelauncher;

public class FlightMovingAnimation extends Transition {
    public static FlightMovingAnimation instance;

    public static FlightMovingAnimation getInstance() {
        if (instance == null)
            instance = new FlightMovingAnimation(gamelauncher.game.flight, gamelauncher.anchorPane);
        return instance;
    }

    public Flight flight;
    public AnchorPane anchorPane;
    public static FlightController flightController;

    public FlightMovingAnimation(Flight flight, AnchorPane anchorPane) {
        this.anchorPane = anchorPane;
        this.flight = flight;
        this.setCycleDuration(Duration.millis(300));
        this.setCycleCount(-1);
    }


    @Override
    protected void interpolate(double frac) {
        if (!GameLauncher.isGameStarted || GameLauncher.isPaused)
            return;
        double vx = flight.speed * Math.cos(Math.toRadians(flight.getAngle()));
        double vy = (-1) * flight.speed * Math.sin(Math.toRadians(flight.getAngle()));
        flightController.move(vx, vy);
//        System.out.println();
//        System.out.println("vx : " + vx + "   vy: " + vy + " obj Anim: " + this);
//        System.out.println();


    }
}
