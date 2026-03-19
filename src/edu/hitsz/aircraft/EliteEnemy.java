package edu.hitsz.aircraft;

import edu.hitsz.application.Main;
import edu.hitsz.strategy.DirectShoot;


public class EliteEnemy extends AbstractAircraft {
    protected EliteEnemy(int locationX, int locationY, int speedX, int speedY, int hp, int score){
        super(locationX, locationY, speedX, speedY, hp, new DirectShoot(), score);
    }

    @Override
    public void forward() {
        super.forward();
        if (locationY >= Main.WINDOW_HEIGHT) {
            vanish();
        }
    }

    @Override
    public void update() {
        vanish();
    }
}
