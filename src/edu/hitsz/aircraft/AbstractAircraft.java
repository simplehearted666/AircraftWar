package edu.hitsz.aircraft;

import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.basic.AbstractFlyingObject;
import edu.hitsz.strategy.ShootStrategy;

import java.util.List;

/**
 * 所有种类飞机的抽象父类：
 * 敌机（BOSS, ELITE, MOB），英雄飞机
 *
 * @author hitsz
 */
public abstract class AbstractAircraft extends AbstractFlyingObject {
    /**
     * 生命值
     */
    protected int maxHp;
    protected int hp;
    private ShootStrategy strategy;
    private int score;

    public AbstractAircraft(int locationX, int locationY, int speedX, int speedY, int hp,
                            ShootStrategy strategy, int score) {
        super(locationX, locationY, speedX, speedY);
        this.hp = hp;
        this.maxHp = hp;
        this.strategy = strategy;
        this.score = score;
    }

    public void decreaseHp(int decrease){
        hp -= decrease;
        if(hp <= 0){
            hp=0;
            vanish();
        }
    }

    public int getHp() {
        return hp;
    }
    public int getMaxHp(){return maxHp;}


    public void setShootStrategy(ShootStrategy strategy) {
        this.strategy = strategy;
    }

    public List<BaseBullet> shoot() {
        return strategy.shootOption(this);
    }

    public int getScore() {return score;}

    public abstract void update();
}


