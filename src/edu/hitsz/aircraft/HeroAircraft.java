package edu.hitsz.aircraft;

import edu.hitsz.application.ImageManager;
import edu.hitsz.application.Main;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.bullet.HeroBullet;
import edu.hitsz.strategy.DirectShoot;
import edu.hitsz.strategy.ShootStrategy;

import java.util.LinkedList;
import java.util.List;

public class HeroAircraft extends AbstractAircraft{

    private static int locationX = Main.WINDOW_WIDTH/2;
    private static int locationY = Main.WINDOW_HEIGHT - ImageManager.HERO_IMAGE.getHeight();
    private static int speedX = 0;
    private static int speedY = 0;
    private static int hp = 2000;

    /**
     * @param locationX 英雄机位置x坐标
     * @param locationY 英雄机位置y坐标
     * @param speedX 英雄机射出的子弹的基准速度（英雄机无特定速度）
     * @param speedY 英雄机射出的子弹的基准速度（英雄机无特定速度）
     * @param hp    初始生命值
     */

    private HeroAircraft(int locationX, int locationY, int speedX, int speedY, int hp) {
        super(locationX, locationY, speedX, speedY, hp, new DirectShoot(), 0);
    }

    @Override
    public void forward() {
        // 英雄机由鼠标控制，不通过forward函数移动
    }

    private volatile static HeroAircraft hero;
    public static HeroAircraft getHero(){
        if(hero == null){
            synchronized(HeroAircraft.class){
                if(hero == null){
                    hero = new HeroAircraft(locationX, locationY, speedX, speedY, hp);
                }
            }
        }
        return hero;
    }

    @Override
    public void update(){}

}
