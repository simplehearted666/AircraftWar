package edu.hitsz.prop;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.aircraft.HeroAircraft;
import edu.hitsz.application.MusicManager;

import java.util.ArrayList;
import java.util.List;

public class BombProp extends BaseProp{
    private List<AbstractAircraft> enemies;
    protected BombProp (int locationX, int locationY, int speedX, int speedY){
        super(locationX, locationY, speedX, speedY);
    }

    @Override
    public void setEnemies(List<AbstractAircraft> enemies) {
        this.enemies = enemies;
    }

    @Override
    public void addEnemy(AbstractAircraft enemy) {
        enemies.add(enemy);
    }

    @Override
    public void removeEnemy(AbstractAircraft enemy) {
        enemies.remove(enemy);
    }

    @Override
    public void activate(HeroAircraft hero){
        // 播放爆炸音效
        MusicManager.playBomb();
        if (enemies != null) {
            for (AbstractAircraft enemy : enemies) {
                if (!enemy.notValid()) {
                    enemy.update();
                }
            }
        }

        System.out.println("BombSupply active!");
        vanish();
    }

}
