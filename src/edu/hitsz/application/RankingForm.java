package edu.hitsz.application;

import edu.hitsz.Dao.Record;
import edu.hitsz.Dao.RecordDao;
import edu.hitsz.Dao.RecordDaoImpl;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.List;

/**
 * 排行榜界面
 */
public class RankingForm extends JDialog {
    private JPanel rootPanel;
    private JTable rankingTable;
    private JScrollPane scrollPane;
    private JButton deleteButton;
    //private JButton restartButton;
    private JLabel titleLabel;
    private JLabel difficultyLabel;
    private JPanel topPanel;
    private JPanel buttonPanel;

    private DefaultTableModel tableModel;
    private RecordDao recordDao;
    private String difficulty;
    private int currentScore;
    private boolean shouldRestart = false;

    public RankingForm(JFrame parent, String difficulty, int score) {
        super(parent, "Aircraft War - 排行榜", true); // 模态对话框

        this.difficulty = difficulty;
        this.currentScore = score;
        this.recordDao = new RecordDaoImpl(difficulty);

        // 初始化根面板
        rootPanel = new JPanel(new BorderLayout(10, 10));
        rootPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // 创建顶部面板
        topPanel = new JPanel(new BorderLayout());
        titleLabel = new JLabel("排 行 榜", JLabel.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        titleLabel.setForeground(new Color(0, 102, 204));

        difficultyLabel = new JLabel("难度: " + difficulty, JLabel.CENTER);
        difficultyLabel.setFont(new Font("SansSerif", Font.PLAIN, 16));

        topPanel.add(titleLabel, BorderLayout.NORTH);
        topPanel.add(difficultyLabel, BorderLayout.SOUTH);
        topPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        // 初始化表格
        initTable();

        // 创建按钮面板
        buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        deleteButton = new JButton("删除一个记录");

        // 设置按钮样式
        Dimension buttonSize = new Dimension(150, 40);
        deleteButton.setPreferredSize(buttonSize);

        Font buttonFont = new Font("SansSerif", Font.PLAIN, 14);
        deleteButton.setFont(buttonFont);

        buttonPanel.add(deleteButton);

        // 组装界面
        rootPanel.add(topPanel, BorderLayout.NORTH);
        rootPanel.add(scrollPane, BorderLayout.CENTER);
        rootPanel.add(buttonPanel, BorderLayout.SOUTH);

        setContentPane(rootPanel);
        setSize(Main.WINDOW_WIDTH, Main.WINDOW_HEIGHT);
        setResizable(false);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        // 询问是否保存记录
        askToSaveRecord();

        // 加载排行榜数据
        loadRankingData();

        // 添加按钮事件监听
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteSelectedRecord();
            }
        });

    }

    /**
     * 初始化表格
     */
    private void initTable() {
        // 创建表格模型
        String[] columnNames = {"名次", "玩家名", "得分", "记录时间"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        rankingTable = new JTable(tableModel);

        // 设置表格样式
        rankingTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        rankingTable.getTableHeader().setReorderingAllowed(false);
        rankingTable.setRowHeight(30);
        rankingTable.setFont(new Font("SansSerif", Font.PLAIN, 14));
        rankingTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));

        // 设置列宽
        rankingTable.getColumnModel().getColumn(0).setPreferredWidth(60);
        rankingTable.getColumnModel().getColumn(1).setPreferredWidth(120);
        rankingTable.getColumnModel().getColumn(2).setPreferredWidth(80);
        rankingTable.getColumnModel().getColumn(3).setPreferredWidth(180);

        // 设置居中显示
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < 4; i++) {
            rankingTable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        // 添加到滚动面板
        scrollPane = new JScrollPane(rankingTable);
    }

    /**
     * 询问是否保存记录
     */
    private void askToSaveRecord() {
        String message = "游戏结束！你的得分为 " + currentScore + "\n是否保存本次游戏记录？";
        int option = JOptionPane.showConfirmDialog(
                this,
                message,
                "游戏结束",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (option == JOptionPane.YES_OPTION) {
            String playerName = JOptionPane.showInputDialog(
                    this,
                    "请输入玩家名字：",
                    "输入玩家名",
                    JOptionPane.PLAIN_MESSAGE
            );

            if (playerName != null && !playerName.trim().isEmpty()) {
                Record newRecord = new Record(playerName.trim(), currentScore, new java.util.Date());
                recordDao.addRecord(newRecord);
                JOptionPane.showMessageDialog(
                        this,
                        "记录已保存！",
                        "提示",
                        JOptionPane.INFORMATION_MESSAGE
                );
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "未输入玩家名，记录未保存",
                        "提示",
                        JOptionPane.WARNING_MESSAGE
                );
            }
        }
    }

    /**
     * 加载排行榜数据
     */
    private void loadRankingData() {
        tableModel.setRowCount(0);
        List<Record> records = recordDao.getAllRecords();
        SimpleDateFormat sdf = new SimpleDateFormat("MM-dd HH:mm:ss");

        for (int i = 0; i < records.size(); i++) {
            Record record = records.get(i);
            Object[] rowData = {
                    i + 1,
                    record.getPlayerName(),
                    record.getScore(),
                    sdf.format(record.getTime())
            };
            tableModel.addRow(rowData);
        }

        if (records.isEmpty()) {
            Object[] emptyRow = {"--", "暂无记录", "--", "--"};
            tableModel.addRow(emptyRow);
        }
    }

    /**
     * 删除选中的记录
     */
    private void deleteSelectedRecord() {
        int selectedRow = rankingTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "请先选择要删除的记录！",
                    "提示",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        List<Record> records = recordDao.getAllRecords();
        if (records.isEmpty() || selectedRow >= records.size()) {
            JOptionPane.showMessageDialog(
                    this,
                    "无法删除该记录！",
                    "错误",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "是否确认删除该记录？",
                "确认删除",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            Record recordToDelete = records.get(selectedRow);
            recordDao.deleteRecord(recordToDelete);
            loadRankingData();
            JOptionPane.showMessageDialog(
                    this,
                    "删除成功！",
                    "提示",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    /**
     * 是否需要重新开始游戏
     */
    public boolean shouldRestart() {
        return shouldRestart;
    }
}