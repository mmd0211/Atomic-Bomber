package Model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;

public class RadioActiveBomb extends Bomb {

    public RadioActiveBomb(double centerX, double centerY, double radius, Game game, double angle) {
        super(centerX, centerY, radius, game, angle , "radioactive");
        setBack();
    }

    void setBack() {
        this.setFill(new ImagePattern(new Image(getClass().getResource("/PNG/assets/nukeicon.png").toExternalForm())));
    }

}
