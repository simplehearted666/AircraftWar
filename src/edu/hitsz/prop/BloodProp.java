package edu.hitsz.prop;
import edu.hitsz.aircraft.HeroAircraft;
import edu.hitsz.application.MusicManager;


public class BloodProp extends BaseProp {
        private int recover;

        protected BloodProp(int locationX, int locationY, int speedX, int speedY, int recover){
            super(locationX, locationY, speedX, speedY);
            this.recover = recover;
        }

        @Override
        public void activate(HeroAircraft hero){
            // 播放道具获得音效
            MusicManager.playGetSupply();

            int diff = hero.getMaxHp() - hero.getHp();
            if(diff< recover){
                hero.decreaseHp(-diff);
            }
            else{
                hero.decreaseHp(-recover);
            }
            vanish();
        }

        public int getRecover(){return recover;}
}
