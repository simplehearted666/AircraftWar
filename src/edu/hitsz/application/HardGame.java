package edu.hitsz.application;

import javax.swing.*;

public class HardGame extends AbstractGame {

    private int difficultyLevel = 0;

    public HardGame(boolean soundEnable, JFrame gameFrame) {
        super(soundEnable, gameFrame);
    }

    @Override
    protected String getDifficultyName() {
        return "HARD";
    }

    @Override
    protected int getEnemyMaxNumber() {
        return Math.min(15, 10 + difficultyLevel);
    }

    @Override
    protected int getCycleDuration() {
        return Math.max(100, 300 - difficultyLevel * 50);
    }

    @Override
    protected double getEliteProbability() {
        return Math.min(0.6, 0.4 + difficultyLevel * 0.05);
    }

    @Override
    protected double getElitePlusProbability() {
        return Math.min(0.9, 0.6 + difficultyLevel * 0.1);
    }

    @Override
    protected boolean enableBoss() {
        return true;
    }

    @Override
    protected int getBossHpIncrement() {
        return 200;
    }

    @Override
    protected int getBossScoreThreshold() {
        return 200 + bossSpawnCount * 400;
    }

    @Override
    protected int getMobHp() {
        return Math.min(80, 50 + difficultyLevel * 5);
    }

    @Override
    protected int getEliteHp() {
        return Math.min(120, 80 + difficultyLevel * 5);
    }

    @Override
    protected int getElitePlusHp() {
        return Math.min(180, 100 + difficultyLevel * 5);
    }

    @Override
    protected int getMobSpeed() {
        return Math.min(9, 6 + difficultyLevel);
    }

    @Override
    protected int getEliteSpeed() {
        return Math.min(13, 9 + difficultyLevel);
    }

    @Override
    protected boolean isDifficultyProgressive() {
        return true;
    }

    @Override
    protected void adjustDifficulty() {
        if (time > 0 && time % 20000 == 0) {
            difficultyLevel ++;
            printDifficultyParams();
        }
    }

    @Override
    protected int getHeroShootCycle() {
        return Math.min(800, 400 + difficultyLevel * 50);
    }

    @Override
    protected int getEnemyShootCycle() {
        return Math.max(300, 600 - difficultyLevel * 50);
    }

    private void printDifficultyParams() {
        System.out.println("\n========== 【困难模式】难度提升！ ==========");
        System.out.println("难度等级: " + difficultyLevel);
        System.out.println("----------------------------------------");
        System.out.println("敌机最大数量: " + getEnemyMaxNumber());
        System.out.println("敌机产生周期: " + getCycleDuration() + "ms");
        System.out.println("英雄机射击周期: " + getHeroShootCycle() + "ms");
        System.out.println("敌机射击周期: " + getEnemyShootCycle() + "ms");
        System.out.println("----------------------------------------");
        System.out.println("精英机概率: " + String.format("%.2f", getEliteProbability() * 100) + "%");
        System.out.println("精英Plus概率: " + String.format("%.2f", (getElitePlusProbability() - getEliteProbability()) * 100) + "%");
        System.out.println("----------------------------------------");
        System.out.println("普通敌机血量: " + getMobHp());
        System.out.println("精英敌机血量: " + getEliteHp());
        System.out.println("精英Plus血量: " + getElitePlusHp());
        System.out.println("----------------------------------------");
        System.out.println("普通敌机速度: " + getMobSpeed());
        System.out.println("精英敌机速度: " + getEliteSpeed());
        System.out.println("----------------------------------------");
        System.out.println("Boss分数阈值: " + getBossScoreThreshold());
        System.out.println("Boss血量增量: " + getBossHpIncrement());
        System.out.println("=========================================");
    }
}


