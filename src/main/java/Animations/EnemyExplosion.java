package Animations;

import Model.Enemy;
import Model.Truck;
import View.GameLauncher;
import javafx.animation.Transition;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.image.Image;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.ImagePattern;
import javafx.util.Duration;

import java.io.File;

public class EnemyExplosion extends Transition {
    public static GameLauncher gameLauncher;
    int numberOfFrames;
    String type;
    public Enemy enemy;

    public EnemyExplosion(Enemy enemy, int numberOfFrames, String type) {
        this.numberOfFrames = numberOfFrames;
        this.enemy = enemy;
        this.type = type;
        setSound();
        enemy.isBurning = true;
        this.setCycleCount(1);
        this.setCycleDuration(Duration.millis(1000));
    }

    private void setSound() {
        String musicFile = "src/main/resources/Sound/explosion.mp3"; // Replace with the path to your audio file
        Media sound = new Media(new File(musicFile).toURI().toString());

        MediaPlayer mediaPlayer = new MediaPlayer(sound);

        mediaPlayer.play();
    }

    @Override
    protected void interpolate(double v) {
        if (!GameLauncher.isGameStarted)
            return;
        int number = 1;
        if (0 <= v && v <= 0.33) number = 1;
        else if (0.33 < v && v <= 0.66) number = 2;
        else if (0.66 < v && v <= 1) number = 3;
        String address = "/PNG/assets/dead" + type + number + ".png";
        increaseSize();
        enemy.setFill(new ImagePattern(new Image(getClass().getResource(address).toExternalForm())));
        this.setOnFinished(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                System.out.println(enemy.type + " " + "dead");
                if (enemy.enemyMovingAnimation != null)
                    enemy.enemyMovingAnimation.stop();
                gameLauncher.game.enemies.getChildren().remove(enemy);
            }
        });
    }

    private void increaseSize() {
        enemy.setHeight(enemy.getHeight() + 0.5);
        enemy.setWidth(enemy.getWidth() + 0.5);
    }
}
