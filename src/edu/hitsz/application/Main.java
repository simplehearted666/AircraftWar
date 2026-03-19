package edu.hitsz.application;

import javax.swing.*;
import java.awt.*;

/**
 * 程序入口
 * @author hitsz
 */
public class Main {

    public static final int WINDOW_WIDTH = 512;
    public static final int WINDOW_HEIGHT = 768;

    public static void main(String[] args) {

        System.out.println("Hello Aircraft War");
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // 显示难度选择界面
                showDifficultySelect();
            }
        });

    }
    /**
     * 显示难度选择界面
     */
    public static void showDifficultySelect() {
        JFrame tempFrame = new JFrame();
        tempFrame.setSize(0, 0);
        tempFrame.setUndecorated(true);
        tempFrame.setLocationRelativeTo(null);

        DifficultySelectForm selectForm = new DifficultySelectForm(tempFrame);
        selectForm.setVisible(true);

        if (!selectForm.isConfirmed()) {
            System.exit(0);
        }

        String difficulty = selectForm.getSelectedDifficulty();
        boolean soundEnabled = selectForm.isSoundEnabled();

        tempFrame.dispose();

        // 设置背景图
        ImageManager.setBackgroundByDifficulty(difficulty);

        // 启动游戏
        startGame(difficulty, soundEnabled);
    }

    /**
     * 启动游戏
     */
    public static void startGame(String difficulty, boolean soundEnabled) {
        // 获得屏幕的分辨率，初始化 Frame
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        JFrame gameFrame = new JFrame("Aircraft War");
        gameFrame.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        gameFrame.setResizable(false);
        gameFrame.setLocationRelativeTo(null);
        //设置窗口的大小和位置,居中放置
        gameFrame.setBounds(((int) screenSize.getWidth() - WINDOW_WIDTH) / 2, 0,
                WINDOW_WIDTH, WINDOW_HEIGHT);
        // gameFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // 关闭操作由 AbstractGame 中的监听器处理
        AbstractGame game;
        switch (difficulty) {
            case "EASY" :
                game = new EasyGame(soundEnabled, gameFrame);
                break;
            case "NORMAL":
                game = new NormalGame(soundEnabled, gameFrame);
                break;
            case "HARD":
                game = new HardGame(soundEnabled, gameFrame);
                break;
            default:
                game = new NormalGame(soundEnabled, gameFrame);
                break;
        }
        gameFrame.add(game);
        gameFrame.setVisible(true);

        game.action();
    }
}