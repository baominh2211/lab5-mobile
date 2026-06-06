package com.example.fitnesstracker.data.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "step_entries")
public class StepEntry {

    @PrimaryKey(autoGenerate = true)
    private long id;

    @ColumnInfo(name = "steps")
    private final int steps;

    @ColumnInfo(name = "timestamp")
    private final long timestamp;

    public StepEntry(int steps, long timestamp) {
        this.steps = steps;
        this.timestamp = timestamp;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getSteps() {
        return steps;
    }

    public long getTimestamp() {
        return timestamp;
    }
}
