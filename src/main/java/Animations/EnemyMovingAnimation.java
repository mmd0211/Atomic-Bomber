package Animations;

import Model.Enemy;
import View.GameLauncher;
import javafx.animation.Animation;
import javafx.animation.Transition;
import javafx.scene.layout.AnchorPane;
import javafx.util.Duration;

import static Controller.FlightController.gamelauncher;
import static Controller.GameController.endGame;
import static Controller.GameController.gameOver;

public class EnemyMovingAnimation extends Transition {
    public AnchorPane anchorPane;
    public Enemy enemy;
    public double speed;

    public EnemyMovingAnimation(AnchorPane anchorPane, Enemy enemy, double speed) {
        this.anchorPane = anchorPane;
        this.speed = speed;
        this.enemy = enemy;
        setCycleDuration(Duration.millis(300));
        setCycleCount(-1);
    }

    @Override
    protected void interpolate(double frac) {
        if (GameLauncher.isPaused || !GameLauncher.isGameStarted)
            return;
        double vx = speed;
        double vy = 0;

        if (enemy.stillInStage()) {
            enemy.move(vx, vy);
        }
        else {
            deleteEnemy();
//            endGame();
        }
    }

    private void deleteEnemy() {
        enemy.enemyMovingAnimation.stop();
        gamelauncher.game.enemies.getChildren().remove(enemy);
    }
}
