package Model;

import Animations.EnemyMovingAnimation;
import Animations.RocketMovingAnimation;
import Controller.FlightController;
import View.SettingMenu;
import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;

public class Mig extends Enemy {
    public static double y = 80;


    public static double speed = 0.7;
    public static double easylevelSpeed = 0.6;

    public Mig(double x, double y, double width, double height, Game game) {
        super(x, y, width, height, game, "mig");
        this.setFill(new ImagePattern(new Image(getClass().getResource("/PNG/assets/mig1.png").toExternalForm())));
        this.attackRadius = getLevelInInt() * SettingMenu.migRadius;
        speed = easylevelSpeed * (double) getLevelInInt();

    }

    public int getLevelInInt() {
        if (SettingMenu.level.equals("easy")) return 1;
        if (SettingMenu.level.equals("medium")) return 2;
        if (SettingMenu.level.equals("hard")) return 3;
        return -1;
    }

//    @Override
//    public void move(double vx, double vy) {
//        if (!isFlightClose()) isShooted = false;

//        if (stillInStage()) {
//            setX(getX() + vx);
//            setY(getY() + vy);
//        }
//    }

//    public boolean stillInStage() {
//        if (getX() < -10 || getX() > Game.WIDTH) return false;
//        return true;
//
//    }

//    public void shoot() {
//        Rocket rocket = new Rocket(this.getX(), this.getY(), game, calculateRocketAngle());
//        System.out.println("initial rocket angle: " + calculateRocketAngle());
//        RocketMovingAnimation rocketMovingAnimation = new RocketMovingAnimation(rocket, FlightController.anchorPane);
//        rocketMovingAnimation.play();
//        rocket.rocketMovingAnimation = rocketMovingAnimation;
//    }

//    private double calculateRocketAngle() {
//        double xFlight = game.flight.getX();
//        double yFlight = game.flight.getY();
//        double xMig = this.getX();
//        double yMig = this.getY();
//        double dx = xFlight - xMig;
//        double dy = yFlight - yMig;
////        System.out.println("dx:" + dx);dd
//        return (-1) * Math.toDegrees(Math.atan(dx / dy));
//    }

//    public boolean isFlightClose() {
//        double xFlight = game.flight.getX();
//        double yFlight = game.flight.getY();
//        double xMig = this.getX();
//        double yMig = this.getY();
//        double dx = xFlight - xMig;
//        double dy = yFlight - yMig;
////        System.out.println(Math.sqrt(dx * dx + dy * dy) + " < " + attackRadius);
//        return Math.sqrt(dx * dx + dy * dy) < attackRadius;
//    }
}
