package com.example.fitnesstracker.data.db;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.fitnesstracker.data.dao.StepDao;
import com.example.fitnesstracker.data.entity.StepEntry;

@Database(entities = {StepEntry.class}, version = 1, exportSchema = false)
public abstract class FitnessDatabase extends RoomDatabase {

    private static volatile FitnessDatabase instance;

    public abstract StepDao stepDao();

    public static FitnessDatabase getInstance(Context context) {
        if (instance == null) {
            synchronized (FitnessDatabase.class) {
                if (instance == null) {
                    instance = Room.databaseBuilder(
                            context.getApplicationContext(),
                            FitnessDatabase.class,
                            "fitness_tracker.db"
                    ).fallbackToDestructiveMigration().build();
                }
            }
        }
        return instance;
    }
}
