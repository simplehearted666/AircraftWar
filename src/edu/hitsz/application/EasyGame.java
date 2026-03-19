package edu.hitsz.application;
import javax.swing.*;

public class EasyGame extends AbstractGame {
    public EasyGame(boolean soundEnable, JFrame gameFrame) {
        super(soundEnable, gameFrame);
    }
    @Override
    protected String getDifficultyName() {
        return "EASY";
    }

    @Override
    protected int getEnemyMaxNumber() {
        return 3;
    }

    @Override
    protected int getCycleDuration() {
        return 800;
    }

    @Override
    protected double getEliteProbability() {
        return 0.2;
    }

    @Override
    protected double getElitePlusProbability() {
        return 0.3;
    }

    @Override
    protected boolean enableBoss() {
        return false;
    }

    @Override
    protected int getBossHpIncrement() {
        return 0;
    }

    @Override
    protected int getBossScoreThreshold() {
        return Integer.MAX_VALUE;
    }

    @Override
    protected int getMobHp() {
        return 10;
    }

    @Override
    protected int getEliteHp() {
        return 30;
    }

    @Override
    protected int getElitePlusHp() {
        return 60;
    }

    @Override
    protected int getMobSpeed() {
        return 3;
    }

    @Override
    protected int getEliteSpeed() {
        return 5;
    }

    @Override
    protected boolean isDifficultyProgressive() {
        return false;
    }

    @Override
    protected int getHeroShootCycle() {
        return 200;
    }

    @Override
    protected int getEnemyShootCycle() {
        return 1000;
    }


}
