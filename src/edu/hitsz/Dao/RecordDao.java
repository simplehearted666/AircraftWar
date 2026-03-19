package edu.hitsz.Dao;
import java.util.List;
public interface RecordDao {
    void addRecord(Record record);
    List<Record>  getAllRecords();
    void deleteRecord(Record record);
}
