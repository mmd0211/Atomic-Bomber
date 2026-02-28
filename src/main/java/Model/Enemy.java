package Model;

import Animations.EnemyMovingAnimation;
import Animations.RocketMovingAnimation;
import Controller.FlightController;
import View.GameLauncher;
import javafx.scene.shape.Rectangle;

import static Controller.GameController.*;

public class Enemy extends Rectangle {
    public double attackRadius;
    public boolean isShooted = false;

    public EnemyMovingAnimation enemyMovingAnimation;
    public String type;
    public Game game;
    public boolean isBurning = false;
    public boolean iceMode = false;


    public Enemy(double x, double y, double width, double height, Game game, String type) {
        super(x, y, width, height);
        this.type = type;
        this.game = game;
        game.enemies.getChildren().add(this);
    }


    public boolean stillInStage() {
        if (getX() < 0 || this.getX() > Game.WIDTH + 10) return false;
        return true;
    }

    public void move(double vx, double vy) {

//            game.enemies.getChildren().remove(this);
        if (gameLauncher.game.iceMode || GameLauncher.isPaused || isBurning)
            return;
        if (isFlightClose() && !this.type.equals("tree") && !this.type.equals("building")) {
            if (!isShooted) {
                isShooted = true;
                shoot();
            }
        }
        if (!isFlightClose()) isShooted = false;

        if (stillInStage()) {
            setX(getX() + vx);
            setY(getY() + vy);
        } else {
            enemyMovingAnimation.stop();
            gameLauncher.game.enemies.getChildren().remove(this);
            if (this.type.equals("mig"))
                gameLauncher.game.migsKilled++;
//            gameOver();
        }
    }

    public void shoot() {
        Rocket rocket = new Rocket(this.getX(), this.getY(), game, calculateRocketAngle());
        System.out.println("initial rocket angle: " + calculateRocketAngle());
        RocketMovingAnimation rocketMovingAnimation = new RocketMovingAnimation(rocket, FlightController.anchorPane);
        rocketMovingAnimation.play();
        rocket.rocketMovingAnimation = rocketMovingAnimation;

    }

    public boolean isFlightClose() {
        double xFlight = game.flight.getX();
        double yFlight = game.flight.getY();
        double xMig = this.getX();
        double yMig = this.getY();
        double dx = xFlight - xMig;
        double dy = yFlight - yMig;
//        System.out.println(Math.sqrt(dx * dx + dy * dy) + " < " + attackRadius);
        return Math.sqrt(dx * dx + dy * dy) < attackRadius;
    }

    private double calculateRocketAngle() {
        double xFlight = game.flight.getX();
        double yFlight = game.flight.getY();
        double xMig = this.getX();
        double yMig = this.getY();
        double dx = xFlight - xMig;
        double dy = yFlight - yMig;
//        System.out.println("dx:" + dx);dd
        return (-1) * Math.toDegrees(Math.atan(dx / dy));
    }

}

