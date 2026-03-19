package edu.hitsz.prop;

import edu.hitsz.aircraft.AbstractAircraft;

public class BloodPropFactory implements PropFactory{
    @Override
    public BloodProp createProp(AbstractAircraft enemy) {
        int locationX = enemy.getLocationX();
        int locationY = enemy.getLocationY();
        int speedX = 0;
        int speedY = 8;
        int recover = 30;
        return new BloodProp(locationX, locationY, speedX, speedY, recover);
    }
}
