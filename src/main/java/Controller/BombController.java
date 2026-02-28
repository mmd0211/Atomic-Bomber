package Controller;

import Animations.*;
import Model.*;
import View.GameLauncher;


public class BombController {
    public static GameLauncher gamelauncher;

    public static void removeBomb(Bomb bomb) {
        gamelauncher.game.bombs.getChildren().remove(bomb);
    }

    public static void explodeEnemy(Enemy enemy, Bomb bomb) {
        if (!enemy.type.equals("tree")) {
            if (enemy.isBurning)
                return;
            gamelauncher.game.allKills++;
        }
        EnemyExplosion enemyExplosion = new EnemyExplosion(enemy, 3, enemy.type);
        enemyExplosion.play();
        explodeBomb(bomb);
        enemyExplosion.setOnFinished(event -> {
            enemy.isBurning = false;
            gamelauncher.game.enemies.getChildren().remove(enemy);
            if (bomb.bombMovingAnimation != null)
                bomb.bombMovingAnimation.stop();
            if (enemy.enemyMovingAnimation != null)
                enemy.enemyMovingAnimation.stop();
        });
        if (enemy.type.equals("mig")) gamelauncher.game.migsKilled++;
        if (enemy.type.equals("tank")) gamelauncher.game.tanksKilled++;
        addKillToUser(enemy);
        GameController.givingBonus(enemy);
    }


    private static void addKillToUser(Enemy enemy) {
        gamelauncher.game.canUseIceMode++;
        gamelauncher.updateCanUseIceMode();
        if (!enemy.type.equals("tree"))
            gamelauncher.updateKills();
    }

    public static void explodeBomb(Bomb bomb) {
//        bomb.bombMovingAnimation.stop();
        bomb.isBurning = true;
        BombExplosion bombExplosion = new BombExplosion(bomb);
        bombExplosion.play();
        bombExplosion.setOnFinished(event -> {
            if (bomb.bombMovingAnimation != null) bomb.bombMovingAnimation.stop();
            removeBomb(bomb);
        });
    }
}
