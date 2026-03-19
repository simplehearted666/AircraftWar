package edu.hitsz.strategy;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.aircraft.HeroAircraft;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.bullet.EnemyBullet;
import edu.hitsz.bullet.HeroBullet;

import java.util.LinkedList;
import java.util.List;

public class CircleShoot implements ShootStrategy{
    @Override
    public List<BaseBullet> shootOption(AbstractAircraft aircraft) {
        BaseBullet bullet;
        List<BaseBullet> res = new LinkedList<>();
        int direction = 1;
        if (aircraft instanceof HeroAircraft) {
            direction = -1;
        }
        int power = 30;
        int shootNum = 20;
        double angleStep = 2.0 * Math.PI / shootNum;
        double radius = 50;


        for(int i = 0; i < shootNum; i++) {
            double angle = i * angleStep;
            int x = aircraft.getLocationX() + (int)(radius * Math.cos(angle));
            int y = aircraft.getLocationY() + direction * aircraft.getHeight() + (int)(radius * Math.sin(angle));
            int speedX = (int)(3 * Math.cos(angle));
            int speedY = (int)(3 * Math.sin(angle));
            if(aircraft instanceof HeroAircraft) {
                bullet = new HeroBullet(x, y, speedX, speedY, power);
            }
            else {
                bullet = new EnemyBullet(x, y, speedX, speedY, power);
            }
            res.add(bullet);
        }
        return res;
    }
}
