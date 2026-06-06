package com.example.fitnesstracker.data.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.fitnesstracker.data.entity.StepEntry;

import java.util.List;

@Dao
public interface StepDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(StepEntry stepEntry);

    @Query("SELECT * FROM step_entries ORDER BY timestamp DESC")
    List<StepEntry> getAllEntries();

    @Query("SELECT COALESCE(SUM(steps), 0) FROM step_entries")
    int getTotalSteps();

    @Query("DELETE FROM step_entries")
    void clearAll();
}
