package Controller;

import Animations.BombMovingAnimation;
import Animations.FlightExplosion;
import Model.*;
import View.GameLauncher;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.ImagePattern;

import static View.GameLauncher.wave;


public class FlightController {
    public static FlightController instance;
    public static GameLauncher gamelauncher;

    public static FlightController getInstance() {
        if (instance == null) return new FlightController();
        return instance;
    }


    public static AnchorPane anchorPane;

    public static Flight flight;
    private double rotateValue = 10.00;


    public static AnchorPane getAnchorPane() {
        return anchorPane;
    }

    public static Flight getFlight() {
        return flight;
    }

    public static void setInstance(FlightController instance) {
        FlightController.instance = instance;
    }


    public static void setAnchorPane(AnchorPane anchorPane) {
        FlightController.anchorPane = anchorPane;
    }

    public static void setFlight(Flight flight) {
        FlightController.flight = flight;
    }

    public void move(double vx, double vy) {
        if (gamelauncher.game.enemies.getChildren().isEmpty()) {
            if (wave == 3 && gamelauncher.game.migsKilled >= 3) {
                GameController.winTheWave();
                return;
            }
//            if (GameLauncher.wave >= 2 && gamelauncher.game.tanksKilled < 3) return;
//            if (GameLauncher.wave == 3 && gamelauncher.game.migsKilled < 3) return;

            if (!checkIsThereEnemyYet()) {
                GameController.winTheWave();
                return;
            }
        }
        if (flight.isBurning || GameLauncher.isPaused || !GameLauncher.isGameStarted) return;
        if (hitFloor()) {
            explodeTheFlight();
            flight.isBurning = true;
            return;
        }
        if (hitTopWall()) {
            if (flight.getAngle() == 90) {
                flight.setAngle(270);
                flight.setY(flight.getY() + 3);
                return;
            }
            flight.setAngle(360 - flight.getAngle());
            flight.setY(flight.getY() + 3);
        }
        if (hitLeftWall()) transformFromLeftToRight();
        if (hitRightWall()) transformFromRightTOLeft();
//        System.out.println("xflight: " + flight.getX() + "   yflight: " + flight.getY() + " o: " + this);
        flight.setX(flight.getX() + vx);
        flight.setY(flight.getY() + vy);
        flight.setRotate(360 - flight.getAngle());

    }

    private boolean checkIsThereEnemyYet() {
        if (wave >= 2 && !gamelauncher.game.isLastTankReleased) return true;
        if (wave >= 3 && !gamelauncher.game.isLastMigReleased) return true;
        return false;
    }


    private boolean hitFloor() {
        if (GameLauncher.getInstance().flightTransition != null) GameLauncher.getInstance().flightTransition.stop();
        return flight.getY() > Game.HEIGHT - 100;
    }

    private boolean hitTopWall() {
        return flight.getY() < -5;
    }


    public void explodeTheFlight() {
        if (flight.isBurning) return;
        System.out.println(flight.remainingRespawns);
        FlightExplosion flightExplosion = new FlightExplosion(gamelauncher.game.flight);
        flightExplosion.play();
        flightExplosion.setOnFinished(event -> {
            flight.isBurning = false;
            if (flight.remainingRespawns >= 0) respawnFlight();
            else {
                GameController.endAnimationsAndMusic();
                GameController.gameOver();
            }
        });
        gamelauncher.game.flight.flightMovingAnimation.pause();
        decreaseRemainRespawn();
    }

    private void respawnFlight() {
        flight.setX(800);
        flight.setY(20);
        flight.setHeight(Flight.HEIGHT);
        flight.setWidth(Flight.WIDTH);
        Image flightImage = new Image(getClass().getResource("/PNG/assets/plane2.png").toExternalForm());
        flight.setFill(new ImagePattern(flightImage));
        flight.isBurning = false;
        gamelauncher.game.flight.flightMovingAnimation.play();
    }


    private void transformFromLeftToRight() {
        flight.setX(Game.WIDTH);
    }

    private void transformFromRightTOLeft() {
        flight.setX(-20);
    }

    private boolean hitRightWall() {
        return flight.getX() > Game.WIDTH;
    }

    private boolean hitLeftWall() {
        return flight.getX() < -20;
    }


    public void setTheFlightKeyControllers() {
        anchorPane.setOnKeyPressed(keyEvent -> {
            flight.requestFocus();
            if (keyEvent.getCode().equals(KeyCode.RIGHT)) flight.setX(flight.getX() + 10);
            if (keyEvent.getCode().equals(KeyCode.LEFT)) flight.setX(flight.getX() - 10);
            if (keyEvent.getCode().equals(KeyCode.UP)) flight.setY(flight.getY() - 10);
            if (keyEvent.getCode().equals(KeyCode.DOWN)) flight.setY(flight.getY() + 10);

            if (keyEvent.getCode().equals(flight.rotateRight)) {
                if (flight.getTheAngleArea() < 3) flight.setAngle(flight.getAngle() - rotateValue);
                if (flight.getTheAngleArea() > 2) flight.setAngle(flight.getAngle() + rotateValue);
            }
            if (keyEvent.getCode().equals(flight.rotateLeft)) {
                if (flight.getTheAngleArea() < 3) flight.setAngle(flight.getAngle() + rotateValue);
                if (flight.getTheAngleArea() > 2) flight.setAngle(flight.getAngle() - rotateValue);
            }
            if (keyEvent.getCode().equals(flight.rotateUp)) {
                if (flight.getTheAngleArea() == 1 || flight.getTheAngleArea() == 4)
                    flight.setAngle(flight.getAngle() + rotateValue);
                if (flight.getTheAngleArea() == 3 || flight.getTheAngleArea() == 2)
                    flight.setAngle(flight.getAngle() - rotateValue);
            }
            if (keyEvent.getCode().equals(flight.rotateDown)) {
                if (flight.getTheAngleArea() == 1 || flight.getTheAngleArea() == 4)
                    flight.setAngle(flight.getAngle() - rotateValue);
                if (flight.getTheAngleArea() == 3 || flight.getTheAngleArea() == 2)
                    flight.setAngle(flight.getAngle() + rotateValue);
//                System.out.println(anchorPane);
            }
            if (keyEvent.getCode().equals(flight.shootBomb)) {
                Bomb bomb = new Bomb(flight.getX() + flight.getFlightWidth() / 2, flight.getY() + flight.getFlightHeight() / 2, Bomb.radius, gamelauncher.game, flight.getAngle(), "");
                BombMovingAnimation bombAnimation = new BombMovingAnimation(bomb, anchorPane);
                bombAnimation.play();
                bomb.bombMovingAnimation = bombAnimation;
                gamelauncher.game.allShoots++;
            }
            if (keyEvent.getCode().equals(flight.shootRadioActiveBomb)) {
                if (gamelauncher.game.remainingRadioActive <= 0) return;
                RadioActiveBomb radioActiveBomb = new RadioActiveBomb(flight.getX() + flight.getFlightWidth() / 2, flight.getY() + flight.getFlightHeight() / 2, Bomb.radius, gamelauncher.game, flight.getAngle());
                BombMovingAnimation radioActiveBombAnimation = new BombMovingAnimation(radioActiveBomb, anchorPane);
                radioActiveBombAnimation.play();
                radioActiveBomb.bombMovingAnimation = radioActiveBombAnimation;
                gamelauncher.game.allShoots++;
                gamelauncher.game.remainingRadioActive--;
                gamelauncher.game.gamelauncher.updateRadioActive();
            }
            if (keyEvent.getCode().equals(flight.shootClusterBomb)) {
                if (gamelauncher.game.remainingCluster <= 0) return;
                ClusterBomb clusterBomb = new ClusterBomb(flight.getX() + flight.getFlightWidth() / 2, flight.getY() + flight.getFlightHeight() / 2, Bomb.radius, gamelauncher.game, flight.getAngle());
                BombMovingAnimation clusterAnimation = new BombMovingAnimation(clusterBomb, anchorPane);
                clusterAnimation.play();
                clusterBomb.bombMovingAnimation = clusterAnimation;
                gamelauncher.game.allShoots++;
                gamelauncher.game.remainingCluster--;
                gamelauncher.game.gamelauncher.updateCluster();
            }
            if (keyEvent.getCode().equals(KeyCode.TAB)) {
                System.out.println("0");
                if (gamelauncher.game.iceMode) {
                    gamelauncher.game.disableIceMode();
                    System.out.println("1");
                    return;
                }
//                gamelauncher.game.runIceMode();
                if (gamelauncher.game.canUseIceMode >= 5 && !gamelauncher.game.iceMode) {
                    System.out.println("2");
                    gamelauncher.game.canUseIceMode = 0;
                    gamelauncher.game.gamelauncher.updateCanUseIceMode();
                    gamelauncher.game.runIceMode();
                }
            }
            if (keyEvent.getCode().equals(KeyCode.P)) {
                GameController.skipWave();
            }
            if (keyEvent.getCode().equals(flight.getExtraRadioActive)) {
                gamelauncher.game.remainingRadioActive++;
                gamelauncher.game.gamelauncher.updateRadioActive();

            }
            if (keyEvent.getCode().equals(flight.getExtraCluster)) {
                gamelauncher.game.remainingCluster++;
                gamelauncher.game.gamelauncher.updateCluster();
            }
            if (keyEvent.getCode().equals(flight.getRandomTank)) {
                gamelauncher.game.gamelauncher.createTanks();
            }
            if (keyEvent.getCode().equals(KeyCode.DIGIT2)) {
                increaseRemainRespawn();
            }
            if (keyEvent.getCode().equals(KeyCode.M)) {
                GameController.winTheWave();
            }

        });
    }

    private void increaseRemainRespawn() {
        flight.remainingRespawns++;
        gamelauncher.game.gamelauncher.updateLabelText();
    }

    private void decreaseRemainRespawn() {
        flight.remainingRespawns--;
        gamelauncher.game.gamelauncher.updateLabelText();
    }


}
