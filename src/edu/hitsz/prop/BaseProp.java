package edu.hitsz.prop;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.aircraft.HeroAircraft;
import edu.hitsz.application.Main;
import edu.hitsz.basic.AbstractFlyingObject;

import java.util.List;

public abstract class BaseProp extends AbstractFlyingObject {
    protected BaseProp(int locationX, int locationY, int speedX, int speedY){
        super(locationX, locationY, speedX, speedY);
    }

    @Override
    public void forward(){
        super.forward();
        if(locationX <= 0 || locationX >= Main.WINDOW_WIDTH){
            vanish();
        }
        if(speedY > 0 && locationY >= Main.WINDOW_HEIGHT){
            vanish();
        }
    }

    public abstract void activate(HeroAircraft hero);

    public void setEnemies(List<AbstractAircraft> enemies) {}
    public void addEnemy(AbstractAircraft enemy) {}

    public void removeEnemy(AbstractAircraft enemy) {}
}
