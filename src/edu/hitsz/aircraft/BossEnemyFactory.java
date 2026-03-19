package edu.hitsz.aircraft;

import edu.hitsz.application.ImageManager;
import edu.hitsz.application.Main;

public class BossEnemyFactory implements EnemyFactory{
    @Override
    public BossEnemy createEnemy(int Hp, int Speed) {
        int locationX = (int) (Math.random() * (Main.WINDOW_WIDTH - ImageManager.BOSS_ENEMY_IMAGE.getWidth()));
        int locationY = (int) (Main.WINDOW_HEIGHT * 0.15);
        int speedX;
        do {
            speedX = (int)(Math.random() * 11) - 5;
        }while(speedX == 0);
        int speedY = 0;
        int score = 100;
        return new BossEnemy(locationX, locationY, speedX, speedY, Hp, score);
    }
}
