package edu.hitsz.prop;

import edu.hitsz.aircraft.AbstractAircraft;

public class BombPropFactory implements PropFactory{
    @Override
    public BombProp createProp(AbstractAircraft enemy) {
        int locationX = enemy.getLocationX();
        int locationY = enemy.getLocationY();
        int speedX = 0;
        int speedY = 8;
        return new BombProp(locationX, locationY, speedX, speedY);
    }
}
