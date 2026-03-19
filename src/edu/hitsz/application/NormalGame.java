package edu.hitsz.application;

import javax.swing.*;

public class NormalGame extends AbstractGame {

    private int difficultyLevel = 0;

    public NormalGame(boolean soundEnable, JFrame gameFrame) {
        super(soundEnable, gameFrame);
    }

    @Override
    protected String getDifficultyName() {
        return "NORMAL";
    }

    @Override
    protected int getEnemyMaxNumber() {
        return Math.min(8, 5 + difficultyLevel);
    }

    @Override
    protected int getCycleDuration() {
        return Math.max(400, 600 - difficultyLevel * 50);
    }

    @Override
    protected double getEliteProbability() {
        return Math.min(0.5, 0.3 + difficultyLevel * 0.05);
    }

    @Override
    protected double getElitePlusProbability() {
        return Math.min(0.8, 0.5 + difficultyLevel * 0.1);
    }

    @Override
    protected boolean enableBoss() {
        return true;
    }

    @Override
    protected int getBossHpIncrement() {
        return 0;
    }

    @Override
    protected int getBossScoreThreshold() {
        return 300 + bossSpawnCount * 600;
    }

    @Override
    protected int getMobHp() {
        return Math.min(60, 20 + difficultyLevel * 5);
    }

    @Override
    protected int getEliteHp() {
        return Math.min(90, 40 + difficultyLevel * 5);
    }

    @Override
    protected int getElitePlusHp() {
        return Math.min(120, 80 + difficultyLevel * 5);
    }

    @Override
    protected int getMobSpeed() {
        return Math.min(5, 3 + difficultyLevel);
    }

    @Override
    protected int getEliteSpeed() {
        return Math.min(8, 5 + difficultyLevel);
    }

    @Override
    protected boolean isDifficultyProgressive() {
        return true;
    }

    @Override
    protected void adjustDifficulty() {
        if (time > 0 && time % 30000 == 0) {
            difficultyLevel ++;
            printDifficultyParams();
        }
    }

    @Override
    protected int getHeroShootCycle() {
        return Math.min(500, 300 + difficultyLevel * 50);
    }

    @Override
    protected int getEnemyShootCycle() {
        return Math.max(700, 900 - difficultyLevel * 50);
    }

    private void printDifficultyParams() {
        System.out.println("\n========== 【普通模式】难度提升！ ==========");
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

