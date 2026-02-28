package Controller;

import Model.Bomb;
import Model.Enemy;
import Model.Profile;
import Model.Rocket;
import View.GameLauncher;
import View.HelloMenu;
import View.MainMenu;
import View.SettingMenu;
import javafx.scene.Node;
import javafx.scene.control.Alert;

import java.util.Set;

import static Controller.FlightController.*;
import static View.GameLauncher.wave;

public class GameController {
    public static GameLauncher gameLauncher;

    public static void updatePlayerScores() {
        Profile.getCurrentProfile().getUser().setKills(Profile.getCurrentProfile().getUser().getKills() + gameLauncher.game.allKills);
        Profile.getCurrentProfile().getUser().setKillsMultipleLevel(Profile.getCurrentProfile().getUser().getKillsMultipleLevel() + (gameLauncher.game.allKills * gameLauncher.game.getLevelInInt()));
        Profile.getCurrentProfile().getUser().setScore(Profile.getCurrentProfile().getUser().getScore() + (gameLauncher.game.allKills * 100));
        Profile.getCurrentProfile().getUser().setAllShoots(Profile.getCurrentProfile().getUser().getAllShoots() + gameLauncher.game.allShoots);
        Profile.getCurrentProfile().getUser().setAccuracy((double) Profile.getCurrentProfile().getUser().getKills() / Profile.getCurrentProfile().getUser().getAllShoots());

    }

    public static void eraseObjectsFromScene() {
        gameLauncher.game.enemies.getChildren().clear();
        gameLauncher.game.rockets.getChildren().clear();
        gameLauncher.game.bombs.getChildren().clear();
//        anchorPane.getChildren().remove(gameLauncher.game.flight);
    }

    public static void endGame() {
        GameLauncher.isGameStarted = false;
        GameLauncher.isPaused = false;
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("wave passed");
        String contextAlert = "you passed wave:" + wave + "\n accuracy: " + gameLauncher.game.getAccuracy();
        contextAlert += "\n level: " + SettingMenu.level;
        alert.setContentText(contextAlert);
        alert.setOnCloseRequest(dialogEvent -> {
            System.out.println("waiting ended");
            gameLauncher.stopTheMusic();
            eraseObjectsFromScene();
            endAnimationsAndMusic();
            wave = 1;
        });
        alert.show();

        try {
            MainMenu.getInstance().start(HelloMenu.stage);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void gameOver() {
        GameLauncher.isGameStarted = false;
        GameLauncher.isPaused = false;
        GameController.updatePlayerScores();
        gameOverMessage().setOnCloseRequest(dialogEvent -> {
            eraseObjectsFromScene();
            endAnimationsAndMusic();
        });
        try {
            MainMenu.getInstance().start(HelloMenu.stage);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        wave = 1;
    }

    private static Alert gameOverMessage() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Game Over");
        String context = "you lose the game ): in wave :" + wave;
        context += "\n kills : " + gamelauncher.game.allKills;
        context += "\n allShoots : " + gamelauncher.game.allShoots;
        context += "\n accuracy : " + gamelauncher.game.getAccuracy();
        alert.setContentText(context);
        alert.show();
        return alert;
    }

    public static void runNextWave() {
        System.out.println(wave);
        if (wave >= 3) {
            GameController.updatePlayerScores();
            winTheWave();
            endGame();
            return;
        }
        wave++;
        gameLauncher.launchWave(wave);
    }

    public static void skipWave() {
        GameLauncher.isPaused = false;
        GameController.endAnimationsAndMusic();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("you skipped wave: " + wave);
        alert.show();
        alert.setOnCloseRequest(dialogEvent -> {
            GameController.eraseObjectsFromScene();
            GameController.runNextWave();
        });
    }

    public static void endAnimationsAndMusic() {
        if (gamelauncher.mediaPlayer != null)
            gamelauncher.mediaPlayer.stop();
        gameLauncher.game.flight.flightMovingAnimation.stop();
        for (Node child : gameLauncher.game.rockets.getChildren()) {
            Rocket rocket = (Rocket) child;
            rocket.rocketMovingAnimation.stop();
        }
        for (Node child : gameLauncher.game.bombs.getChildren()) {
            Bomb bomb = (Bomb) child;
            bomb.bombMovingAnimation.stop();
        }
        for (Node child : gameLauncher.game.enemies.getChildren()) {
            Enemy enemy = (Enemy) child;
            if (enemy.enemyMovingAnimation != null) enemy.enemyMovingAnimation.stop();
        }
    }

    public static void givingBonus(Enemy enemy) {

        if (enemy.type.equals("strongHold"))
            gameLauncher.game.remainingCluster++;
        if (enemy.type.equals("building"))
            gameLauncher.game.remainingRadioActive++;
    }

    public static void winTheWave() {
        if (!GameLauncher.isGameStarted)
            return;
        gamelauncher.game.isLastMigReleased = false;
        gamelauncher.game.isLastTankReleased = false;
        GameController.endAnimationsAndMusic();
        GameController.eraseObjectsFromScene();
        if (wave == 3) {
            GameController.updatePlayerScores();
            endGame();
            return;
        }
        showPassingWaveMessage();


    }

    private static void showPassingWaveMessage() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("wave passed");
        String contextAlert = "you passed wave:" + wave + "\n accuracy: " + gameLauncher.game.getAccuracy();
        contextAlert += "\n level: " + SettingMenu.level;
        alert.setContentText(contextAlert);
        alert.setOnCloseRequest(dialogEvent -> {
            System.out.println("waiting ended");
            GameController.runNextWave();
        });
        alert.show();
    }
}
