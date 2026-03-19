package edu.hitsz.aircraft;

import edu.hitsz.application.ImageManager;
import edu.hitsz.application.Main;

public class EliteEnemyFactory implements EnemyFactory{
    @Override
    public EliteEnemy createEnemy(int Hp, int Speed) {
        int locationX = (int)(Math.random()*(Main.WINDOW_WIDTH - ImageManager.ELITE_ENEMY_IMAGE.getWidth()));
        int locationY = (int)(Math.random()*Main.WINDOW_HEIGHT*0.05);
        int speedX = 0;
        int score = 20;
        return new EliteEnemy(locationX, locationY, speedX, Speed, Hp, score);
    }
}
