package edu.hitsz.aircraft;

import edu.hitsz.application.ImageManager;
import edu.hitsz.application.Main;

public class ElitePlusEnemyFactory implements EnemyFactory{
    @Override
    public ElitePlusEnemy createEnemy(int Hp, int Speed) {
        int locationX = (int)(Math.random() * (Main.WINDOW_WIDTH - ImageManager.ELITE_PLUS_ENEMY_IMAGE.getWidth()));
        int locationY = (int)(Math.random() * Main.WINDOW_HEIGHT * 0.05);
        int speedX;
        do {
            speedX = (int)(Math.random() * 7) - 3;
        }while(speedX == 0);
        int score = 40;
        return new ElitePlusEnemy(locationX, locationY, speedX, Speed, Hp, score);
    }
}
