package edu.hitsz.prop;

import edu.hitsz.aircraft.HeroAircraft;
import edu.hitsz.application.MusicManager;
import edu.hitsz.strategy.CircleShoot;  // 假设有超级散射策略
import edu.hitsz.strategy.DirectShoot;

public class SuperFireProp extends BaseProp implements Runnable {

    private static final int DURATION = 8000;  // 持续8秒
    private HeroAircraft hero;
    private Thread effectThread;

    protected SuperFireProp(int locationX, int locationY, int speedX, int speedY){
        super(locationX, locationY, speedX, speedY);
    }

    @Override
    public void activate(HeroAircraft hero){
        this.hero = hero;

        // 播放道具获得音效
        MusicManager.playGetSupply();

        // 设置超级散射策略
        hero.setShootStrategy(new CircleShoot());
        System.out.println("SuperFireSupply active!");

        vanish();

        // 启动定时恢复线程
        effectThread = new Thread(this);
        effectThread.start();
    }

    @Override
    public void run() {
        try {
            // 等待持续时间
            Thread.sleep(DURATION);

            // 恢复直射策略
            hero.setShootStrategy(new DirectShoot());
            System.out.println("SuperFireSupply effect ended, restored to StraightShoot!");

        } catch (InterruptedException e) {
            System.err.println("SuperFireProp effect thread interrupted");
            e.printStackTrace();
        }
    }
}