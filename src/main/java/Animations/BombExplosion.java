package Animations;

import Model.Bomb;
import View.GameLauncher;
import javafx.animation.Transition;
import javafx.scene.image.Image;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.ImagePattern;
import javafx.util.Duration;

import java.io.File;

public class BombExplosion extends Transition {
    public Bomb bomb;

    public BombExplosion(Bomb bomb) {
        this.bomb = bomb;
        setCycleCount(1);
        setCycleDuration(Duration.millis(1000));
        setSound();
    }

    private void setSound() {
        String musicFile = "src/main/resources/Sound/explosion.mp3"; // Replace with the path to your audio file
        Media sound = new Media(new File(musicFile).toURI().toString());

        // Create a MediaPlayer object
        MediaPlayer mediaPlayer = new MediaPlayer(sound);

        // Play the music
        mediaPlayer.play();
    }

    @Override
    protected void interpolate(double v) {
        if(!GameLauncher.isGameStarted)
            return;
        int number = 1;
        if (0 <= v && v <= 0.2) number = 1;
        else if (0.2 < v && v <= 0.4) number = 2;
        else if (0.4 < v && v <= 0.6) number = 3;
        else if (0.6 < v && v <= 0.8) number = 4;
        else if (0.8 < v && v <= 1) number = 5;
        String address = "/PNG/assets/" + bomb.type + "blast" + number + ".png";
//        System.out.println(address);
        bomb.setRadius(bomb.getRadius() + 0.5);
        bomb.setFill(new ImagePattern(new Image(getClass().getResource(address).toExternalForm())));


    }
}
