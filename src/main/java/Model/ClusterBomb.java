package Model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;

public class ClusterBomb extends Bomb {
    public ClusterBomb(double centerX, double centerY, double radius, Game game, double angle) {
        super(centerX, centerY, radius, game, angle, "cluster");
        setBack();
    }

    void setBack() {
        this.setFill(new ImagePattern(new Image(getClass().getResource("/PNG/assets/clusterbomb.png").toExternalForm())));
    }

}
