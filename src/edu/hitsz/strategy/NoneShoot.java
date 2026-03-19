package edu.hitsz.strategy;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.bullet.BaseBullet;

import java.util.LinkedList;
import java.util.List;

public class NoneShoot implements ShootStrategy{
    @Override
    public List<BaseBullet> shootOption(AbstractAircraft aircraft) {
        return new LinkedList<>();
    }
}
