package edu.hitsz.strategy;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.aircraft.HeroAircraft;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.bullet.EnemyBullet;
import edu.hitsz.bullet.HeroBullet;

import java.util.LinkedList;
import java.util.List;

public class ScatterShoot implements ShootStrategy{
    @Override
    public List<BaseBullet> shootOption(AbstractAircraft aircraft) {
        List<BaseBullet> res = new LinkedList<>();
        int direction = 1;
        if(aircraft instanceof HeroAircraft) {
            direction = -1;
        }
        int x = aircraft.getLocationX();
        int y = aircraft.getLocationY() + direction*2;
        int speedX = 0;
        int speedY = aircraft.getSpeedY() + direction*5;
        BaseBullet bullet;
        int shootNum = 3;
        int power = 30;

        for(int i = 0; i< shootNum; i++) {
            if (aircraft instanceof HeroAircraft) {
                bullet = new HeroBullet(x + (i*2 - shootNum + 1)*10, y, speedX + (i*2 - shootNum + 1), speedY, power);
            }
            else {
                bullet = new EnemyBullet(x + (i*2 - shootNum + 1)*10, y, speedX + (i*2 - shootNum + 1), speedY, power);
            }
            res.add(bullet);
        }
        return res;
    }
}
