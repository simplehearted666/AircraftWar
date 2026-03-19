package edu.hitsz.Dao;

import java.util.Date;
import java.io.Serializable;
import java.util.Objects;

public class Record implements Serializable{
    private final String playerName;
    private final int score;
    private final Date time;

    public Record(String playerName, int score, Date time) {
        this.playerName = playerName;
        this.score = score;
        this.time = time;
    }
    public String getPlayerName() {
        return playerName;
    }

    public int getScore() {
        return score;
    }

    public Date getTime() {
        return time;
    }

    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;
        Record record = (Record) o;
        return score == record.score &&
                Objects.equals(playerName, record.playerName) &&
                Objects.equals(time, record.time);
    }
}
