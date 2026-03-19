package edu.hitsz.Dao;
import java.io.*;
import java.util.*;
import java.text.SimpleDateFormat;

public class RecordDaoImpl implements RecordDao {
    private List<Record> records;
    private static final int MAX_RECORDS = 50;
    private String difficulty;  // 当前难度
    private String filePath;    // 根据难度确定的文件路径

    public RecordDaoImpl(String difficulty) {
        this.difficulty = difficulty;
        this.filePath = "ranking_" + difficulty.toLowerCase() + ".dat";
        records = loadRecords();
        System.out.println("加载排行榜文件: " + filePath);
    }

    private List<Record> loadRecords() {
        File file = new File(filePath);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Record>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("加载排行榜失败：" + e.getMessage());
            return new ArrayList<>();
        }
    }


    private void saveRecords() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(records);
        } catch (IOException e) {
            System.err.println("保存排行榜失败：" + e.getMessage());
        }
    }

    private void sortRecord() {
        records.sort((r1, r2) -> {
            // 先按分数降序
            int scoreCompare = r2.getScore() - r1.getScore();
            if (scoreCompare != 0) {
                return scoreCompare;
            }
            // 分数相同时，按时间升序（早的在前）
            return r1.getTime().compareTo(r2.getTime());
        });
    }

    @Override
    public void addRecord(Record record) {
        records.add(record);
        sortRecord();
        if (records.size() > MAX_RECORDS) {
            records = new ArrayList<>(records.subList(0, MAX_RECORDS));
        }
        saveRecords();
    }

    @Override
    public void deleteRecord(Record record) {
        Iterator<Record> iterator = records.iterator();
        while (iterator.hasNext()) {
            Record target = iterator.next();
            if (target.equals(record)) {
                iterator.remove();
                sortRecord();
                saveRecords();
                return;
            }
        }
    }

    @Override
    public List<Record> getAllRecords() {
        return new ArrayList<>(records);
    }
}

