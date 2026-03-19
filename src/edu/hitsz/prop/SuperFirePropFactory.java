package edu.hitsz.prop;

import edu.hitsz.aircraft.AbstractAircraft;

public class SuperFirePropFactory implements PropFactory{
    @Override
    public BaseProp createProp(AbstractAircraft enemy) {
        int locationX = enemy.getLocationX();
        int locationY = enemy.getLocationY();
        int speedX = 0;
        int speedY = 8;
        return new SuperFireProp(locationX, locationY, speedX, speedY);
    }
}
