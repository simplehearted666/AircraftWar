package edu.hitsz.application;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * 难度选择界面
 */
public class DifficultySelectForm extends JDialog {
    private JPanel rootPanel;
    private JButton easyButton;
    private JButton normalButton;
    private JButton hardButton;
    private JComboBox<String> soundComboBox;
    private JLabel soundLabel;
    private JPanel centerPanel;
    private JPanel bottomPanel;

    private String selectedDifficulty = null;
    private boolean soundEnabled = true;
    private boolean confirmed = false;

    public DifficultySelectForm(JFrame parent) {
        super(parent, "Aircraft War - 难度选择", true); // 模态对话框

        // 初始化根面板
        rootPanel = new JPanel(new BorderLayout(10, 10));

        // 创建中心面板，用于放置按钮
        centerPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // 创建按钮
        easyButton = new JButton("简单模式");
        normalButton = new JButton("普通模式");
        hardButton = new JButton("困难模式");

        // 设置按钮大小
        Dimension buttonSize = new Dimension(200, 60);
        easyButton.setPreferredSize(buttonSize);
        normalButton.setPreferredSize(buttonSize);
        hardButton.setPreferredSize(buttonSize);

        // 设置按钮字体
        Font buttonFont = new Font("SansSerif", Font.BOLD, 18);
        easyButton.setFont(buttonFont);
        normalButton.setFont(buttonFont);
        hardButton.setFont(buttonFont);

        // 添加按钮到面板
        gbc.gridy = 0;
        centerPanel.add(easyButton, gbc);
        gbc.gridy = 1;
        centerPanel.add(normalButton, gbc);
        gbc.gridy = 2;
        centerPanel.add(hardButton, gbc);

        // 创建底部面板，用于音效设置
        bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        soundLabel = new JLabel("音效：");
        soundLabel.setFont(new Font("SansSerif", Font.PLAIN, 16));
        soundComboBox = new JComboBox<>(new String[]{"开", "关"});
        soundComboBox.setFont(new Font("SansSerif", Font.PLAIN, 16));
        soundComboBox.setPreferredSize(new Dimension(80, 30));

        bottomPanel.add(soundLabel);
        bottomPanel.add(soundComboBox);

        // 组装界面
        rootPanel.add(centerPanel, BorderLayout.CENTER);
        rootPanel.add(bottomPanel, BorderLayout.SOUTH);

        // 添加空白边距
        rootPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 30, 50));

        setContentPane(rootPanel);
        setSize(Main.WINDOW_WIDTH, Main.WINDOW_HEIGHT);
        setResizable(false);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        // 添加按钮事件监听
        easyButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                selectedDifficulty = "EASY";
                soundEnabled = soundComboBox.getSelectedIndex() == 0;
                confirmed = true;
                dispose();
            }
        });

        normalButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                selectedDifficulty = "NORMAL";
                soundEnabled = soundComboBox.getSelectedIndex() == 0;
                confirmed = true;
                dispose();
            }
        });

        hardButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                selectedDifficulty = "HARD";
                soundEnabled = soundComboBox.getSelectedIndex() == 0;
                confirmed = true;
                dispose();
            }
        });
    }

    /**
     * 获取选择的难度
     */
    public String getSelectedDifficulty() {
        return selectedDifficulty;
    }

    /**
     * 获取音效设置
     */
    public boolean isSoundEnabled() {
        return soundEnabled;
    }

    /**
     * 是否确认选择
     */
    public boolean isConfirmed() {
        return confirmed;
    }
}