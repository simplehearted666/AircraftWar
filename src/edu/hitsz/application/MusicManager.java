package edu.hitsz.application;

/**
 * 音效管理器 - 统一管理所有游戏音效
 */
public class MusicManager {

    // 音效文件路径
    private static final String BGM_GAME = "src/videos/bgm.wav";
    private static final String BGM_BOSS = "src/videos/bgm_boss.wav";
    private static final String SOUND_BULLET_HIT = "src/videos/bullet_hit.wav";
    private static final String SOUND_BOMB = "src/videos/bomb_explosion.wav";
    private static final String SOUND_GET_SUPPLY = "src/videos/get_supply.wav";
    private static final String SOUND_GAME_OVER = "src/videos/game_over.wav";

    // 背景音乐线程
    private static MusicThread bgmThread;
    private static MusicThread bossBgmThread;

    // 是否启用音效
    private static boolean soundEnabled = true;

    public static void setSoundEnabled(boolean enabled) {
        soundEnabled = enabled;
        if (!enabled) {
            stopAll();
        }
    }

    public static void playBgm() {
        if (!soundEnabled) return;
        stopBgm();
        bgmThread = new MusicThread(BGM_GAME, true);
        bgmThread.start();
    }

    public static void stopBgm() {
        if (bgmThread != null) {
            bgmThread.stopMusic();
            bgmThread = null;
        }
    }

    public static void playBossBgm() {
        if (!soundEnabled) return;
        stopBgm();
        bossBgmThread = new MusicThread(BGM_BOSS, true);
        bossBgmThread.start();
    }

    public static void stopBossBgm() {
        if (bossBgmThread != null) {
            bossBgmThread.stopMusic();
            bossBgmThread = null;
        }
        playBgm(); // 恢复游戏背景音乐
    }

    public static void playBulletHit() {
        if (!soundEnabled) return;
        new MusicThread(SOUND_BULLET_HIT).start();
    }

    public static void playBomb() {
        if (!soundEnabled) return;
        new MusicThread(SOUND_BOMB).start();
    }

    public static void playGetSupply() {
        if (!soundEnabled) return;
        new MusicThread(SOUND_GET_SUPPLY).start();
    }

    public static void playGameOver() {
        if (!soundEnabled) return;
        stopAll();
        new MusicThread(SOUND_GAME_OVER).start();
    }

    public static void stopAll() {
        stopBgm();
        stopBossBgm();
    }
}
