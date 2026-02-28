package Model;

import View.GameLauncher;
import View.SettingMenu;
import javafx.scene.Group;
import javafx.scene.Node;

public class Game {
    public GameLauncher gamelauncher;
//    public static Game instance = null;
//
//    public static Game getInstance() {
//        if (instance == null)
//            return new Game();
//        return instance;
//    }

    public Flight flight;
    public int remainingRadioActive = 10;
    public int remainingCluster = 10;
    public int tanksKilled = 0;
    public int migsKilled = 0;
    public boolean isLastMigReleased = false;
    public boolean isLastTankReleased = false;

    public Game(GameLauncher gameLauncher) {
        this.gamelauncher = gameLauncher;
    }

    public final Group bombs = new Group();
    public final Group enemies = new Group();
    public final Group rockets = new Group();
    public static final double WIDTH = 1200;
    public static final double HEIGHT = 700;
    public boolean iceMode = false;
    public int canUseIceMode = 0; // is full when = 5

    //    public boolean isPaused = false;
    public int allKills = 0;
    public int allShoots = 0;

    public void runIceMode() {
        gamelauncher.game.iceMode = true;
        iceMode = true;
        for (Node child : enemies.getChildren()) {
            Enemy enemy = (Enemy) child;
            enemy.iceMode = true;
        }
        for (Node child : this.rockets.getChildren()) {
            Rocket rocket = (Rocket) child;
            rocket.iceMode = true;
        }
    }

    public void disableIceMode() {
        gamelauncher.game.iceMode = false;
        iceMode = false;
        for (Node child : enemies.getChildren()) {
            Enemy enemy = (Enemy) child;
            enemy.iceMode = false;
        }
        for (Node child : this.rockets.getChildren()) {
            Rocket rocket = (Rocket) child;
            rocket.iceMode = false;
        }
    }


    public double getAccuracy() {
        return (double) this.allKills / (double) this.allShoots;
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
}
