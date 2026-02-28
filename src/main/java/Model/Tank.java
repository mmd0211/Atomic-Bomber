package Model;

import View.SettingMenu;
import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;

public class Tank extends Enemy {

    public static double heightFromGround = 600;
    public static double speed = 0.6;
    public static double easylevelSpeed = 0.6;

    public Tank(double x, double y, double width, double height, Game game) {
        super(x, y, width, height, game, "tank");
        this.setFill(new ImagePattern(new Image(getClass().getResource("/PNG/assets/tank1.png").toExternalForm())));
        this.attackRadius = SettingMenu.tankRadius * (double) getLevelInInt();
        speed = easylevelSpeed * (double) getLevelInInt();

    }

    public int getLevelInInt() {
        if (SettingMenu.level.equals("easy"))
            return 1;
        if (SettingMenu.level.equals("medium"))
            return 2;
        if (SettingMenu.level.equals("hard"))
            return 3;
        return -1;
    }


//    public void move(double vx, double vy) {
//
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
//
//    }

//    private double calculateRocketAngle() {
//        double xFlight = game.flight.getX();
//        double yFlight = game.flight.getY();
//        double xTank = this.getX();
//        double yTank = this.getY();
//        double dx = xFlight - xTank;
//        double dy = yFlight - yTank;
////        System.out.println("dx:" + dx);dd
//        return (-1) * Math.toDegrees(Math.atan(dx / dy));
//    }

//    public boolean isFlightClose() {
//        double xFlight = game.flight.getX();
//        double yFlight = game.flight.getY();
//        double xTank = this.getX();
//        double yTank = this.getY();
//        double dx = xFlight - xTank;
//        double dy = yFlight - yTank;
////        System.out.println(Math.sqrt(dx * dx + dy * dy) + " < " + attackRadius);
//        return Math.sqrt(dx * dx + dy * dy) < attackRadius;
//    }
}
