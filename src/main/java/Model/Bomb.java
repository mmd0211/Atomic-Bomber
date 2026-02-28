package Model;

import Animations.BombMovingAnimation;
import Controller.BombController;
import View.GameLauncher;
import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;

import java.io.File;

public class Bomb extends Circle {
    public String type;
    public boolean isBurning = false;
    public BombMovingAnimation bombMovingAnimation;
    public static double radius = 5;
    public double speed = 6;
    public Game game;
    private double angle = 0.00;

    public double getAngle() {
        return angle;
    }

    public Bomb(double centerX, double centerY, double radius, Game game, double angle, String type) {
        super(centerX, centerY, radius);
        playEplosionSound();
        this.angle = angle;
        this.game = game;
        this.type = type;
        game.bombs.getChildren().add(this);
        setback();
    }

    private void playEplosionSound() {
        String musicFile = "C:/Users/mohamadreza/java/proj/graphic1/src/main/resources/Sound/shoot.mp3"; // Replace with the path to your audio file
        Media sound = new Media(new File(musicFile).toURI().toString());

        MediaPlayer mediaPlayer = new MediaPlayer(sound);

        mediaPlayer.play();
    }

    private void setback() {
        this.setFill(new ImagePattern(new Image(getClass().getResource("/PNG/assets/bombicon.png").toExternalForm())));
    }

    public void move(double vx, double vy) {
        if (isBurning || GameLauncher.isPaused) return;
        if (this.hitFloor()) BombController.explodeBomb(this);
        if (hasCollisionWithEnemy()) {
            System.out.println("yes");
            return;
        }
        if (stillInStage()) {
            this.setCenterX(this.getCenterX() + vx);
            this.setCenterY(this.getCenterY() + vy);
        }


    }

    private boolean hitFloor() {
        return this.getCenterY() > Game.HEIGHT - 40;
    }

    private boolean hasCollisionWithEnemy() {
        for (Node enemiesChild : game.enemies.getChildren()) {
            if (this.getBoundsInParent().intersects(enemiesChild.getBoundsInParent())) {
                BombController.explodeEnemy((Enemy) enemiesChild, this);
                break;
            }
        }
        return false;
    }

    public boolean stillInStage() {
        if (getCenterX() < 0 || getCenterX() > Game.WIDTH || getCenterY() < 0 || getCenterY() > Game.HEIGHT)
            return false;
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
}

