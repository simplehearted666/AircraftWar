package edu.hitsz.application;

import edu.hitsz.Dao.Record;
import edu.hitsz.Dao.RecordDao;
import edu.hitsz.Dao.RecordDaoImpl;
import edu.hitsz.aircraft.*;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.basic.AbstractFlyingObject;
import edu.hitsz.prop.*;
import org.apache.commons.lang3.concurrent.BasicThreadFactory;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;
import java.util.List;
import java.util.concurrent.*;

public abstract class AbstractGame extends JPanel {

    private volatile boolean gamePaused = false; // 游戏暂停标志

    private int backGroundTop = 0;
    private final ScheduledExecutorService executorService;
    private int timeInterval = 40;   // 时间间隔(ms)，控制刷新频率

    private final HeroAircraft heroAircraft;
    private final List<AbstractAircraft> enemyAircrafts;
    private final List<BaseBullet> heroBullets;
    private final List<BaseBullet> enemyBullets;
    private final List<BaseProp> props;

    private int score = 0;
    protected int time = 0;     //当前时刻
    private int cycleTime = 0;
    private boolean gameOverFlag = false;

    private BaseProp prop;
    private PropFactory propFactory;

    private boolean bossActivate = false;
    protected int bossSpawnCount = 0;

    private JFrame gameFrame;

    /**
     * 获取敌机最大数量
     */
    protected abstract int getEnemyMaxNumber();

    /**
     * 获取敌机产生周期(ms)
     */
    protected abstract int getCycleDuration();

    /**
     * 获取英雄机射击周期(ms)
     */
    protected abstract int getHeroShootCycle();

    /**
     * 获取敌机射击周期(ms)
     */
    protected abstract int getEnemyShootCycle();

    /**
     * 获取精英机和超级精英机的产生概率
     */
    protected abstract double getEliteProbability();
    protected abstract double getElitePlusProbability();

    /**
     * 是否启用Boss
     */
    protected abstract boolean enableBoss();

    /**
     * 获取Boss出现分数阈值
     */
    protected abstract int getBossScoreThreshold();

    /**
     * 获取Boss血量增量
     */
    protected abstract int getBossHpIncrement();

    /**
     * 获取各种敌机的血量
     */
    protected abstract int getMobHp();
    protected abstract int getEliteHp();
    protected abstract int getElitePlusHp();

    /**
     * 获取各种敌机的速度
     */
    protected abstract int getMobSpeed();
    protected abstract int getEliteSpeed();

    /**
     * 难度是否随时间增加
     */
    protected abstract boolean isDifficultyProgressive();

    /**
     * 调整难度
     */
    protected void adjustDifficulty() {}

    /**
     * 获取难度名称
     */
    protected abstract String getDifficultyName();

    private int heroShootTime = 0;
    private int enemyShootTime = 0;

    public AbstractGame(boolean soundEnabled, JFrame gameFrame) {
        this.gameFrame = gameFrame;
        MusicManager.setSoundEnabled(soundEnabled);

        /**
         * 单例模式创建英雄机
         */
        heroAircraft = HeroAircraft.getHero();

        enemyAircrafts = new LinkedList<>();
        heroBullets = new LinkedList<>();
        enemyBullets = new LinkedList<>();
        props = new LinkedList<>();

        /**
         * Scheduled 线程池，用于定时任务调度
         * 关于alibaba code guide：可命名的 ThreadFactory 一般需要第三方包
         * apache 第三方库： org.apache.commons.lang3.concurrent.BasicThreadFactory
         */
        this.executorService = new ScheduledThreadPoolExecutor(1,
                new BasicThreadFactory.Builder().namingPattern("game-action-%d").daemon(true).build());

        //启动英雄机鼠标监听
        new HeroController(this, heroAircraft);

        // 窗口主动关闭处理
        setupWindowCloseHandler();
    }

    /**
     * 设置窗口关闭处理器
     */
    private void setupWindowCloseHandler() {
        gameFrame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        gameFrame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                handleWindowClose();
            }
        });
    }

    /**
     * 处理窗口关闭事件
     */
    private void handleWindowClose() {
        //暂停游戏
        gamePaused = true;

        //确认对话框
        int result = JOptionPane.showConfirmDialog(
                gameFrame,
                "确认要退出游戏吗？\n当前分数：" + score,
                "确认退出",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (result == JOptionPane.YES_OPTION) {
            gameOverFlag = true;
            MusicManager.stopAll();
            gameOver();
        }
        else {
            gamePaused = false;
        }
    }


    /**
     * 游戏启动入口，执行游戏逻辑
     */
    public final void action() {
        MusicManager.playBgm();
        // 定时任务：绘制、对象产生、碰撞判定、击毁及结束判定
        Runnable task = () -> {
            // 如果游戏暂停，跳过循环
            if (gamePaused) {
                return;
            }

            time += timeInterval;

            if (isDifficultyProgressive()) {
                adjustDifficulty();
            }
            // 周期性执行（控制频率）
            if (timeCountAndNewCycleJudge()) {
                System.out.println(time);
                // 新敌机产生
                produceEnemy();
            }
            // 飞机射出子弹
            shootAction();

            // 子弹移动
            bulletsMoveAction();

            // 飞机移动
            aircraftsMoveAction();

            //道具移动
            propsMoveAction();

            // 撞击检测
            crashCheckAction();

            // 后处理
            postProcessAction();

            //每个时刻重绘界面
            repaint();

            // 游戏结束检查英雄机是否存活
            if (heroAircraft.getHp() <= 0) {
                gameOver();
            }
        };

        /**
         * 以固定延迟时间进行执行
         * 本次任务执行完成后，需要延迟设定的延迟时间，才会执行新的任务
         */
        executorService.scheduleWithFixedDelay(task, timeInterval, timeInterval, TimeUnit.MILLISECONDS);
    }


    //***********************
    //      Action 各部分
    //***********************

    private boolean timeCountAndNewCycleJudge() {
        cycleTime += timeInterval;
        if (cycleTime >= getCycleDuration()) {
            // 跨越到新的周期
            cycleTime %= getCycleDuration();
            return true;
        } else {
            return false;
        }
    }

    protected void produceEnemy() {
        if (enemyAircrafts.size() < getEnemyMaxNumber()) {
            EnemyFactory enemyFactory;
            AbstractAircraft enemy;

            if (enableBoss() && score >= getBossScoreThreshold() && !bossActivate) {
                bossSpawnCount++;
                int bossHp = 200 + (bossSpawnCount - 1) * getBossHpIncrement();

                enemyFactory = new BossEnemyFactory();
                enemy = enemyFactory.createEnemy(bossHp, 0);

                bossActivate = true;
                MusicManager.playBossBgm();
            }
            else {
                double chance = Math.random();
                if (chance < getEliteProbability()) {
                    enemyFactory = new EliteEnemyFactory();
                    enemy = enemyFactory.createEnemy(getEliteHp(), getEliteSpeed());
                }
                else if (chance < getElitePlusProbability()) {
                    enemyFactory = new ElitePlusEnemyFactory();
                    enemy = enemyFactory.createEnemy(getElitePlusHp(), getEliteSpeed() + 2);
                }
                else {
                    enemyFactory = new MobEnemyFactory();
                    enemy = enemyFactory.createEnemy(getMobHp(), getMobSpeed());
                }
            }

            enemyAircrafts.add(enemy);
        }
    }


    protected void shootAction() {
        /**
         * 敌机射击
         */
        heroShootTime += timeInterval;
        enemyShootTime += timeInterval;
        if (heroShootTime >= getHeroShootCycle()) {
            heroBullets.addAll(heroAircraft.shoot());
            heroShootTime = 0;
        }

        if (enemyShootTime >= getEnemyShootCycle()) {
            for(AbstractAircraft enemy : enemyAircrafts){
                enemyBullets.addAll(enemy.shoot());
            }
            enemyShootTime = 0;
        }

    }

    protected void bulletsMoveAction() {
        for (BaseBullet bullet : heroBullets) {
            bullet.forward();
        }
        for (BaseBullet bullet : enemyBullets) {
            bullet.forward();
        }
    }

    protected void aircraftsMoveAction() {
        for (AbstractAircraft enemyAircraft : enemyAircrafts) {
            enemyAircraft.forward();
        }
    }

    protected void propsMoveAction(){
        for(BaseProp oneprop : props){
            oneprop.forward();
        }
    }


    protected void propGenerate(AbstractAircraft enemyAircraft) {
        double prop_chance = Math.random();
        if(prop_chance < 0.2){
            propFactory = new BloodPropFactory();
        }
        else if(prop_chance >= 0.2 && prop_chance < 0.4){
            propFactory = new BombPropFactory();
        }
        else if(prop_chance >= 0.4 && prop_chance < 0.6){
            propFactory = new FirePropFactory();
        }
        else if(prop_chance >= 0.6 && prop_chance < 0.8){
            propFactory = new SuperFirePropFactory();
        }
        if(prop_chance < 0.8) {
            prop = propFactory.createProp(enemyAircraft);
            prop.setEnemies(enemyAircrafts);
            props.add(prop);
        }
    }

    /**
     * 碰撞检测：
     * 1. 敌机攻击英雄
     * 2. 英雄攻击/撞击敌机
     * 3. 英雄获得补给
     */
    protected void crashCheckAction() {
        /**
         * 敌机子弹攻击英雄
         */
        for (BaseBullet e_bullet : enemyBullets){
            if(e_bullet.notValid()){
                continue;
            }
            if(heroAircraft.crash(e_bullet) || e_bullet.crash(heroAircraft)){
                heroAircraft.decreaseHp(e_bullet.getPower());
                e_bullet.vanish();
            }
        }

        // 英雄子弹攻击敌机
        for (BaseBullet bullet : heroBullets) {
            if (bullet.notValid()) {
                continue;
            }
            for (AbstractAircraft enemyAircraft : enemyAircrafts) {
                if (enemyAircraft.notValid()) {
                    // 已被其他子弹击毁的敌机，不再检测
                    // 避免多个子弹重复击毁同一敌机的判定
                    continue;
                }
                if (enemyAircraft.crash(bullet)) {
                    // 敌机撞击到英雄机子弹
                    // 敌机损失一定生命值
                    enemyAircraft.decreaseHp(bullet.getPower());
                    bullet.vanish();

                    // 播放击中音效
                    MusicManager.playBulletHit();

                    if (enemyAircraft.notValid()) {
                        //  获得分数，产生道具补给
                        score += enemyAircraft.getScore();
                        if(enemyAircraft instanceof EliteEnemy || enemyAircraft instanceof ElitePlusEnemy){
                            propGenerate(enemyAircraft);
                        }
                        if (enemyAircraft instanceof BossEnemy) {
                            // Boss被击毁，停止Boss音乐
                            MusicManager.stopBossBgm();

                            // 掉落三个道具
                            for (int i = 0; i < 3; i++) {
                                propGenerate(enemyAircraft);
                            }
                        }
                    }
                }
                // 英雄机 与 敌机 相撞，均损毁
                if (enemyAircraft.crash(heroAircraft) || heroAircraft.crash(enemyAircraft)) {
                    enemyAircraft.vanish();
                    heroAircraft.decreaseHp(Integer.MAX_VALUE);
                }
            }
        }

        //  我方获得道具，道具生效
        for(BaseProp oneprop : props){
            if(heroAircraft.crash(oneprop) || oneprop.crash(heroAircraft)){
                oneprop.activate(heroAircraft);
            }
        }

    }

    /**
     * 后处理：
     * 1. 删除无效的子弹
     * 2. 删除无效的敌机
     * <p>
     * 无效的原因可能是撞击或者飞出边界
     */
    protected void postProcessAction() {
        for (AbstractAircraft aircraft : enemyAircrafts) {
            if (aircraft instanceof BossEnemy) {
                if(aircraft.notValid() && bossActivate) {
                    bossActivate = false;
                }
            }
        }

        enemyBullets.removeIf(AbstractFlyingObject::notValid);
        heroBullets.removeIf(AbstractFlyingObject::notValid);
        enemyAircrafts.removeIf(AbstractFlyingObject::notValid);
        props.removeIf(AbstractFlyingObject::notValid);

    }

    /**
     * 游戏结束
     */
    protected void gameOver() {
        executorService.shutdown();
        gameOverFlag = true;
        MusicManager.playGameOver();
        System.out.println("Game Over!");

        SwingUtilities.invokeLater(() -> {
            gameFrame.dispose();
            JFrame tempFrame = new JFrame();
            tempFrame.setSize(0, 0);
            tempFrame.setUndecorated(true);
            tempFrame.setLocationRelativeTo(null);

            RankingForm rankingForm = new RankingForm(tempFrame, getDifficultyName(), score);
            rankingForm.setVisible(true);
            tempFrame.dispose();
            System.exit(0);
        });
    }

    //***********************
    //      Paint 各部分
    //***********************

    /**
     * 重写paint方法
     * 通过重复调用paint方法，实现游戏动画
     */
    @Override
    public void paint(Graphics g) {
        super.paint(g);

        // 绘制背景,图片滚动
        g.drawImage(ImageManager.BACKGROUND_IMAGE, 0, this.backGroundTop - Main.WINDOW_HEIGHT, null);
        g.drawImage(ImageManager.BACKGROUND_IMAGE, 0, this.backGroundTop, null);
        this.backGroundTop += 1;
        if (this.backGroundTop == Main.WINDOW_HEIGHT) {
            this.backGroundTop = 0;
        }

        // 先绘制子弹，后绘制飞机
        // 这样子弹显示在飞机的下层
        paintImageWithPositionRevised(g, props); //绘制道具
        paintImageWithPositionRevised(g, enemyBullets);
        paintImageWithPositionRevised(g, heroBullets);

        paintImageWithPositionRevised(g, enemyAircrafts);

        g.drawImage(ImageManager.HERO_IMAGE, heroAircraft.getLocationX() - ImageManager.HERO_IMAGE.getWidth() / 2,
                heroAircraft.getLocationY() - ImageManager.HERO_IMAGE.getHeight() / 2, null);

        //绘制得分和生命值
        paintScoreAndLife(g);

    }

    private void paintImageWithPositionRevised(Graphics g, List<? extends AbstractFlyingObject> objects) {
        if (objects.size() == 0) {
            return;
        }

        for (AbstractFlyingObject object : objects) {
            BufferedImage image = object.getImage();
            assert image != null : objects.getClass().getName() + " has no image! ";
            g.drawImage(image, object.getLocationX() - image.getWidth() / 2,
                    object.getLocationY() - image.getHeight() / 2, null);
        }
    }

    private void paintScoreAndLife(Graphics g) {
        int x = 10;
        int y = 25;
        g.setColor(new Color(16711680));
        g.setFont(new Font("SansSerif", Font.BOLD, 22));
        g.drawString("SCORE:" + this.score, x, y);
        y = y + 20;
        g.drawString("LIFE:" + this.heroAircraft.getHp(), x, y);
    }

}
