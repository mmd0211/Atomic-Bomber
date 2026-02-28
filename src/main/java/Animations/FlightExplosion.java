package Animations;

import Model.Flight;
import View.GameLauncher;
import javafx.animation.Transition;
import javafx.scene.image.Image;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.ImagePattern;
import javafx.util.Duration;

import java.io.File;

public class FlightExplosion extends Transition {
    private Flight flight;

    public FlightExplosion(Flight flight) {
        this.flight = flight;
        this.setCycleDuration(Duration.millis(1000));
        setCycleCount(1);
        setSound();
    }

    private void setSound() {
        String musicFile = "src/main/resources/Sound/explosion.mp3"; // Replace with the path to your audio file
        Media sound = new Media(new File(musicFile).toURI().toString());

        MediaPlayer mediaPlayer = new MediaPlayer(sound);

        mediaPlayer.play();
    }

    @Override
    protected void interpolate(double frac) {
        if(!GameLauncher.isGameStarted)
            return;

        int frame = (int) Math.abs(frac * 2) + 1;
        String name = "/PNG/assets/fire" + frame + ".png";
//        System.out.println(name);
        increaseSize();
        flight.setFill(new ImagePattern(new Image(getClass().getResource(name).toExternalForm())));
    }

    private void increaseSize() {
        flight.setHeight(flight.getHeight() + 0.5);
        flight.setWidth(flight.getWidth() + 0.5);
    }
}
